package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413100mld extends BaseStatefulMethod<LiveWebShareParams, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public final void LJIIIIZZ(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("share_platform", str);
            finishWithResult(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.j.sha105", "fin1wres", "java/lang/Exception", ProfileManager.VERSION);
            finishWithResult(new JSONObject());
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(LiveWebShareParams liveWebShareParams, CallContext callContext) {
        final LiveWebShareParams params = liveWebShareParams;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        C20675715oe c20675715oeBuilder = ShareParams.builder();
        c20675715oeBuilder.LJJJJLL = params;
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        c1873907Fm.LIZLLL = c20675715oeBuilder.LIZ();
        Context context = callContext.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c1873907Fm.LIZIZ = (Activity) context;
        iLiveShareService.share(c1873907Fm.LIZ(), "ShareFullParamsMethod", LiveShareType.SHARE_DIALOG, new C1483860obl() { // from class: X.0mlf
            @Override // X.C1483860obl
            public final void LJII() {
            }

            @Override // X.C1483850obk, X.C14NT
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ALogger.e("ShareFullParamsMethod", throwable);
            }

            @Override // X.C1483850obk, X.C14NT
            public final void onSuccess(String platform, String shareType) throws JSONException {
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                if (params.LJJ() && params.LJJJ() && Intrinsics.areEqual(platform, "chat_merge")) {
                    return;
                }
                this.LJIIIIZZ(platform);
            }

            @Override // X.C1483850obk, X.InterfaceC1440310nTW
            public final void LIZIZ(String str, String str2, Map<String, List<String>> map) throws JSONException {
                if (params.LJJ() && params.LJJJ() && Intrinsics.areEqual(str, "chat_merge")) {
                    this.LJIIIIZZ(str);
                    return;
                }
                C1413100mld c1413100mld = this;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("share_platform", str);
                c1413100mld.finishWithResult(jSONObject);
            }
        });
    }
}
