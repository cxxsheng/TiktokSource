package Y;

import X.C08VT;
import X.C0R58;
import X.C1DW8;
import X.C701690RXo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.Deferred;

/* loaded from: classes44.dex */
public class AObjectS356S0200000_48 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS356S0200000_48 aObjectS356S0200000_48, Object obj) {
        ((MusicInfoStickerHandler) aObjectS356S0200000_48.l0).LJIIL(((ShortVideoContext) aObjectS356S0200000_48.l1).b.f12347t, C701690RXo.LJ().LIZ);
    }

    public static final void onChanged$1(AObjectS356S0200000_48 aObjectS356S0200000_48, Object obj) {
        ((MusicInfoStickerHandler) aObjectS356S0200000_48.l0).LJIIL(((ShortVideoContext) aObjectS356S0200000_48.l1).b.f12347t, (AVMusic) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS356S0200000_48 aObjectS356S0200000_48, Object obj) {
        Object objCreateFailure;
        long j;
        int i;
        MusicInfoStickerHandler musicInfoStickerHandler = (MusicInfoStickerHandler) aObjectS356S0200000_48.l0;
        Deferred<C1DW8> deferred = musicInfoStickerHandler.k;
        if (deferred != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS356S0200000_48.l1;
            try {
                C1DW8 completed = deferred.getCompleted();
                C1DW8 c1dw8 = completed;
                Duration.Companion companion = Duration.Companion;
                C0R58 c0r58 = (C0R58) musicInfoStickerHandler.d.DS0().getValue();
                long j2 = 0;
                if (c0r58 != null) {
                    j = c0r58.LIZIZ;
                } else {
                    j = 0;
                }
                long j3 = j + r10.f12347t;
                RetakeVideoContext retakeVideoContext = shortVideoContext.b.C;
                if (retakeVideoContext != null) {
                    j2 = retakeVideoContext.b;
                }
                long j4 = j3 + j2;
                AVMusic aVMusic = musicInfoStickerHandler.i;
                if (aVMusic != null) {
                    i = aVMusic.duration;
                } else {
                    i = UserPublishActiveness.INVALID_VALUE;
                }
                DurationUnit durationUnit = DurationUnit.MILLISECONDS;
                long duration = DurationKt.toDuration(j4 % i, durationUnit);
                DurationUnit durationUnit2 = DurationUnit.SECONDS;
                c1dw8.LIZ(Double.valueOf(Duration.m3384toDoubleimpl(duration, durationUnit2)));
                c1dw8.LIZLLL(Double.valueOf(Duration.m3384toDoubleimpl(DurationKt.toDuration(System.currentTimeMillis(), durationUnit), durationUnit2)));
                musicInfoStickerHandler.LJIIJJI(completed);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mus116.MusicInfoStickerHandler$deleteLastObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public AObjectS356S0200000_48(MusicInfoStickerHandler musicInfoStickerHandler, ShortVideoContext shortVideoContext, int i) {
        this.$t = i;
        this.l0 = musicInfoStickerHandler;
        this.l1 = shortVideoContext;
    }
}
