package bytedance.jvm.time;

import X.C2375101HrV;
import X.C2375201Hrf;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import bytedance.jvm.time.zone.ZoneRules;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes49.dex */
public final class ZoneOffset extends ZoneId implements InterfaceC2375081HrT, InterfaceC2375531HsC, Comparable<ZoneOffset> {
    public static final long serialVersionUID = 2357656521762053153L;
    public final transient String a;
    public final int totalSeconds;
    public static final ConcurrentMap<Integer, ZoneOffset> SECONDS_CACHE = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ConcurrentMap<String, ZoneOffset> ID_CACHE = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = ofTotalSeconds(0);
    public static final ZoneOffset MIN = ofTotalSeconds(-64800);
    public static final ZoneOffset MAX = ofTotalSeconds(64800);

    @Override // bytedance.jvm.time.ZoneId
    public String getId() {
        return this.a;
    }

    public int getTotalSeconds() {
        return this.totalSeconds;
    }

    @Override // bytedance.jvm.time.ZoneId
    public int hashCode() {
        return this.totalSeconds;
    }

    @Override // bytedance.jvm.time.ZoneId
    public String toString() {
        return this.a;
    }

    private Object writeReplace() {
        return new Ser((byte) 8, this);
    }

    @Override // bytedance.jvm.time.ZoneId
    public ZoneRules getRules() {
        return ZoneRules.of(this);
    }

    public static ZoneOffset ofHours(int i) {
        return ofHoursMinutesSeconds(i, 0, 0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.OFFSET_SECONDS, this.totalSeconds);
    }

    @Override // java.lang.Comparable
    public int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.totalSeconds - this.totalSeconds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF != C2375101HrV.LIZLLL && interfaceC2374941HrF != C2375101HrV.LJ) {
            return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
        }
        return this;
    }

    @Override // bytedance.jvm.time.ZoneId
    public void write(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        writeExternal(dataOutput);
    }

    public static ZoneOffset readExternal(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        if (b == Byte.MAX_VALUE) {
            return ofTotalSeconds(dataInput.readInt());
        }
        return ofTotalSeconds(b * 900);
    }

    @Override // bytedance.jvm.time.ZoneId
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ZoneOffset) && this.totalSeconds == ((ZoneOffset) obj).totalSeconds) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public void writeExternal(DataOutput dataOutput) {
        int i;
        int i2 = this.totalSeconds;
        if (i2 % 900 == 0) {
            i = i2 / 900;
        } else {
            i = NitaOptAB.OPEN_ALL;
        }
        dataOutput.writeByte(i);
        if (i == 127) {
            dataOutput.writeInt(i2);
        }
    }

    public static ZoneOffset from(InterfaceC2375081HrT interfaceC2375081HrT) {
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) interfaceC2375081HrT.query(C2375101HrV.LIZLLL);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to obtain ZoneOffset from TemporalAccessor: ");
        sb.append(interfaceC2375081HrT);
        sb.append(" of type ");
        sb.append(interfaceC2375081HrT.getClass().getName());
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
            return this.totalSeconds;
        }
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            return range(interfaceC2375211Hrg).checkValidIntValue(getLong(interfaceC2375211Hrg), interfaceC2375211Hrg);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported field: ");
        sb.append(interfaceC2375211Hrg);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
            return this.totalSeconds;
        }
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            return interfaceC2375211Hrg.getFrom(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported field: ");
        sb.append(interfaceC2375211Hrg);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }

    public ZoneOffset(int i) {
        String str;
        String str2;
        String str3;
        String string;
        this.totalSeconds = i;
        if (i == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i);
            StringBuilder sb = new StringBuilder();
            int i2 = iAbs / 3600;
            int i3 = (iAbs / 60) % 60;
            if (i < 0) {
                str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            } else {
                str = "+";
            }
            sb.append(str);
            if (i2 < 10) {
                str2 = "0";
            } else {
                str2 = "";
            }
            sb.append(str2);
            sb.append(i2);
            if (i3 < 10) {
                str3 = ":0";
            } else {
                str3 = Constants.COLON_SEPARATOR;
            }
            sb.append(str3);
            sb.append(i3);
            int i4 = iAbs % 60;
            if (i4 != 0) {
                sb.append(i4 >= 10 ? Constants.COLON_SEPARATOR : ":0");
                sb.append(i4);
            }
            string = sb.toString();
        }
        this.a = string;
    }

    public static ZoneOffset ofTotalSeconds(int i) {
        if (i >= -64800 && i <= 64800) {
            if (i % 900 == 0) {
                Integer numValueOf = Integer.valueOf(i);
                ConcurrentMap<Integer, ZoneOffset> concurrentMap = SECONDS_CACHE;
                ZoneOffset zoneOffset = concurrentMap.get(numValueOf);
                if (zoneOffset == null) {
                    concurrentMap.putIfAbsent(numValueOf, new ZoneOffset(i));
                    ZoneOffset zoneOffset2 = concurrentMap.get(numValueOf);
                    ID_CACHE.putIfAbsent(zoneOffset2.getId(), zoneOffset2);
                    return zoneOffset2;
                }
                return zoneOffset;
            }
            return new ZoneOffset(i);
        }
        throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static bytedance.jvm.time.ZoneOffset of(java.lang.String r8) {
        /*
            java.lang.String r0 = "offsetId"
            java.util.Objects.requireNonNull(r8, r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, bytedance.jvm.time.ZoneOffset> r0 = bytedance.jvm.time.ZoneOffset.ID_CACHE
            java.lang.Object r0 = r0.get(r8)
            bytedance.jvm.time.ZoneOffset r0 = (bytedance.jvm.time.ZoneOffset) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            int r5 = r8.length()
            r0 = 2
            r7 = 1
            r6 = 0
            if (r5 == r0) goto L6a
            r4 = 3
            if (r5 == r4) goto L85
            r3 = 5
            if (r5 == r3) goto L60
            r0 = 6
            r2 = 4
            if (r5 == r0) goto L57
            r1 = 7
            if (r5 == r1) goto L4a
            r0 = 9
            if (r5 != r0) goto La7
            int r5 = LIZJ(r8, r6, r7)
            int r4 = LIZJ(r8, r7, r2)
            int r3 = LIZJ(r8, r7, r1)
        L36:
            char r2 = r8.charAt(r6)
            r1 = 43
            r0 = 45
            if (r2 == r1) goto La2
            if (r2 != r0) goto L8c
            int r2 = -r5
            int r1 = -r4
            int r0 = -r3
            bytedance.jvm.time.ZoneOffset r0 = ofHoursMinutesSeconds(r2, r1, r0)
            return r0
        L4a:
            int r5 = LIZJ(r8, r6, r7)
            int r4 = LIZJ(r8, r6, r4)
            int r3 = LIZJ(r8, r6, r3)
            goto L36
        L57:
            int r5 = LIZJ(r8, r6, r7)
            int r4 = LIZJ(r8, r7, r2)
            goto L68
        L60:
            int r5 = LIZJ(r8, r6, r7)
            int r4 = LIZJ(r8, r6, r4)
        L68:
            r3 = 0
            goto L36
        L6a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            char r0 = r8.charAt(r6)
            r1.append(r0)
            java.lang.String r0 = "0"
            r1.append(r0)
            char r0 = r8.charAt(r7)
            r1.append(r0)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L85:
            int r5 = LIZJ(r8, r6, r7)
            r4 = 0
            r3 = 0
            goto L36
        L8c:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid ID for ZoneOffset, plus/minus not found when expected: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        La2:
            bytedance.jvm.time.ZoneOffset r0 = ofHoursMinutesSeconds(r5, r4, r3)
            return r0
        La7:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid ID for ZoneOffset, invalid format: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.ZoneOffset.of(java.lang.String):bytedance.jvm.time.ZoneOffset");
    }

    public static ZoneOffset ofHoursMinutes(int i, int i2) {
        return ofHoursMinutesSeconds(i, i2, 0);
    }

    public static int LIZJ(CharSequence charSequence, boolean z, int i) {
        if (z && charSequence.charAt(i - 1) != ':') {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid ID for ZoneOffset, colon not found when expected: ");
            sb.append((Object) charSequence);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        char cCharAt = charSequence.charAt(i);
        char cCharAt2 = charSequence.charAt(i + 1);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            return ((cCharAt - '0') * 10) + (cCharAt2 - '0');
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid ID for ZoneOffset, non numeric characters found: ");
        sb2.append((Object) charSequence);
        throw new DateTimeException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        throw new bytedance.jvm.time.DateTimeException("Zone offset minutes and seconds must have the same sign");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static bytedance.jvm.time.ZoneOffset ofHoursMinutesSeconds(int r4, int r5, int r6) {
        /*
            r0 = -18
            if (r4 < r0) goto L94
            r2 = 18
            if (r4 > r2) goto L94
            if (r4 <= 0) goto L2e
            if (r5 < 0) goto L7c
            if (r6 < 0) goto L7c
        Le:
            java.lang.String r3 = " is not in the range -59 to 59"
            r1 = -59
            if (r5 < r1) goto L63
            r0 = 59
            if (r5 > r0) goto L63
            if (r6 < r1) goto L4a
            if (r6 > r0) goto L4a
            int r0 = java.lang.Math.abs(r4)
            if (r0 != r2) goto L3f
            r0 = r5 | r6
            if (r0 == 0) goto L3f
            bytedance.jvm.time.DateTimeException r1 = new bytedance.jvm.time.DateTimeException
            java.lang.String r0 = "Zone offset not in valid range: -18:00 to +18:00"
            r1.<init>(r0)
            throw r1
        L2e:
            if (r4 >= 0) goto L35
            if (r5 > 0) goto L84
            if (r6 > 0) goto L84
            goto Le
        L35:
            if (r5 <= 0) goto L3a
            if (r6 < 0) goto L8c
            goto Le
        L3a:
            if (r5 >= 0) goto Le
            if (r6 > 0) goto L8c
            goto Le
        L3f:
            int r1 = r4 * 3600
            int r0 = r5 * 60
            int r1 = r1 + r0
            int r1 = r1 + r6
            bytedance.jvm.time.ZoneOffset r0 = ofTotalSeconds(r1)
            return r0
        L4a:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Zone offset seconds not in valid range: value "
            r1.append(r0)
            r1.append(r6)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L63:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Zone offset minutes not in valid range: value "
            r1.append(r0)
            r1.append(r5)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L7c:
            bytedance.jvm.time.DateTimeException r1 = new bytedance.jvm.time.DateTimeException
            java.lang.String r0 = "Zone offset minutes and seconds must be positive because hours is positive"
            r1.<init>(r0)
            throw r1
        L84:
            bytedance.jvm.time.DateTimeException r1 = new bytedance.jvm.time.DateTimeException
            java.lang.String r0 = "Zone offset minutes and seconds must be negative because hours is negative"
            r1.<init>(r0)
            throw r1
        L8c:
            bytedance.jvm.time.DateTimeException r1 = new bytedance.jvm.time.DateTimeException
            java.lang.String r0 = "Zone offset minutes and seconds must have the same sign"
            r1.<init>(r0)
            throw r1
        L94:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Zone offset hours not in valid range: value "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " is not in the range -18 to 18"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.ZoneOffset.ofHoursMinutesSeconds(int, int, int):bytedance.jvm.time.ZoneOffset");
    }
}
