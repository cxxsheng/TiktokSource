package X;

import android.content.res.AssetFileDescriptor;
import com.bytedance.ies.xelement.audiott.bean.PlayModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349571GrQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AssetFileDescriptor LIZLLL;
    public final PlayModel LJ;

    public C2349571GrQ() {
        this(null, null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2349571GrQ)) {
            return false;
        }
        C2349571GrQ c2349571GrQ = (C2349571GrQ) obj;
        return Intrinsics.areEqual(this.LIZ, c2349571GrQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2349571GrQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2349571GrQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2349571GrQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c2349571GrQ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AssetFileDescriptor assetFileDescriptor = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (assetFileDescriptor == null ? 0 : assetFileDescriptor.hashCode())) * 31;
        PlayModel playModel = this.LJ;
        return iHashCode4 + (playModel != null ? playModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerModel(playUrl=");
        sb.append(this.LIZ);
        sb.append(", localFilePath=");
        sb.append(this.LIZIZ);
        sb.append(", cacheKey=");
        sb.append(this.LIZJ);
        sb.append(", assetFd=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2349571GrQ(String str, String str2, String str3, AssetFileDescriptor assetFileDescriptor, PlayModel playModel, int i) {
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        assetFileDescriptor = (i & 8) != 0 ? null : assetFileDescriptor;
        playModel = (i & 16) != 0 ? null : playModel;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = assetFileDescriptor;
        this.LJ = playModel;
    }
}
