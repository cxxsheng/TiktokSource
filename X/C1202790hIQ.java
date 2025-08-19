package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202790hIQ {
    public final String LIZ;
    public final SoftReference<Bitmap> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1202790hIQ)) {
            return false;
        }
        C1202790hIQ c1202790hIQ = (C1202790hIQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1202790hIQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1202790hIQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1202790hIQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1202790hIQ.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        SoftReference<Bitmap> softReference = this.LIZIZ;
        int iHashCode2 = (iHashCode + (softReference == null ? 0 : softReference.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiShootConfirmEventV2(fileLocalUriPath=");
        sb.append(this.LIZ);
        sb.append(", bitMap=");
        sb.append(this.LIZIZ);
        sb.append(", pictureSource=");
        sb.append(this.LIZJ);
        sb.append(", suggestWord=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1202790hIQ(String fileLocalUriPath, SoftReference<Bitmap> softReference, String str, String str2) {
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
        this.LIZ = fileLocalUriPath;
        this.LIZIZ = softReference;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
