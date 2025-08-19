package X;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXF {
    public final Activity LIZ;
    public final C0R5C LIZIZ;
    public final long LIZJ;
    public final ShortVideoContext LIZLLL;
    public final Intent LJ;
    public final int LJFF;
    public final AVMusicWaveBean LJI;
    public final MultiEditVideoStatusRecordData LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public long LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RXF)) {
            return false;
        }
        C0RXF c0rxf = (C0RXF) obj;
        return Intrinsics.areEqual(this.LIZ, c0rxf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rxf.LIZIZ) && this.LIZJ == c0rxf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0rxf.LIZLLL) && Intrinsics.areEqual(this.LJ, c0rxf.LJ) && this.LJFF == c0rxf.LJFF && Intrinsics.areEqual(this.LJI, c0rxf.LJI) && Intrinsics.areEqual(this.LJII, c0rxf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rxf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0rxf.LJIIIZ) && this.LJIIJ == c0rxf.LJIIJ && this.LJIIJJI == c0rxf.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        AVMusicWaveBean aVMusicWaveBean = this.LJI;
        int iHashCode3 = (iHashCode2 + (aVMusicWaveBean == null ? 0 : aVMusicWaveBean.hashCode())) * 31;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LJII;
        int iHashCode4 = (((iHashCode3 + (multiEditVideoStatusRecordData == null ? 0 : multiEditVideoStatusRecordData.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        int i = this.LJIIJ ? 1231 : 1237;
        long j2 = this.LJIIJJI;
        return ((iHashCode5 + i) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "EditActionArgument(activity=" + this.LIZ + ", recordComponentModel=" + this.LIZIZ + ", videoConcatTime=" + this.LIZJ + ", shortVideoContext=" + this.LIZLLL + ", intent=" + this.LJ + ", cameraPosition=" + this.LJFF + ", bean=" + this.LJI + ", recordData=" + this.LJII + ", videoPath=" + this.LJIIIIZZ + ", audioPath=" + this.LJIIIZ + ", isRecordToEditFrameOptimized=" + this.LJIIJ + ", goEditActivityStartTime=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C0RXF(Activity activity, C0R5C c0r5c, long j, ShortVideoContext shortVideoContext, Intent intent, int i, AVMusicWaveBean aVMusicWaveBean, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, String str, String str2) {
        this(activity, c0r5c, j, shortVideoContext, intent, i, aVMusicWaveBean, multiEditVideoStatusRecordData, str, str2, 0L);
    }

    public C0RXF(Activity activity, C0R5C recordComponentModel, long j, ShortVideoContext shortVideoContext, Intent intent, int i, AVMusicWaveBean aVMusicWaveBean, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, String videoPath, String str, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordComponentModel, "recordComponentModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = activity;
        this.LIZIZ = recordComponentModel;
        this.LIZJ = j;
        this.LIZLLL = shortVideoContext;
        this.LJ = intent;
        this.LJFF = i;
        this.LJI = aVMusicWaveBean;
        this.LJII = multiEditVideoStatusRecordData;
        this.LJIIIIZZ = videoPath;
        this.LJIIIZ = str;
        this.LJIIJ = true;
        this.LJIIJJI = j2;
    }
}
