package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363171HVw {
    public byte[] LIZ;
    public int LIZIZ;
    public int LIZJ;
    public short LIZLLL;
    public short LJ;
    public final /* synthetic */ C2363141HVt LJFF;

    public C2363171HVw(C2363141HVt this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this.LJFF = this$0;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("\n                    MPEntry(\n                    typeCode=");
        byte[] bArr = this.LIZ;
        if (bArr == null) {
            string = null;
        } else {
            string = Arrays.toString(bArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        }
        sb.append((Object) string);
        sb.append(", \n                    imageSize=");
        sb.append(this.LIZIZ);
        sb.append(", \n                    imageDataOffset=");
        sb.append(this.LIZJ);
        sb.append(",\n                    entryNo1=");
        sb.append((int) this.LIZLLL);
        sb.append(", \n                    entryNo2=");
        sb.append((int) this.LJ);
        sb.append("\n                    )");
        return sb.toString();
    }
}
