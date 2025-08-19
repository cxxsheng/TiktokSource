package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.search.model.TranscodeExtra;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217811BkO {
    public final NovelTranscodeResult LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final TranscodeExtra LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217811BkO)) {
            return false;
        }
        C2217811BkO c2217811BkO = (C2217811BkO) obj;
        return Intrinsics.areEqual(this.LIZ, c2217811BkO.LIZ) && this.LIZIZ == c2217811BkO.LIZIZ && this.LIZJ == c2217811BkO.LIZJ && this.LIZLLL == c2217811BkO.LIZLLL && Intrinsics.areEqual(this.LJ, c2217811BkO.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        TranscodeExtra transcodeExtra = this.LJ;
        return i2 + (transcodeExtra == null ? 0 : transcodeExtra.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelPreTranscodeData(transcodeData=");
        sb.append(this.LIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZIZ);
        sb.append(", preTranscodeTime=");
        sb.append(this.LIZJ);
        sb.append(", dataFromServer=");
        sb.append(this.LIZLLL);
        sb.append(", transcodingExtra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2217811BkO(NovelTranscodeResult transcodeData, long j, long j2, TranscodeExtra transcodeExtra) {
        Intrinsics.checkNotNullParameter(transcodeData, "transcodeData");
        this.LIZ = transcodeData;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = false;
        this.LJ = transcodeExtra;
    }
}
