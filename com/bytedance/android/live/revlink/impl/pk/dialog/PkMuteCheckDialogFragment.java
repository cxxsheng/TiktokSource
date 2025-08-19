package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903816kL;
import X.C20903916kM;
import X.C20935816pV;
import X.C20936016pX;
import X.C210158175t;
import X.C210257179o;
import X.C658270Pl8;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import Y.ACListenerS80S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkMuteCheckDialogFragment extends LiveDialogFragment {
    public static final C210158175t Companion = new Object() { // from class: X.175t
    };
    public View mCancelButton;
    public View mCheckMuteButton;
    public View.OnClickListener mCheckMuteEndListener;
    public View mCloseIcon;
    public Boolean mIsToAll;
    public AppCompatRadioButton mRbButton;
    public View mRbLayuout;
    public String mTargetNickname;
    public TextView mTitle;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/PkMuteCheckDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PkMuteCheckDialogFragment";
    }

    public final Boolean getMIsToAll() {
        return this.mIsToAll;
    }

    public final String getMTargetNickname() {
        return this.mTargetNickname;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        Dialog dialog = getDialog();
        Context context = getContext();
        if (dialog != null && context != null) {
            Dialog dialog2 = getDialog();
            Intrinsics.checkNotNull(dialog2);
            View currentFocus = dialog2.getCurrentFocus();
            if (currentFocus == null) {
                return;
            }
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    private final void initView() {
        String strLIZJ;
        long jLJFF;
        String str;
        C20903816kL c20903816kLLJIIIZ;
        TextView textView;
        View view;
        View view2 = getView();
        Intrinsics.checkNotNull(view2);
        this.mCancelButton = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._090_res_0x7f0ab120);
        this.mCheckMuteButton = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0___res_0x7f0ab155);
        this.mCloseIcon = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._098_res_0x7f0ab128);
        this.mRbLayuout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vfk);
        this.mRbButton = (AppCompatRadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qp7);
        this.mTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_title);
        View view3 = this.mCancelButton;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS80S0100000_43(this, 56));
        }
        View.OnClickListener onClickListener = this.mCheckMuteEndListener;
        if (onClickListener != null && (view = this.mCheckMuteButton) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
        }
        View view4 = this.mCloseIcon;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS80S0100000_43(this, 57));
        }
        View view5 = this.mRbLayuout;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS80S0100000_43(this, 59));
        }
        View view6 = this.mCloseIcon;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        TextView textView2 = this.mTitle;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b80, this.mTargetNickname));
        }
        Boolean bool = this.mIsToAll;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && (textView = this.mTitle) != null) {
            textView.setText(C1419670mwE.LIZIZ(R.string.__res_0x7f119b81, new Object[0]));
        }
        HashMap map = new HashMap();
        map.put("action_type", "show");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null) {
            strLIZJ = c20900016jjLJJJJZI.LIZJ();
        } else {
            strLIZJ = "";
        }
        map.put("connection_type", strLIZJ);
        map.put("anchor_cnt", ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkAnchorCount());
        map.put("is_mention_again", "0");
        C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ2 != null && c20903816kLLJIIIZ2.LJIIIIZZ() == 0 && (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) != null) {
            jLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            jLJFF = 0;
        }
        if (Intrinsics.areEqual(this.mIsToAll, bool2)) {
            str = "livesdk_connection_mute_all_window";
        } else {
            str = "livesdk_connection_mute_window";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZLLL(jLJFF);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setCheckMuteListener(View.OnClickListener onClickListener) {
        this.mCheckMuteEndListener = onClickListener;
    }

    public final void setMIsToAll(Boolean bool) {
        this.mIsToAll = bool;
    }

    public final void setMTargetNickname(String str) {
        this.mTargetNickname = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.175s
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    private final String interceptNickname(String str) {
        if (str != null && str.length() != 0) {
            if (str.length() > 7) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = str.substring(0, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b83);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iLIZJ;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            if (PadConfigUtils.LIZ()) {
                iLIZJ = -2;
            } else {
                iLIZJ = C1621630sBy.LIZJ(180.0f);
            }
            attributes.height = iLIZJ;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    public static final void initView$lambda$7(PkMuteCheckDialogFragment pkMuteCheckDialogFragment, View view) {
        boolean z;
        AppCompatRadioButton appCompatRadioButton = pkMuteCheckDialogFragment.mRbButton;
        boolean z2 = false;
        if (appCompatRadioButton != null) {
            if (appCompatRadioButton.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            appCompatRadioButton.setChecked(!z);
        }
        if (Intrinsics.areEqual(pkMuteCheckDialogFragment.mIsToAll, Boolean.TRUE)) {
            AppCompatRadioButton appCompatRadioButton2 = pkMuteCheckDialogFragment.mRbButton;
            if (appCompatRadioButton2 != null && appCompatRadioButton2.isChecked()) {
                z2 = true;
            }
            AnonymousClass1768.LJJJJJ.setValue(null, AnonymousClass1768.LIZ[45], Boolean.valueOf(!z2));
            return;
        }
        AppCompatRadioButton appCompatRadioButton3 = pkMuteCheckDialogFragment.mRbButton;
        if (appCompatRadioButton3 != null && appCompatRadioButton3.isChecked()) {
            z2 = true;
        }
        AnonymousClass1768.LJJJJIZL.setValue(null, AnonymousClass1768.LIZ[44], Boolean.valueOf(!z2));
    }

    public static final void initView$lambda$5(PkMuteCheckDialogFragment pkMuteCheckDialogFragment, View view) {
        String strLIZJ;
        String str;
        long jLJFF;
        String str2;
        C20903816kL c20903816kLLJIIIZ;
        pkMuteCheckDialogFragment.dismiss();
        HashMap map = new HashMap();
        map.put("action_type", "click");
        map.put("click_content", "cancel");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null) {
            strLIZJ = c20900016jjLJJJJZI.LIZJ();
        } else {
            strLIZJ = "";
        }
        map.put("connection_type", strLIZJ);
        map.put("anchor_cnt", ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkAnchorCount());
        if (AnonymousClass1768.LJFF()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_mention_again", str);
        C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ2 != null && c20903816kLLJIIIZ2.LJIIIIZZ() == 0 && (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) != null) {
            jLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            jLJFF = 0;
        }
        if (Intrinsics.areEqual(pkMuteCheckDialogFragment.mIsToAll, Boolean.TRUE)) {
            str2 = "livesdk_connection_mute_all_window";
        } else {
            str2 = "livesdk_connection_mute_window";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZLLL(jLJFF);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39bf, viewGroup, false);
    }
}
