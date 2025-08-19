package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0lew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370510lew implements IFetchPanelInfoListener {
    public final String LIZ;
    public final IFetchPanelInfoListener LIZIZ;
    public final Stopwatch LIZJ;

    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "ttlive_sdk");
            if (jSONObject != null) {
                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                return jSONObject2;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.mon2", "gefin3ex", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject2;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
    public final void onFail(ExceptionResult exceptionResult) throws JSONException {
        int errorCode;
        String msg;
        if (exceptionResult == null) {
            errorCode = -2;
            msg = "unknown error";
        } else {
            errorCode = exceptionResult.getErrorCode();
            msg = exceptionResult.getMsg();
            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
        }
        int i = 1;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", errorCode);
            jSONObject.put("errorDesc", msg);
            jSONObject.put("panel", this.LIZ);
            TerminalMonitor.monitorStatusRate("sticker_list_error_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eff1.mon2", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("error_code", Integer.valueOf(errorCode));
        eventJsonBuilder.addValuePair("error_msg", msg);
        eventJsonBuilder.addValuePair("panel_type", this.LIZ);
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        JSONObject jSONObjectLIZ = LIZ(jSONObjectBuild);
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArrayNames = jSONObjectLIZ.names();
            if (jSONArrayNames != null) {
                int length = jSONArrayNames.length();
                int i2 = 0;
                while (i2 < length) {
                    Object obj = jSONArrayNames.get(i2);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    Object obj2 = jSONObjectLIZ.get(str);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    jSONObject2.put(str, obj2);
                    i2++;
                    i = 1;
                }
            }
            TerminalMonitor.monitorStatusRate("ttlive_load_sticker_list_all", i, jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eff1.mon2", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            Intrinsics.checkNotNull(jSONObjectBuild);
            JSONArray jSONArrayNames2 = jSONObjectBuild.names();
            if (jSONArrayNames2 != null) {
                int length2 = jSONArrayNames2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    Object obj3 = jSONArrayNames2.get(i3);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) obj3;
                    Object obj4 = jSONObjectBuild.get(str2);
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    jSONObject3.put(str2, obj4);
                }
            }
            TerminalMonitor.monitorStatusRate("ttlive_load_sticker_list_error", 1, jSONObject3);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.eff1.mon2", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
        IFetchPanelInfoListener iFetchPanelInfoListener = this.LIZIZ;
        if (iFetchPanelInfoListener != null) {
            iFetchPanelInfoListener.onFail(exceptionResult);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(PanelInfoModel panelInfoModel) throws JSONException {
        long jElapsed = this.LIZJ.elapsed(TimeUnit.MILLISECONDS);
        IFetchPanelInfoListener iFetchPanelInfoListener = this.LIZIZ;
        if (iFetchPanelInfoListener != null) {
            iFetchPanelInfoListener.onSuccess(panelInfoModel);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jElapsed);
            jSONObject.put("abParam", 2);
            jSONObject.put("panel", this.LIZ);
            TerminalMonitor.monitorStatusRate("sticker_list_error_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eff1.mon2", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("panel_type", this.LIZ);
        JSONObject jSONObjectLIZ = LIZ(eventJsonBuilder.build());
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArrayNames = jSONObjectLIZ.names();
            if (jSONArrayNames != null) {
                int length = jSONArrayNames.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArrayNames.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    Object obj2 = jSONObjectLIZ.get(str);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    jSONObject2.put(str, obj2);
                }
            }
            jSONObject2.put("duration", jElapsed);
            TerminalMonitor.monitorStatusRate("ttlive_load_sticker_list_all", 0, jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eff1.mon2", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public C1370510lew(String str, MobEventFetchPanelInfoListener mobEventFetchPanelInfoListener) {
        this.LIZ = str;
        this.LIZIZ = mobEventFetchPanelInfoListener;
        Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        Intrinsics.checkNotNullExpressionValue(stopwatchCreateStarted, "createStarted(...)");
        this.LIZJ = stopwatchCreateStarted;
    }

    @JvmStatic
    public static final C1370510lew LIZIZ(String panel, IFetchPanelInfoListener listener, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C1370510lew(panel, new MobEventFetchPanelInfoListener(panel, listener, z, z2, z3, z4));
    }
}
