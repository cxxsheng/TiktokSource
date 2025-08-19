package X;

import android.content.SharedPreferences;
import com.bytedance.android.live.browser.jsbridge.base.GetVisualEventTrackingEditorResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nB0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428830nB0 extends AbstractC1414890moW<JsonObject, GetVisualEventTrackingEditorResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0nB1] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getContext(), "jsb_virtual_event_tracking_debug_settings", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        boolean z = sharedPreferences.getBoolean("switch_status", false);
        GetVisualEventTrackingEditorResultModel getVisualEventTrackingEditorResultModel = new GetVisualEventTrackingEditorResultModel();
        getVisualEventTrackingEditorResultModel.LIZ(GetVisualEventTrackingEditorResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0nB1

            @SerializedName("editor")
            public Boolean LIZ;

            public final void LIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        r1.LIZ(Boolean.valueOf(z));
        getVisualEventTrackingEditorResultModel.LIZIZ(r1);
        finishWithResult(getVisualEventTrackingEditorResultModel);
    }
}
