package X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastMirrorSelectDialog;
import com.bytedance.android.live.browser.jsbridge.base.GameLiveCastGuideClickResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0BlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301700BlN extends AbstractC301710BlO<JsonObject, GameLiveCastGuideClickResultModel> implements InterfaceC301340Bkn {
    public final Context a;

    @Override // X.InterfaceC301340Bkn
    public final void Cg() throws JSONException {
        C301430Bkw.LIZ();
        Intent intent = new Intent(this.a, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(23));
        Context context = this.a;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // X.InterfaceC301340Bkn
    public final void s9() {
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(this.a, C301680BlL.LIZ.getValue().LIZJ());
        }
    }

    @Override // X.InterfaceC301340Bkn
    public final void v8() {
        Intent intent = new Intent(this.a, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(36));
        Context context = this.a;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public C301700BlN(Context context) {
        this.a = context;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GameLiveCastGuideClickResultModel gameLiveCastGuideClickResultModel = new GameLiveCastGuideClickResultModel();
        gameLiveCastGuideClickResultModel.LIZ(GameLiveCastGuideClickResultModel.Code.Success);
        finishWithResult(gameLiveCastGuideClickResultModel);
        Context context2 = this.a;
        if (context2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveBroadcastMirrorSelectDialog(context2, this));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "browse");
        linkedHashMap.put("action_name", "broadcast_mirror_guide_click");
        linkedHashMap.put("result", "");
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
