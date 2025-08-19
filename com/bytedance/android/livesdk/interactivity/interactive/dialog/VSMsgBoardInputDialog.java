package com.bytedance.android.livesdk.interactivity.interactive.dialog;

import O.O;
import X.AbstractC1607590rpK;
import X.AbstractC212611182c;
import X.C07F3;
import X.C1582890rBU;
import X.C1943707ce;
import X.InterfaceC1607360rox;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.interact.IVSInputDialog;
import com.bytedance.android.livesdkapi.interact.InputDraft;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class VSMsgBoardInputDialog extends DialogFragment implements IVSInputDialog {
    public static final C1943707ce Companion = new Object() { // from class: X.07ce
    };
    public final int DANMU_MAX_LENGTH = 15;
    public List<VSInputPanelSectionContainer> containerList = new ArrayList();
    public DataCenter innerDataCenter;
    public IVSInputDialog.InputListener innerInputListener;
    public VSInputPanelAttrs inputAttrs;
    public AbstractC1607590rpK inputPanelBridges;
    public boolean isAnchor;
    public boolean isSending;
    public boolean mKeyboardShown;
    public boolean mRestoreKeyboardWhenResume;
    public MeasureLinearLayout rootView;

    public void findViewByIds(ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
    }

    public int getLayoutId() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void hideSoftKeyBoard() {
    }

    public void initFramework(ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
    }

    public void sendLiveInputEvent() {
    }

    public final List<VSInputPanelSectionContainer> getContainerList() {
        return this.containerList;
    }

    public final int getDANMU_MAX_LENGTH() {
        return this.DANMU_MAX_LENGTH;
    }

    public final DataCenter getInnerDataCenter() {
        return this.innerDataCenter;
    }

    public final IVSInputDialog.InputListener getInnerInputListener() {
        return this.innerInputListener;
    }

    public final VSInputPanelAttrs getInputAttrs() {
        return this.inputAttrs;
    }

    public final AbstractC1607590rpK getInputPanelBridges() {
        return this.inputPanelBridges;
    }

    public boolean getMKeyboardShown() {
        return this.mKeyboardShown;
    }

    public boolean getMRestoreKeyboardWhenResume() {
        return this.mRestoreKeyboardWhenResume;
    }

    public final MeasureLinearLayout getRootView() {
        return this.rootView;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public Map<String, String> getSendParams() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void onSendFailed() {
        this.isSending = false;
        ToastUtil.centerToast("发送失败，请稍后再试");
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void onSendSuccess() {
        EditText editText;
        AbstractC1607590rpK abstractC1607590rpK = this.inputPanelBridges;
        if (abstractC1607590rpK != null && (editText = abstractC1607590rpK.LJFF) != null) {
            editText.setText("");
        }
        dismissInputDialog();
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void dismissInputDialog() {
        try {
            hideSoftKeyBoard();
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.vsm4", "disinpdi", "java/lang/Exception", ProfileManager.VERSION);
            C1582890rBU.LIZIZ(O.C("dismiss input dialog V3 exception: ", e.getMessage()));
        }
    }

    public void sendComment() {
        EditText editText;
        EditText editText2;
        Editable text;
        AbstractC1607590rpK abstractC1607590rpK = this.inputPanelBridges;
        if (abstractC1607590rpK != null && (editText = abstractC1607590rpK.LJFF) != null && editText.getText() != null) {
            AbstractC1607590rpK abstractC1607590rpK2 = this.inputPanelBridges;
            if (abstractC1607590rpK2 != null && (editText2 = abstractC1607590rpK2.LJFF) != null && (text = editText2.getText()) != null) {
                String string = text.toString();
                if (StringsKt__StringsKt.isBlank(string)) {
                    C1582890rBU.LIZIZ("send click error, invalide content ");
                    return;
                }
                if (this.innerInputListener == null) {
                    C1582890rBU.LIZIZ("V3 send click error, listener null");
                    return;
                } else {
                    if (this.isSending) {
                        return;
                    }
                    this.isSending = true;
                    actualSendTextMessage(string);
                    return;
                }
            }
            return;
        }
        C1582890rBU.LIZIZ("V3 send click error, text null");
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void setDataCenter(DataCenter dataCenter) {
        this.innerDataCenter = dataCenter;
    }

    public final void setInnerDataCenter(DataCenter dataCenter) {
        this.innerDataCenter = dataCenter;
    }

    public final void setInnerInputListener(IVSInputDialog.InputListener inputListener) {
        this.innerInputListener = inputListener;
    }

    public final void setInputAttrs(VSInputPanelAttrs vSInputPanelAttrs) {
        this.inputAttrs = vSInputPanelAttrs;
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void setInputListener(IVSInputDialog.InputListener inputListener) {
        this.innerInputListener = inputListener;
    }

    public final void setInputPanelBridges(AbstractC1607590rpK abstractC1607590rpK) {
        this.inputPanelBridges = abstractC1607590rpK;
    }

    public void setMKeyboardShown(boolean z) {
        this.mKeyboardShown = z;
    }

    public void setMRestoreKeyboardWhenResume(boolean z) {
        this.mRestoreKeyboardWhenResume = z;
    }

    public final void setRootView(MeasureLinearLayout measureLinearLayout) {
        this.rootView = measureLinearLayout;
    }

    public final void setContainerList(List<VSInputPanelSectionContainer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.containerList = list;
    }

    private final void actualSendTextMessage(String str) {
        IVSInputDialog.InputListener inputListener = this.innerInputListener;
        if (inputListener != null) {
            inputListener.onSendMessage(str, getSendParams());
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120bd1);
        super.onCreate(bundle);
        setCancelable(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        setMRestoreKeyboardWhenResume(getMKeyboardShown());
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void updateInput(String str) {
        AbstractC1607590rpK abstractC1607590rpK;
        EditText editText;
        if (str != null && (abstractC1607590rpK = this.inputPanelBridges) != null && (editText = abstractC1607590rpK.LJFF) != null) {
            editText.setText(str);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        MeasureLinearLayout measureLinearLayout = this.rootView;
        if (measureLinearLayout != null) {
            measureLinearLayout.onScreenChange();
        }
        dismissInputDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        Window window;
        Window window2;
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setLayout(-1, -1);
        }
        if (PadConfigUtils.LIZJ() && !OrientationUtils.LJI(getActivity()) && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        boolean z;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        boolean z2 = false;
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(19);
            boolean zLJIIIIZZ = OrientationUtils.LJIIIIZZ(activity);
            if (PadConfigUtils.LIZJ()) {
                zLJIIIIZZ = OrientationUtils.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 1) {
                z2 = true;
            }
            if (PadConfigUtils.LIZJ()) {
                z2 = !OrientationUtils.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
            }
            if (zLJIIIIZZ || (!(z = this.isAnchor) && !DigHoleScreenUtil.LIZIZ(activity, z2, z))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Editable text;
        EditText editText;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C07F3.LIZLLL().LIZJ = false;
        C07F3.LIZLLL().LJFF();
        Iterator<VSInputPanelSectionContainer> it = this.containerList.iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<VSInputSectionType, InterfaceC1607360rox>> it2 = it.next().getSectionProviders().entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().LIZLLL();
            }
        }
        IVSInputDialog.InputListener inputListener = this.innerInputListener;
        if (inputListener != null) {
            AbstractC1607590rpK abstractC1607590rpK = this.inputPanelBridges;
            if (abstractC1607590rpK != null && (editText = abstractC1607590rpK.LJFF) != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            inputListener.onDismiss(new InputDraft(text), this.isSending);
        }
        setMRestoreKeyboardWhenResume(false);
        setMKeyboardShown(false);
        this.isSending = false;
        super.onDismiss(dialog);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "input dialog V3 dismiss");
        this.innerInputListener = null;
    }

    @Override // com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void show(Activity activity, String str) {
        if (activity instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            show(supportFragmentManager, str);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.show(manager, str);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "input dialog v3 show");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.showNow(manager, str);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "input dialog V3 showNow");
    }

    public void tryRestoreSoftKeyboard(final long j, final int i, final int i2) {
        final EditText editText;
        AbstractC1607590rpK abstractC1607590rpK = this.inputPanelBridges;
        if (abstractC1607590rpK != null && abstractC1607590rpK.LJFF != null && i <= i2 && abstractC1607590rpK != null && (editText = abstractC1607590rpK.LJFF) != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.07cd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.isResumed() && this.a.getMKeyboardShown() && this.a.getContext() != null) {
                        C1303204wd.LIZIZ(this.a.getContext(), editText);
                        this.a.tryRestoreSoftKeyboard(j, i + 1, i2);
                    } else {
                        C1582890rBU.LIZIZ("V3 tryRestoreSoftKeyboard return");
                    }
                }
            }, j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        MeasureLinearLayout measureLinearLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutId(), viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof MeasureLinearLayout) {
            measureLinearLayout = (MeasureLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            measureLinearLayout = null;
        }
        this.rootView = measureLinearLayout;
        if (measureLinearLayout == null) {
            ALogger.e("VSMsgBoardInputDialog", "inflate root view error");
            return null;
        }
        findViewByIds(measureLinearLayout);
        initFramework(measureLinearLayout);
        return this.rootView;
    }
}
