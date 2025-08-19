package bytedance.jvm.time.zone;

import bytedance.jvm.time.ZoneOffset;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* loaded from: classes49.dex */
public final class Ser implements Externalizable {
    public static final long serialVersionUID = -8885321777449118786L;
    public Object object;
    public byte type;

    public Ser() {
    }

    private Object readResolve() {
        return this.object;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        LIZIZ(this.type, this.object, objectOutput);
    }

    public static Object read(DataInput dataInput) {
        return LIZ(dataInput.readByte(), dataInput);
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        byte b = objectInput.readByte();
        this.type = b;
        this.object = LIZ(b, objectInput);
    }

    public static ZoneOffset readOffset(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        if (b == Byte.MAX_VALUE) {
            return ZoneOffset.ofTotalSeconds(dataInput.readInt());
        }
        return ZoneOffset.ofTotalSeconds(b * 900);
    }

    public static long readEpochSec(DataInput dataInput) {
        if ((dataInput.readByte() & 255) == 255) {
            return dataInput.readLong();
        }
        return ((((r3 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255)) * 900) - 4575744000L;
    }

    public Ser(byte b, Object obj) {
        this.type = b;
        this.object = obj;
    }

    public static void write(Object obj, DataOutput dataOutput) throws IOException {
        LIZIZ((byte) 1, obj, dataOutput);
    }

    public static void writeOffset(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int i;
        int totalSeconds = zoneOffset.getTotalSeconds();
        if (totalSeconds % 900 == 0) {
            i = totalSeconds / 900;
        } else {
            i = NitaOptAB.OPEN_ALL;
        }
        dataOutput.writeByte(i);
        if (i == 127) {
            dataOutput.writeInt(totalSeconds);
        }
    }

    public static Object LIZ(byte b, DataInput dataInput) throws StreamCorruptedException {
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 100) {
                        return ZoneRules.readExternalTimeZone(dataInput);
                    }
                    throw new StreamCorruptedException("Unknown serialized type");
                }
                return ZoneOffsetTransitionRule.readExternal(dataInput);
            }
            return ZoneOffsetTransition.readExternal(dataInput);
        }
        return ZoneRules.readExternal(dataInput);
    }

    public static void writeEpochSec(long j, DataOutput dataOutput) throws IOException {
        if (j >= -4575744000L && j < 10413792000L && j % 900 == 0) {
            int i = (int) ((j + 4575744000L) / 900);
            dataOutput.writeByte((i >>> 16) & 255);
            dataOutput.writeByte((i >>> 8) & 255);
            dataOutput.writeByte(i & 255);
            return;
        }
        dataOutput.writeByte(255);
        dataOutput.writeLong(j);
    }

    public static void LIZIZ(byte b, Object obj, DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(b);
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 100) {
                        ((ZoneRules) obj).writeExternalTimeZone(dataOutput);
                        return;
                    }
                    throw new InvalidClassException("Unknown serialized type");
                }
                ((ZoneOffsetTransitionRule) obj).writeExternal(dataOutput);
                return;
            }
            ((ZoneOffsetTransition) obj).writeExternal(dataOutput);
            return;
        }
        ((ZoneRules) obj).writeExternal(dataOutput);
    }
}
