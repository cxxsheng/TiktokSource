package com.bytedance.android.live.lynx.widget;

import X.C1261570ipE;
import X.C13472058x;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.lynx.widget.LynxTestWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes23.dex */
public final class LynxTestWidget extends LiveRecyclableWidget {
    public int a;
    public View b;
    public View c;
    public View d;
    public View e;
    public TextView f;
    public InputDialog g;
    public DialogFragment h;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f30;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InputDialog inputDialog = this.g;
        if (inputDialog != null) {
            inputDialog.dismiss();
        }
        DialogFragment dialogFragment = this.h;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    public final class InputDialog extends Dialog {
        public EditText editText;
        public final /* synthetic */ LynxTestWidget this$0;

        public void com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog__hide$___twin___() {
            super.hide();
        }

        public void com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog__onStart$___twin___() {
            INVOKESPECIAL_com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public static void INVOKESPECIAL_com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InputDialog inputDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(inputDialog, false);
            }
            inputDialog.com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog__hide$___twin___();
        }

        public static void com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InputDialog inputDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(inputDialog, true);
            }
            inputDialog.com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog__onStart$___twin___();
        }

        public static void com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InputDialog inputDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(inputDialog, false);
            }
            inputDialog.com_bytedance_android_live_lynx_widget_LynxTestWidget$InputDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            LinearLayout linearLayout = new LinearLayout(getContext());
            LynxTestWidget lynxTestWidget = this.this$0;
            linearLayout.setOrientation(1);
            EditText editText = new EditText(linearLayout.getContext());
            this.editText = editText;
            linearLayout.addView(editText);
            Button button = new Button(linearLayout.getContext());
            button.setText(R.string.__res_0x7f119414);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS16S0200000_2(lynxTestWidget, this, 88));
            linearLayout.addView(button);
            setContentView(linearLayout);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InputDialog(LynxTestWidget lynxTestWidget, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = lynxTestWidget;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a++;
        this.contentView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.bp0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 448));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewFindViewById, new View.OnLongClickListener() { // from class: X.051O
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051O.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051O c051o, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051o.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ly.w.LynxTestWidget$onInit$1$2", "com_bytedance_android_live_lynx_widget_LynxTestWidget$onInit$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                LynxTestWidget lynxTestWidget = c051o.a;
                lynxTestWidget.getClass();
                lynxTestWidget.startActivityForResult(((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).getScanQRIntent(lynxTestWidget.context), lynxTestWidget.a);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        this.b = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cf2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 449));
        this.c = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.cqb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 450));
        this.d = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.cik);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 451));
        this.e = viewFindViewById4;
        this.f = (TextView) findViewById(R.id._3jc_res_0x7f0abfd4);
    }

    public final void Ig(String str) {
        if (str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "https", false, 2, null) || !((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(this.context, str)) {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://lynxview?", false, 2, null) || (str = Uri.parse(str).getQueryParameter("compile_path")) != null) {
                    if (!new SSettingKey<Boolean>() { // from class: X.054c
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        BaseWebDialogFragment baseWebDialogFragmentBuild = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildLynxDialog(str, null, null).build();
                        C13472058x c13472058x = LiveDialogFragment.Companion;
                        Context context = this.context;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        c13472058x.getClass();
                        C13472058x.LIZ((FragmentActivity) context, baseWebDialogFragmentBuild);
                        this.h = baseWebDialogFragmentBuild;
                        return;
                    }
                    ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getRenderUrlByH5Service(str);
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                    Context context2 = this.context;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    Uri uriBuild = AnnieHelper.createLynxSchemeBuilderByUrl(str).appendQueryParameter("type", "popup").appendQueryParameter("fallback_url", "").build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    this.h = iBaseBrowserService.showHybridDialog(context2, uriBuild, null);
                }
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        if (i == this.a && intent != null && (stringExtra = intent.getStringExtra("url")) != null) {
            Ig(stringExtra);
        }
    }
}
