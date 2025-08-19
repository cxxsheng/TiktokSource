package Y;

import X.C2268221DjV;
import X.C704590Rde;
import X.C720370S7k;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class AObjectS27S0000000_18 implements Function0 {
    public final int $t;

    public static final Object invoke$0(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        return Boolean.valueOf(C720370S7k.LIZ());
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        return Boolean.TRUE;
    }

    public static final Object invoke$4(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        return Boolean.FALSE;
    }

    public static final Object invoke$6(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        return null;
    }

    public AObjectS27S0000000_18(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        int i = VideoPublishActivity.f12579t;
        return Boolean.TRUE;
    }

    public static final Object invoke$3(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        int i = VideoPublishActivity.f12579t;
        return Boolean.FALSE;
    }

    public static final Object invoke$7(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        int i = VideoPublishActivity.f12579t;
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        int i = VideoPublishActivity.f12579t;
        throw new IllegalArgumentException("VideoPublishActivity onCreate error, model == null");
    }

    public static final Object invoke$8(AObjectS27S0000000_18 aObjectS27S0000000_18) {
        if (C2268221DjV.LIZ() == null) {
            AVInitializerImpl.LIZIZ().initAvEnv(ApplicationHolder.getApplication());
            AVInitializerImpl.LIZIZ().initialize(ApplicationHolder.getApplication());
            return null;
        }
        return null;
    }

    public static final Object invoke$10(AObjectS27S0000000_18 aObjectS27S0000000_18) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            if (C704590Rde.LIZIZ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_hardcode", str);
            jSONObject.put("bite_rate", String.valueOf(C704590Rde.LJIIIIZZ()));
            jSONObject.put("video_quality", C704590Rde.LJIIIZ());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con1.met10", "lam2derecmet6", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public AObjectS27S0000000_18(VideoPublishEditModel videoPublishEditModel, int i) {
        this.$t = i;
    }
}
