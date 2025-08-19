package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.dialog;

import X.AnonymousClass0701;
import X.C07F3;
import X.C07QD;
import X.C07QM;
import X.C1899807Pl;
import X.C1900007Pn;
import X.C1900107Po;
import X.C1901207Pz;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.VSInputPanelLayout;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.InputLinearLayout;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ReplayDanmakuInputDialog extends DialogFragment implements C07QM {
    public C1899807Pl dialogParam;
    public View emptyView;
    public Episode episode;
    public boolean isDialogDestroyed;
    public InputLinearLayout rootView;
    public WidgetManager widgetManager;
    public final C1901207Pz vsSendDanmuPanelWidget = new C1901207Pz(this);
    public final C07QD callerContext = new C07QD();

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d3a83;
    }

    public final C07QD getCallerContext() {
        return this.callerContext;
    }

    public final Episode getEpisode() {
        return this.episode;
    }

    public final C1901207Pz getVsSendDanmuPanelWidget() {
        return this.vsSendDanmuPanelWidget;
    }

    public final WidgetManager getWidgetManager() {
        return this.widgetManager;
    }

    @Override // X.C07QM
    public boolean isDialogAdded() {
        return isAdded();
    }

    private final void processDialogExp() {
        getDialogParam().LIZIZ.lambda$put$1("data_vs_episode_data", this.episode);
    }

    public void doDismissDialog() {
        this.callerContext.LIZ.onNext(Boolean.TRUE);
    }

    public final C1899807Pl getDialogParam() {
        C1899807Pl c1899807Pl = this.dialogParam;
        if (c1899807Pl != null) {
            return c1899807Pl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogParam");
        return null;
    }

    private final void initSubjects() {
        this.callerContext.LIZ.compose(RxUtil.LIZJ(this)).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 308), 167));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1900007Pn.LIZ = 0;
        C1900007Pn.LIZIZ = "unknown";
        C1900007Pn.LIZJ = null;
        this.isDialogDestroyed = true;
    }

    private final void initDataCenter() {
        getDialogParam().LIZIZ.lambda$put$1("VSDanmakuInputDialogCallerContext", this.callerContext);
        getDialogParam().LIZIZ.lambda$put$1("VSScreenVertical", Boolean.valueOf(getDialogParam().LIZLLL));
        getDialogParam().LIZIZ.lambda$put$1("VSInputInitText", getDialogParam().LJ);
        getDialogParam().LIZIZ.lambda$put$1("VSCanSendEmojiDanmu", Boolean.valueOf(getDialogParam().LJI));
        getDialogParam().LIZIZ.lambda$put$1("VSSendDanmuAction", getDialogParam().LJII);
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputDialogRes", Integer.valueOf(getDialogParam().LJIIIIZZ));
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputDialogEmojiInput", getDialogParam().LJIIIZ);
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputPanelHintText", getDialogParam().LJFF);
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputTextColor", Integer.valueOf(getDialogParam().LJIIJ));
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputEmojiPanelType", Integer.valueOf(getDialogParam().LJIIJJI));
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputMaxInputLength", Integer.valueOf(getDialogParam().LJIIL));
        getDialogParam().LIZIZ.lambda$put$1("VSDanmuInputSource", Integer.valueOf(getDialogParam().LIZ));
        getDialogParam().LIZIZ.lambda$put$1("VSCommentFirstShowingPanel", getDialogParam().LJIILIIL);
        getDialogParam().LIZIZ.lambda$put$1("VSEventPage", getDialogParam().LJIILJJIL);
        getDialogParam().LIZIZ.lambda$put$1("VSReplyClickPosition", getDialogParam().LJIILL);
    }

    public final void setEpisode(Episode episode) {
        this.episode = episode;
    }

    public final void setWidgetManager(WidgetManager widgetManager) {
        this.widgetManager = widgetManager;
    }

    public final void setDialogParam(C1899807Pl c1899807Pl) {
        Intrinsics.checkNotNullParameter(c1899807Pl, "<set-?>");
        this.dialogParam = c1899807Pl;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C07F3.LIZLLL().LJFF();
        Function0<Unit> function0 = getDialogParam().LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.C07QM
    public void doRegister(C1901207Pz widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        InputLinearLayout inputLinearLayout = this.rootView;
        VSInputPanelLayout vSInputPanelLayout = null;
        if (inputLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            inputLinearLayout = null;
        }
        C1900107Po keyBoardObservable = inputLinearLayout.getKeyBoardObservable();
        VSInputPanelLayout vSInputPanelLayout2 = widget.c;
        if (vSInputPanelLayout2 != null) {
            vSInputPanelLayout = vSInputPanelLayout2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("bottomPanelContainer");
        }
        keyBoardObservable.LIZ(vSInputPanelLayout);
    }

    @Override // X.C07QM
    public void doUnregister(C1901207Pz widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        InputLinearLayout inputLinearLayout = this.rootView;
        VSInputPanelLayout vSInputPanelLayout = null;
        if (inputLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            inputLinearLayout = null;
        }
        C1900107Po keyBoardObservable = inputLinearLayout.getKeyBoardObservable();
        VSInputPanelLayout vSInputPanelLayout2 = widget.c;
        if (vSInputPanelLayout2 != null) {
            vSInputPanelLayout = vSInputPanelLayout2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("bottomPanelContainer");
        }
        keyBoardObservable.LIZIZ(vSInputPanelLayout);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Episode episode;
        String str;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c8d);
        DataCenter dataCenter = getDialogParam().LIZIZ;
        if (dataCenter != null) {
            episode = (Episode) dataCenter.get("data_vs_episode_data");
        } else {
            episode = null;
        }
        this.episode = episode;
        processDialogExp();
        initDataCenter();
        initSubjects();
        int i = getDialogParam().LIZ;
        DataCenter dataCenter2 = getDialogParam().LIZIZ;
        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
        C1900007Pn.LIZ = i;
        if (i != 1 && i != 2) {
            str = "unknown";
        } else {
            str = "send_barrage";
        }
        C1900007Pn.LIZIZ = str;
        C1900007Pn.LIZJ = dataCenter2;
        this.isDialogDestroyed = false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (AnonymousClass0701.LIZ().LIZ()) {
                i = 19;
            } else {
                i = 3;
            }
            window.setSoftInputMode(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!this.isDialogDestroyed) {
            super.show(manager, str);
            C07F3.LIZLLL().LIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        WidgetManager widgetManagerOf = WidgetManager.of(this, view);
        this.widgetManager = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(getDialogParam().LIZIZ);
        }
        WidgetManager widgetManager = this.widgetManager;
        if (widgetManager != null) {
            widgetManager.load(R.id.xr8, this.vsSendDanmuPanelWidget);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.rootView = (InputLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.emptyView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(this, 125));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
