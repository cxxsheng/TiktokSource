package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07S3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07S3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final WeakReference<Context> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07S3)) {
            return false;
        }
        C07S3 c07s3 = (C07S3) obj;
        return Intrinsics.areEqual(this.LIZ, c07s3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07s3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c07s3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c07s3.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorFansGroupManagerEvent(conversationId=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", curTopCtx=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07S3(String str, String str2, String str3, WeakReference<Context> curTopCtx) {
        Intrinsics.checkNotNullParameter(curTopCtx, "curTopCtx");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = curTopCtx;
    }
}
