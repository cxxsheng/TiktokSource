package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744920vOp {
    public final String LIZ;
    public final boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Long LJ;
    public Boolean LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoEncodeResult(path='");
        sb.append(this.LIZ);
        sb.append("', isSendRaw=");
        sb.append(this.LIZIZ);
        sb.append(", compressPath=");
        sb.append(this.LIZJ);
        sb.append(", checkPicturePath=");
        sb.append(this.LIZLLL);
        sb.append(", encodeTime=");
        sb.append(this.LJ);
        sb.append(", isSuccess=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1744920vOp(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = z;
    }
}
