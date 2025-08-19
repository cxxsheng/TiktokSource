package X;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoWriter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1291790jby {
    public static final Map<FieldEncoding, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(FieldEncoding.VARINT, 0), TuplesKt.to(FieldEncoding.FIXED64, 1), TuplesKt.to(FieldEncoding.LENGTH_DELIMITED, 2), TuplesKt.to(FieldEncoding.FIXED32, 5));

    public abstract void LIZ(ProtoWriter protoWriter);

    public abstract int LIZJ();

    public final int LIZLLL(int i) {
        int i2;
        int iLIZJ = LIZJ();
        int i3 = 4;
        int i4 = 2;
        if ((iLIZJ & (-128)) == 0) {
            i2 = 1;
        } else if ((iLIZJ & (-16384)) == 0) {
            i2 = 2;
        } else if ((iLIZJ & (-2097152)) == 0) {
            i2 = 3;
        } else if ((iLIZJ & (-268435456)) == 0) {
            i2 = 4;
        } else {
            i2 = 5;
        }
        int i5 = iLIZJ + i2;
        Integer num = LIZ.get(FieldEncoding.VARINT);
        Intrinsics.checkNotNull(num);
        int iIntValue = (i << 3) | num.intValue();
        if ((iIntValue & (-128)) == 0) {
            i4 = 1;
        } else if ((iIntValue & (-16384)) != 0) {
            if ((iIntValue & (-2097152)) == 0) {
                i4 = 3;
            } else {
                if ((iIntValue & (-268435456)) != 0) {
                    i3 = 5;
                }
                i4 = i3;
            }
        }
        return i5 + i4;
    }

    public final void LIZIZ(ProtoWriter protoWriter, int i) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        protoWriter.writeTag(i, FieldEncoding.LENGTH_DELIMITED);
        protoWriter.writeVarint32(LIZJ());
        LIZ(protoWriter);
    }
}
