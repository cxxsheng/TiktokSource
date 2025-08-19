package X;

import android.app.Application;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Hf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450720Hf9 {
    public static final C450720Hf9 LIZLLL = new C450720Hf9();
    public static final String LIZ = "NotificationChannelClearUtils";
    public static final String LIZIZ = "bd_push_notification_clear";
    public static final Application LIZJ = C0HAY.LIZ;

    public static void LIZ(String str) {
        Object obj;
        C450670Hf4 c450670Hf4LLIIIZ = ((PushOnlineSettings) C0HTK.LIZ(LIZJ, PushOnlineSettings.class)).LLIIIZ();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", str);
            jSONObject.put("settings", c450670Hf4LLIIIZ);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.ut.NotificationChannelClearUtils", "reportNotificationClear", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        Object jSONObject2 = obj;
        if (thM1869exceptionOrNullimpl != null) {
            C0HZA.LJ(LIZ, thM1869exceptionOrNullimpl.getMessage());
            jSONObject2 = new JSONObject();
        }
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        pushExternalService.getMultiProcessEventSenderService().onEventV3(LIZIZ, (JSONObject) jSONObject2);
    }
}
