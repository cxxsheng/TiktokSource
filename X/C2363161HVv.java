package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363161HVv {
    public short LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public byte[] LJ;
    public byte[] LJFF;
    public int LJI;
    public final /* synthetic */ C2363141HVt LJII;

    public C2363161HVv(C2363141HVt this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this.LJII = this$0;
        this.LIZJ = -1;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("MPFIndexIFD(\n                count=");
        sb.append((int) this.LIZ);
        sb.append(", \n                version=");
        sb.append((Object) this.LIZIZ);
        sb.append(", \n                numberOfImages=");
        sb.append(this.LIZJ);
        sb.append(", \n                entryOffset=");
        sb.append(this.LIZLLL);
        sb.append(",\n                individualImageUniqueIdList=");
        byte[] bArr = this.LJ;
        String string2 = null;
        if (bArr == null) {
            string = null;
        } else {
            string = Arrays.toString(bArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        }
        sb.append((Object) string);
        sb.append(", \n                totalNumberOfCapturedFrames=");
        byte[] bArr2 = this.LJFF;
        if (bArr2 != null) {
            string2 = Arrays.toString(bArr2);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(this)");
        }
        sb.append((Object) string2);
        sb.append(", \n                offsetOfNextIFD=");
        sb.append(this.LJI);
        sb.append("\n                )");
        return sb.toString();
    }
}
