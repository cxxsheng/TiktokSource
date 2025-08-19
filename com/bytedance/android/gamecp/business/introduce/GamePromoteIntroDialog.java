package com.bytedance.android.gamecp.business.introduce;

import X.C1254790ieI;
import X.C1618880s7X;
import X.C1865307Ce;
import X.C19552811Vb;
import X.C19610911hI;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2400061Iqf;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.service.ILiveGameTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class GamePromoteIntroDialog extends BaseGamePromoteDialogV2 {
    public HSImageView bgIv;
    public DouyinLoadingLayout loadingLayout;
    public final Map<String, String> trackParams;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13a9;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        DouyinLoadingLayout douyinLoadingLayout = this.loadingLayout;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.a.LIZIZ();
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = C826900WPd.LJIIIIZZ();
                attributes.height = ((C826900WPd.LJIIIIZZ() * 812) / 750) + C826900WPd.LIZIZ(78.0f);
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    private final void logShow() throws JSONException {
        String str;
        String str2;
        String str3;
        Map<String, String> map = this.trackParams;
        String str4 = "";
        if (map == null || (str = map.get("anchor_id")) == null) {
            str = "";
        }
        Map<String, String> map2 = this.trackParams;
        if (map2 == null || (str2 = map2.get("live_type")) == null) {
            str2 = "";
        }
        C19552811Vb.LJI("livesdk_game_promote_anchor_promote_first_show", new String[]{"Room"}, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", str), TuplesKt.to("live_type", str2)));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_type", str2);
        Map<String, String> map3 = this.trackParams;
        if (map3 != null && (str3 = map3.get("anchor_status")) != null) {
            str4 = str3;
        }
        jSONObject.put("anchor_status", str4);
        C19610911hI.LIZIZ(403, jSONObject);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() throws JSONException {
        this.bgIv = (HSImageView) findViewById(R.id.m7j);
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) findViewById(R.id.pwz);
        this.loadingLayout = douyinLoadingLayout;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.a.LIZ();
        }
        C2400061Iqf value = new SettingKey<C2400061Iqf>() { // from class: X.0WS3
            {
                new C2400061Iqf(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                new C2400061Iqf(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
            }
        }.getValue();
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(value.LIZ()));
        C1618880s7X.LIZIZ(this.bgIv, imageModel);
        View viewFindViewById = findViewById(R.id.cma);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 112));
        }
        logShow();
    }

    public final void logClick() {
        String str;
        String str2;
        String str3;
        Map<String, String> map = this.trackParams;
        String str4 = "";
        if (map == null || (str = map.get("anchor_id")) == null) {
            str = "";
        }
        Map<String, String> map2 = this.trackParams;
        if (map2 == null || (str2 = map2.get("live_type")) == null) {
            str2 = "";
        }
        C19552811Vb.LJI("livesdk_game_promote_anchor_promote_now_click", new String[]{"Room", "PageSourceLog"}, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", str), TuplesKt.to("live_type", str2)));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_type", str2);
        Map<String, String> map3 = this.trackParams;
        if (map3 != null && (str3 = map3.get("anchor_status")) != null) {
            str4 = str3;
        }
        jSONObject.put("anchor_status", str4);
        C19610911hI.LIZIZ(404, jSONObject);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        super.show();
        DialogLancet.injectIfEnable(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseGamePromoteDialogV2);
        C1254790ieI.LIZ(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        Intrinsics.checkNotNull(baseGamePromoteDialogV2, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseGamePromoteDialogV2);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseGamePromoteDialogV2);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseGamePromoteDialogV2);
        } else {
            ModalEventMonitor.record(3, baseGamePromoteDialogV2.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseGamePromoteDialogV2);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseGamePromoteDialogV2);
        if (baseGamePromoteDialogV2 instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseGamePromoteDialogV2 instanceof BottomSheetDialog) || (baseGamePromoteDialogV2 instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseGamePromoteDialogV2.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseGamePromoteDialogV2, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_introduce_GamePromoteIntroDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseGamePromoteDialogV2);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseGamePromoteDialogV2);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
                c2252541CzJ.LJIIIIZZ(baseGamePromoteDialogV2);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseGamePromoteDialogV2);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseGamePromoteDialogV2));
        }
    }

    public final void monitorGameTraceEvent(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Map<String, String> map = this.trackParams;
            String str3 = null;
            if (map != null) {
                str2 = map.get("promotion_page_uri");
            } else {
                str2 = null;
            }
            jSONObject.put("uri", str2);
            Map<String, String> map2 = this.trackParams;
            if (map2 != null) {
                str3 = map2.get("container_type");
            }
            Result.m1866constructorimpl(jSONObject2.put("container_type", str3));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.int99.gam128", "mogatra1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ILiveGameTraceMonitor gameTraceMonitor = HostProxy.getHostService().getLiveService().getGameTraceMonitor();
        if (gameTraceMonitor != null) {
            gameTraceMonitor.reportTraceEvent("live_promote", "promote_before_live", str, null, null, null, jSONObject2, null, jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePromoteIntroDialog(Context context, Map<String, String> map) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.trackParams = map;
    }
}
