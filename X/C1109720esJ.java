package X;

import Y.AConsumerS112S0100000_25;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.playlet.setting.Playlet42WidgetGdlabelGuideExp;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;

/* renamed from: X.0esJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109720esJ {
    public static Disposable LIZ;

    public static void LIZ() {
        if (((Boolean) Playlet42WidgetGdlabelGuideExp.LIZ.getValue()).booleanValue()) {
            Disposable disposable = LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZ = null;
            LIZ = Observable.timer(SettingsManager.getInstance().getIntValue("playlet_widget_guide_from_gdlabel_stay_time_sec", 20), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25((FragmentActivity) null, 162), 95), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), 95));
        }
    }
}
