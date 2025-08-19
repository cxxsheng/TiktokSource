package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXH {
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
    public final ECommerceTrackData LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RXH)) {
            return false;
        }
        C0RXH c0rxh = (C0RXH) obj;
        return Intrinsics.areEqual(this.LIZ, c0rxh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rxh.LIZIZ) && this.LIZJ == c0rxh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0rxh.LIZLLL) && this.LJ == c0rxh.LJ && Intrinsics.areEqual(this.LJFF, c0rxh.LJFF) && Intrinsics.areEqual(this.LJI, c0rxh.LJI) && Intrinsics.areEqual(this.LJII, c0rxh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rxh.LJIIIIZZ) && this.LJIIIZ == c0rxh.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0rxh.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        MobParam mobParam = this.LJFF;
        int iHashCode3 = (iHashCode2 + (mobParam == null ? 0 : mobParam.hashCode())) * 31;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LJI;
        return ((((((((iHashCode3 + (multiEditVideoStatusRecordData != null ? multiEditVideoStatusRecordData.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "ECommerceEditActionArgument(activity=" + this.LIZ + ", recordComponentModel=" + this.LIZIZ + ", videoConcatTime=" + this.LIZJ + ", shortVideoContext=" + this.LIZLLL + ", cameraPosition=" + this.LJ + ", mobParam=" + this.LJFF + ", recordData=" + this.LJI + ", videoPath=" + this.LJII + ", audioPath=" + this.LJIIIIZZ + ", isRecordToEditFrameOptimized=" + this.LJIIIZ + ", eCommerceTrackData=" + this.LJIIJ + ')';
    }

    public C0RXH(Activity activity, C0R5C recordComponentModel, long j, CameraComponentModel shortVideoContext, int i, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, String videoPath, String audioPath, ECommerceTrackData eCommerceTrackData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordComponentModel, "recordComponentModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(eCommerceTrackData, "eCommerceTrackData");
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
        this.LJIIJ = eCommerceTrackData;
    }
}
