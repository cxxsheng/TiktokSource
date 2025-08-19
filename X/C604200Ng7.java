package X;

import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.tabkit.container.Action;
import com.bytedance.android.shopping.store.tabkit.container.Type;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ng7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604200Ng7 {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService.INSTANCE.tag("TabKitDialogFragment").i(msg);
    }

    public static final void LIZIZ(String str, Type type, Action action) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.putOpt("session_id", str);
            jSONObject.putOpt("type", type.name());
            Result.m1866constructorimpl(jSONObject.putOpt("action", action.name()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.con.tab42", "m", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        eCEventService.logV3("ec_tabkit_lite_page_state", jSONObject);
    }
}
