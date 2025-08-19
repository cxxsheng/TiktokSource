package com.bytedance.android.live.broadcastgame.effectgame.base;

import X.C1261570ipE;
import X.C1463530o4y;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class ResourceLoadingController {
    public final Context LIZ;
    public LoadingDialog LIZIZ;
    public C1463530o4y LIZJ;
    public Map<String, ? extends Object> LIZLLL;

    public static final class LoadingDialog extends Dialog {
        public final Lazy closeBtn$delegate;
        public final Lazy progressView$delegate;
        public final Lazy textView$delegate;

        public void com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog__hide$___twin___() {
            super.hide();
        }

        public void com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog__onStart$___twin___() {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        private final View getCloseBtn() {
            return (View) this.closeBtn$delegate.getValue();
        }

        private final CircleProgressView getProgressView() {
            return (CircleProgressView) this.progressView$delegate.getValue();
        }

        private final TextView getTextView() {
            return (TextView) this.textView$delegate.getValue();
        }

        public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LoadingDialog loadingDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(loadingDialog, false);
            }
            loadingDialog.com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog__hide$___twin___();
        }

        public static void com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LoadingDialog loadingDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(loadingDialog, true);
            }
            loadingDialog.com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog__onStart$___twin___();
        }

        public static void com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LoadingDialog loadingDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(loadingDialog, false);
            }
            loadingDialog.com_bytedance_android_live_broadcastgame_effectgame_base_ResourceLoadingController$LoadingDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(R.layout.__res_0x7f0d397e);
            setCancelable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseBtn(), new ACListenerS40S0100000_2(this, 258));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingDialog(Context ctx) {
            super(ctx, R.style.__res_0x7f120c93);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.textView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 50));
            this.progressView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 49));
            this.closeBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 48));
        }

        public final void updateProgress(int i) {
            TextView textView = getTextView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
            getProgressView().setProgress(i * 3.6f);
        }
    }

    public final void LIZIZ() {
        if (this.LIZ instanceof Activity) {
            LoadingDialog loadingDialog = this.LIZIZ;
            if (loadingDialog != null && loadingDialog.isShowing()) {
                return;
            }
            LoadingDialog loadingDialog2 = new LoadingDialog(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog2);
            loadingDialog2.updateProgress(0);
            this.LIZIZ = loadingDialog2;
        }
    }

    public final void LIZJ(int i) {
        LoadingDialog loadingDialog = this.LIZIZ;
        if (loadingDialog != null) {
            loadingDialog.updateProgress(i);
        }
    }

    public ResourceLoadingController(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
    }

    public final void LIZ(Function0<Unit> success) throws JSONException {
        Intrinsics.checkNotNullParameter(success, "success");
        LoadingDialog loadingDialog = this.LIZIZ;
        if (loadingDialog == null) {
            success.invoke();
        } else if (loadingDialog.isShowing()) {
            LoadingDialog loadingDialog2 = this.LIZIZ;
            if (loadingDialog2 != null) {
                loadingDialog2.dismiss();
            }
            success.invoke();
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("status_code", "402");
            if (jSONObjectPut == null) {
                jSONObjectPut = new JSONObject();
            }
            ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logGameStartupResult(1, this.LIZJ, jSONObjectPut);
        }
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
