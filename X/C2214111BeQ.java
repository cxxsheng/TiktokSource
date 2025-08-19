package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214111BeQ {
    public final byte LIZ;
    public final Object LIZIZ;
    public final float[] LIZJ;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ action: ");
        sb.append((int) this.LIZ);
        sb.append(", arg: ");
        sb.append(this.LIZIZ);
        sb.append(", args: [");
        float[] fArr = this.LIZJ;
        if (fArr == null) {
            sb.append("null");
        } else {
            Intrinsics.checkNotNull(fArr);
            for (float f : fArr) {
                sb.append(f);
                sb.append(", ");
            }
        }
        sb.append("] }");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public C2214111BeQ(byte b, Object obj, float[] fArr) {
        this.LIZ = b;
        this.LIZIZ = obj;
        this.LIZJ = fArr;
    }
}
