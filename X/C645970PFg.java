package X;

import android.os.SystemClock;
import com.bytedance.android.live.browser.jsbridge.base.GameGetToolbarDataResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645970PFg extends C0Q0H<C645990PFi, GameGetToolbarDataResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0PFh] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        JsonObject jsonObject;
        C645990PFi params = (C645990PFi) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LJIIIIZZ(jElapsedRealtime, "start", "");
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        Boolean boolValueOf = null;
        if (interfaceC19606011gV == null || (jsonObject = interfaceC19606011gV.getToolbarData(strLIZ, "", "")) == null) {
            InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV2 != null) {
                interfaceC19606011gV2.reportFullLinkEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "toolbar error"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "toolbar data is null")));
            }
            jsonObject = new JsonObject();
        }
        GameGetToolbarDataResultModel gameGetToolbarDataResultModel = new GameGetToolbarDataResultModel();
        gameGetToolbarDataResultModel.LIZ(GameGetToolbarDataResultModel.Code.Success);
        ?? r4 = new Object() { // from class: X.0PFh

            @SerializedName("toolbarData")
            public JsonObject LIZ;

            @SerializedName("isAndienceEntranceShow")
            public Boolean LIZIZ;

            public final Boolean LIZ() {
                return this.LIZIZ;
            }

            public final void LIZIZ(Boolean bool) {
                this.LIZIZ = bool;
            }

            public final void LIZJ(JsonObject jsonObject2) {
                this.LIZ = jsonObject2;
            }
        };
        r4.LIZJ(jsonObject);
        JsonElement jsonElement = jsonObject.get("isAudienceEntranceShow");
        if (jsonElement != null) {
            boolValueOf = Boolean.valueOf(jsonElement.getAsBoolean());
        }
        r4.LIZIZ(boolValueOf);
        if (Intrinsics.areEqual(r4.LIZ(), Boolean.TRUE)) {
            LJIIIIZZ(jElapsedRealtime, "success", "");
        } else {
            LJIIIIZZ(jElapsedRealtime, "fail", "toolbar invisible");
        }
        gameGetToolbarDataResultModel.LIZIZ(r4);
        finishWithResult(gameGetToolbarDataResultModel);
    }

    public static void LJIIIIZZ(long j, String str, String str2) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.reportJsbInvokeEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("jsbName", "game.getToolbarData"), TuplesKt.to("status", str), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2), TuplesKt.to("jsbDuration", String.valueOf(SystemClock.elapsedRealtime() - j))));
        }
    }
}
