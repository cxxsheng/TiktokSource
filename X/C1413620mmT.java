package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413620mmT extends BaseStatefulMethod<C262320A9r, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C262320A9r c262320A9r, CallContext context) {
        C262320A9r params = c262320A9r;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            finishWithResult(GsonProtectorUtils.toJson(GsonHelper.get(), ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).findGiftExtraInfo(params.LIZ())));
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get57", "inv1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            finishWithResult(new JSONObject());
        }
    }
}
