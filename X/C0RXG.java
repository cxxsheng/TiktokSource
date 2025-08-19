package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXG {
    public final Activity LIZ;
    public final C0R5C LIZIZ;
    public final long LIZJ;
    public final CameraComponentModel LIZLLL;
    public final int LJ;
    public final MobParam LJFF;
    public final MultiEditVideoStatusRecordData LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RXG)) {
            return false;
        }
        C0RXG c0rxg = (C0RXG) obj;
        return Intrinsics.areEqual(this.LIZ, c0rxg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rxg.LIZIZ) && this.LIZJ == c0rxg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0rxg.LIZLLL) && this.LJ == c0rxg.LJ && Intrinsics.areEqual(this.LJFF, c0rxg.LJFF) && Intrinsics.areEqual(this.LJI, c0rxg.LJI) && Intrinsics.areEqual(this.LJII, c0rxg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rxg.LJIIIIZZ) && this.LJIIIZ == c0rxg.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        MobParam mobParam = this.LJFF;
        int iHashCode3 = (iHashCode2 + (mobParam == null ? 0 : mobParam.hashCode())) * 31;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LJI;
        return ((((((iHashCode3 + (multiEditVideoStatusRecordData != null ? multiEditVideoStatusRecordData.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECommerceIMEditActionArgument(activity=");
        sb.append(this.LIZ);
        sb.append(", recordComponentModel=");
        sb.append(this.LIZIZ);
        sb.append(", videoConcatTime=");
        sb.append(this.LIZJ);
        sb.append(", shortVideoContext=");
        sb.append(this.LIZLLL);
        sb.append(", cameraPosition=");
        sb.append(this.LJ);
        sb.append(", mobParam=");
        sb.append(this.LJFF);
        sb.append(", recordData=");
        sb.append(this.LJI);
        sb.append(", videoPath=");
        sb.append(this.LJII);
        sb.append(", audioPath=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isRecordToEditFrameOptimized=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RXG(Activity activity, C0R5C recordComponentModel, long j, CameraComponentModel shortVideoContext, int i, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, String videoPath, String audioPath) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordComponentModel, "recordComponentModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        this.LIZ = activity;
        this.LIZIZ = recordComponentModel;
        this.LIZJ = j;
        this.LIZLLL = shortVideoContext;
        this.LJ = i;
        this.LJFF = null;
        this.LJI = multiEditVideoStatusRecordData;
        this.LJII = videoPath;
        this.LJIIIIZZ = audioPath;
        this.LJIIIZ = true;
    }
}
