package com.bytedance.android.livesdk.interactivity.comment.newinput.view;

import X.C0C7H;
import X.C1585100rF3;
import X.C2269801Dm3;
import X.InterfaceC1585090rF2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.backtrack.HighlightVideoPreviewView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class HighlightPreviewDialog extends DialogFragment {
    public static final C1585100rF3 Companion = new Object() { // from class: X.0rF3
    };
    public ImageView backIv;
    public InterfaceC1585090rF2 panelListener;
    public C2269801Dm3 previewData;
    public HighlightVideoPreviewView previewView;
    public RelativeLayout rootView;

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC1585090rF2 interfaceC1585090rF2 = this.panelListener;
        if (interfaceC1585090rF2 != null) {
            interfaceC1585090rF2.onShow();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120be5);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1585090rF2 interfaceC1585090rF2 = this.panelListener;
        if (interfaceC1585090rF2 != null) {
            interfaceC1585090rF2.onDismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RelativeLayout relativeLayout;
        HighlightVideoPreviewView highlightVideoPreviewView;
        HighlightVideoPreviewView highlightVideoPreviewView2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3c48, viewGroup, false);
        ImageView imageView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof RelativeLayout) {
            relativeLayout = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            relativeLayout = null;
        }
        this.rootView = relativeLayout;
        InterfaceC1585090rF2 interfaceC1585090rF2 = this.panelListener;
        if (interfaceC1585090rF2 != null) {
            interfaceC1585090rF2.onShow();
        }
        if (C0C7H.LJIIJ().LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119a2e);
        }
        RelativeLayout relativeLayout2 = this.rootView;
        if (relativeLayout2 != null) {
            highlightVideoPreviewView = (HighlightVideoPreviewView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout2, R.id.ult);
        } else {
            highlightVideoPreviewView = null;
        }
        this.previewView = highlightVideoPreviewView;
        RelativeLayout relativeLayout3 = this.rootView;
        if (relativeLayout3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout3, R.id.iv_back);
        }
        this.backIv = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 755));
        }
        C2269801Dm3 c2269801Dm3 = this.previewData;
        if (c2269801Dm3 != null && (highlightVideoPreviewView2 = this.previewView) != null) {
            highlightVideoPreviewView2.setPreviewData(c2269801Dm3);
        }
        return this.rootView;
    }
}
