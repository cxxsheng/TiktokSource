package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectListListener;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ley, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370530ley implements IFetchEffectChannelListener {
    public final IFetchEffectChannelListener LIZ;
    public final Stopwatch LIZIZ = Stopwatch.createStarted();
    public final String LIZJ;

    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "ttlive_sdk");
            if (jSONObject != null) {
                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                return jSONObject2;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.mon10", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject2;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        final int errorCode;
        final String msg;
        if (exceptionResult == null) {
            errorCode = -2;
            msg = "unknow error";
        } else {
            errorCode = exceptionResult.getErrorCode();
            msg = exceptionResult.getMsg();
        }
        CreativeMonitorExperiment.LJIIIIZZ(1, "sticker_list_error_rate", new Function1() { // from class: X.0lez
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws JSONException {
                C1370530ley c1370530ley = this.a;
                int i = errorCode;
                String str = msg;
                JSONObject jSONObject = (JSONObject) obj;
                c1370530ley.getClass();
                try {
                    jSONObject.put("errorCode", i);
                    jSONObject.put("errorDesc", str);
                    jSONObject.put("panel", c1370530ley.LIZJ);
                    return null;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.mon10", "lamfai15", "org/json/JSONException", ProfileManager.VERSION);
                    return null;
                }
            }
        });
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("error_code", Integer.valueOf(errorCode));
        eventJsonBuilder.addValuePair("error_msg", msg);
        eventJsonBuilder.addValuePair("panel_type", this.LIZJ);
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        CreativeMonitorExperiment.LJIIIZ(1, "ttlive_load_sticker_list_all", LIZ(jSONObjectBuild));
        CreativeMonitorExperiment.LJIIIZ(1, "ttlive_load_sticker_list_error", jSONObjectBuild);
        IFetchEffectChannelListener iFetchEffectChannelListener = this.LIZ;
        if (iFetchEffectChannelListener != null) {
            iFetchEffectChannelListener.onFail(exceptionResult);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        long jElapsed = this.LIZIZ.elapsed(TimeUnit.MILLISECONDS);
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("duration", Long.valueOf(jElapsed));
        eventJsonBuilder.addValuePair("panel", this.LIZJ);
        CreativeMonitorExperiment.LJIIIZ(0, "sticker_list_error_rate", eventJsonBuilder.build());
        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
        eventJsonBuilder2.addValuePair("panel_type", this.LIZJ);
        try {
            CreativeMonitorExperiment.LJIIIZ(0, "ttlive_load_sticker_list_all", LIZ(eventJsonBuilder2.build()).put("duration", jElapsed));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.mon10", "osu", "org/json/JSONException", ProfileManager.VERSION);
        }
        IFetchEffectChannelListener iFetchEffectChannelListener = this.LIZ;
        if (iFetchEffectChannelListener != null) {
            iFetchEffectChannelListener.onSuccess(effectChannelResponse);
        }
    }

    public C1370530ley(String str, MobEventFetchEffectListListener mobEventFetchEffectListListener) {
        this.LIZ = mobEventFetchEffectListListener;
        this.LIZJ = str;
    }
}
