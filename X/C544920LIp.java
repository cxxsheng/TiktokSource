package X;

import Y.ADListenerS426S0200000_12;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0LIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544920LIp {
    public static void LIZ(ThirdShareParams thirdShareParams, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        eventMapBuilderNewBuilder.appendParam("game_app_id", thirdShareParams.getInviteAppId());
        eventMapBuilderNewBuilder.appendParam("link_id", thirdShareParams.getLinkId());
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_backflow_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.im.IMRespHelper", "com.ss.android.ugc.aweme.openplatform.im.IMRespHelper$Companion", "mobGameInviteBackflowPopup", "(Lcom/ss/android/ugc/aweme/openplatform/api/model/ThirdShareParams;Ljava/lang/String;)V", "0");
    }

    public static DYShareResultPopDialog LIZIZ(Activity activity, ThirdShareParams thirdShareParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(thirdShareParams, "thirdShareParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showShareIMDialog ");
        sb.append(thirdShareParams.toJsonString());
        ALog.d("OpenPlatform_SHARE_IMRespHelper", StringBuilderCache.release(sb));
        final ALambdaS286S0300000_12 aLambdaS286S0300000_12 = new ALambdaS286S0300000_12(thirdShareParams, (ThirdShareParams) activity, (Activity) null, (Function0<Unit>) 22);
        final ALambdaS286S0300000_12 aLambdaS286S0300000_122 = new ALambdaS286S0300000_12(thirdShareParams, (ThirdShareParams) activity, (Activity) null, (Function0<Unit>) 23);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String appName = thirdShareParams.getAppName();
        if (appName == null) {
            appName = activity.getString(R.string.__res_0x7f116570);
            Intrinsics.checkNotNullExpressionValue(appName, "getString(...)");
        }
        DYShareResultPopDialog dYShareResultPopDialog = new DYShareResultPopDialog(activity, appName, "share success", new C05YP() { // from class: X.0LIs
            @Override // X.C05YP
            public final void LIZ() {
                booleanRef.element = true;
                aLambdaS286S0300000_122.invoke();
            }

            @Override // X.C05YP
            public final void LIZIZ() {
                booleanRef.element = true;
                aLambdaS286S0300000_12.invoke();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dYShareResultPopDialog, new ADListenerS426S0200000_12(booleanRef, aLambdaS286S0300000_122, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dYShareResultPopDialog);
        if (thirdShareParams.getShareType() == 8) {
            LIZ(thirdShareParams, "show");
        }
        String clientKey = thirdShareParams.getClientKey();
        String str = "";
        if (clientKey == null) {
            clientKey = "";
        }
        String sdkVersion = thirdShareParams.getSdkVersion();
        if (sdkVersion != null) {
            str = sdkVersion;
        }
        String coldStart = thirdShareParams.getColdStart();
        String str2 = ProfileManager.VERSION;
        if (coldStart == null) {
            if (!C0LHO.LIZ()) {
                coldStart = "0";
            } else {
                coldStart = ProfileManager.VERSION;
            }
        }
        if (thirdShareParams.getImSelectNumber() <= 1) {
            str2 = "0";
        }
        C0LHO.LJI(clientKey, "share_to_im", ProfileManager.VERSION, str, coldStart, str2, String.valueOf(ShareCallbackMob.TerminalPage.VIDEO_EDIT.ordinal()), "local_item", null);
        return dYShareResultPopDialog;
    }
}
