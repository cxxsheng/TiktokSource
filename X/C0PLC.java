package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.ui.LiveLoadingDialog;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLC extends AbstractC301860Bld<JsonObject, Object> {
    public LiveLoadingDialog a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        LiveLoadingDialog liveLoadingDialog = this.a;
        if (liveLoadingDialog != null) {
            liveLoadingDialog.dismiss();
        }
        this.a = null;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String asString;
        JsonObject params = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), (JsonElement) params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamecpLoadingDialog", json);
        JsonElement jsonElement = params.get("type");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        if (Intrinsics.areEqual(asString, "show")) {
            Activity activityLIZ = C0PLD.LIZ(context.getContext());
            if (activityLIZ != null) {
                LiveLoadingDialog liveLoadingDialog = new LiveLoadingDialog(activityLIZ);
                this.a = liveLoadingDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLoadingDialog);
                return;
            }
            GameCPLogger.LJ("LoadingDialogMethod", "dialog attach activity is empty");
            return;
        }
        if (Intrinsics.areEqual(asString, "dismiss")) {
            LiveLoadingDialog liveLoadingDialog2 = this.a;
            if (liveLoadingDialog2 == null) {
                return;
            }
            liveLoadingDialog2.dismiss();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown type: ");
        sb.append(asString);
        GameCPLogger.LJ("LoadingDialogMethod", StringBuilderCache.release(sb));
    }
}
