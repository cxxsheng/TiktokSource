package Y;

import X.C08VT;
import X.C1DW8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanDarkFlashLightScene;
import com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.Deferred;

/* loaded from: classes6.dex */
public class AObjectS284S0100000_13 implements C08VT {
    public final int $t;
    public Object l0;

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
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObjectS284S0100000_13 aObjectS284S0100000_13, Object obj) {
        ((Function0) aObjectS284S0100000_13.l0).invoke();
    }

    public static final void onChanged$3(AObjectS284S0100000_13 aObjectS284S0100000_13, Object obj) {
        ((Function0) aObjectS284S0100000_13.l0).invoke();
    }

    public AObjectS284S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS284S0100000_13 aObjectS284S0100000_13, Object obj) {
        Pair pair = (Pair) obj;
        DuxImageView duxImageView = ((ScanDarkFlashLightScene) aObjectS284S0100000_13.l0).b;
        if (duxImageView != null) {
            duxImageView.setRotation(((Number) pair.getSecond()).intValue());
        }
    }

    public static final void onChanged$1(AObjectS284S0100000_13 aObjectS284S0100000_13, Object obj) {
        Object objCreateFailure;
        MusicInfoStickerHandler musicInfoStickerHandler = (MusicInfoStickerHandler) aObjectS284S0100000_13.l0;
        Deferred<C1DW8> deferred = musicInfoStickerHandler.k;
        if (deferred != null) {
            try {
                C1DW8 completed = deferred.getCompleted();
                C1DW8 c1dw8 = completed;
                c1dw8.LIZ(Double.valueOf(0.0d));
                Duration.Companion companion = Duration.Companion;
                c1dw8.LIZLLL(Double.valueOf(Duration.m3384toDoubleimpl(DurationKt.toDuration(System.currentTimeMillis(), DurationUnit.MILLISECONDS), DurationUnit.SECONDS)));
                musicInfoStickerHandler.LJIIJJI(completed);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mus116.MusicInfoStickerHandler$clearObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
