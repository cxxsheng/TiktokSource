package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.AbstractC210092173f;
import X.AnonymousClass1768;
import X.C0X5W;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1635430sYE;
import X.C176B;
import X.C176C;
import X.C20936016pX;
import X.C20940816qJ;
import X.InterfaceC1635460sYH;
import X.InterfaceC20867216eR;
import Y.ACListenerS69S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class InteractPKTimeDialogFragment extends LiveDialogFragment {
    public static final C1635430sYE Companion = new Object() { // from class: X.0sYE
    };
    public boolean isFromAnchorInteractSetting;
    public boolean isFromPeakPeriodTip;
    public InterfaceC1635460sYH mConfirmListener;
    public AbstractC210092173f mPkSettingFragment;
    public C176B mSettingFragment;
    public int mTimeIndex;
    public int[] mTimeList;
    public View mTvCancel;
    public View mTvConfirm;
    public C0X5W mWheelPicker;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPKTimeDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "InteractPKTimeDialogFragment";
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

    public InteractPKTimeDialogFragment() {
        this.mTimeList = new int[]{120, 300, 600, 900};
        C20940816qJ c20940816qJ = C20940816qJ.LIZ;
        c20940816qJ.getClass();
        if (((Boolean) C20940816qJ.LJIIL.getValue(c20940816qJ, C20940816qJ.LIZIZ[10])).booleanValue()) {
            this.mTimeList = new int[]{10, 30, 60, 90, 120, 180, 300, 600, 900};
        }
    }

    private final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        View view = getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0iz_res_0x7f0aaccf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mTvCancel = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0i0_res_0x7f0aacd0);
        }
        this.mTvConfirm = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.mTvCancel;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS69S0100000_32(this, 22));
        }
        View view3 = this.mTvConfirm;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS69S0100000_32(this, 23));
        }
        HashMap map = new HashMap();
        if (this.isFromPeakPeriodTip) {
            str = "hint_bar";
        } else {
            str = "set_panel";
        }
        map.put("request_page", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_time_setting_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c14);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0sYG
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    private final String convertTime(int i) {
        if (i < 60) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119c21, Integer.valueOf(i));
            Intrinsics.checkNotNull(strLJJIIJ);
            return strLJJIIJ;
        }
        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119c20, Integer.valueOf(i / 60));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
        return strLJJIIJ2;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    @JvmStatic
    public static final InteractPKTimeDialogFragment newInstance(AbstractC210092173f abstractC210092173f, int i) {
        Companion.getClass();
        InteractPKTimeDialogFragment interactPKTimeDialogFragment = new InteractPKTimeDialogFragment();
        interactPKTimeDialogFragment.mPkSettingFragment = abstractC210092173f;
        interactPKTimeDialogFragment.mTimeIndex = i;
        interactPKTimeDialogFragment.isFromAnchorInteractSetting = false;
        return interactPKTimeDialogFragment;
    }

    @JvmStatic
    public static final InteractPKTimeDialogFragment newInstance(C176B c176b, int i) {
        Companion.getClass();
        InteractPKTimeDialogFragment interactPKTimeDialogFragment = new InteractPKTimeDialogFragment();
        interactPKTimeDialogFragment.mSettingFragment = c176b;
        interactPKTimeDialogFragment.mTimeIndex = i;
        interactPKTimeDialogFragment.isFromAnchorInteractSetting = true;
        return interactPKTimeDialogFragment;
    }

    public static final void initView$lambda$5(InteractPKTimeDialogFragment interactPKTimeDialogFragment, View view) {
        String str;
        C0X5W c0x5w = interactPKTimeDialogFragment.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w);
        int currentItemPosition = c0x5w.getCurrentItemPosition();
        if (currentItemPosition >= 0) {
            int[] iArr = interactPKTimeDialogFragment.mTimeList;
            if (currentItemPosition < iArr.length) {
                if (interactPKTimeDialogFragment.isFromPeakPeriodTip) {
                    C176C.LIZJ(iArr[currentItemPosition], currentItemPosition, false);
                    InterfaceC1635460sYH interfaceC1635460sYH = interactPKTimeDialogFragment.mConfirmListener;
                    if (interfaceC1635460sYH != null) {
                        Intrinsics.checkNotNull(interfaceC1635460sYH);
                        interfaceC1635460sYH.onConfirm();
                    }
                } else if (interactPKTimeDialogFragment.isFromAnchorInteractSetting) {
                    C176B c176b = interactPKTimeDialogFragment.mSettingFragment;
                    Intrinsics.checkNotNull(c176b);
                    c176b.EV(interactPKTimeDialogFragment.mTimeList[currentItemPosition], currentItemPosition);
                    C176C.LIZIZ();
                } else {
                    AbstractC210092173f abstractC210092173f = interactPKTimeDialogFragment.mPkSettingFragment;
                    Intrinsics.checkNotNull(abstractC210092173f);
                    abstractC210092173f.EV(interactPKTimeDialogFragment.mTimeList[currentItemPosition], currentItemPosition);
                    C176C.LIZIZ();
                }
                if (interactPKTimeDialogFragment.isFromPeakPeriodTip || C176C.LIZ(System.currentTimeMillis())) {
                    String strValueOf = String.valueOf(Calendar.getInstance().get(6));
                    KProperty<Object>[] kPropertyArr = AnonymousClass1768.LIZ;
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    AnonymousClass1768.LJLI.setValue(null, AnonymousClass1768.LIZ[75], strValueOf);
                }
                interactPKTimeDialogFragment.dismiss();
                HashMap map = new HashMap();
                if (interactPKTimeDialogFragment.isFromPeakPeriodTip) {
                    str = "hint_bar";
                } else {
                    str = "set_panel";
                }
                map.put("request_page", str);
                map.put("pk_time", String.valueOf(interactPKTimeDialogFragment.mTimeList[currentItemPosition] / 60));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_time_setting_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ArrayList arrayList = new ArrayList();
        for (int i : this.mTimeList) {
            arrayList.add(convertTime(i));
        }
        int i2 = this.mTimeIndex;
        if (i2 < 0 || i2 >= arrayList.size()) {
            this.mTimeIndex = 1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a65, viewGroup, false);
        C0X5W c0x5w = new C0X5W(getContext());
        this.mWheelPicker = c0x5w;
        Intrinsics.checkNotNull(c0x5w);
        c0x5w.setData(arrayList);
        C0X5W c0x5w2 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w2);
        c0x5w2.setIndicator(true);
        C0X5W c0x5w3 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w3);
        c0x5w3.setIndicatorSize(3);
        C0X5W c0x5w4 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w4);
        c0x5w4.setItemTextSize((int) UIUtils.dip2Px(getContext(), 16.0f));
        C0X5W c0x5w5 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w5);
        c0x5w5.setSelectItemTextSize((int) UIUtils.dip2Px(getContext(), 18.0f));
        C0X5W c0x5w6 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w6);
        c0x5w6.setItemTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#a0404040"));
        C0X5W c0x5w7 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w7);
        c0x5w7.setSelectedItemTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        C0X5W c0x5w8 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w8);
        c0x5w8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        C0X5W c0x5w9 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w9);
        c0x5w9.LJFF(this.mTimeIndex, false);
        C0X5W c0x5w10 = this.mWheelPicker;
        Intrinsics.checkNotNull(c0x5w10);
        c0x5w10.setItemSpace(27);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_q_res_0x7f0aca9f);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).addView(this.mWheelPicker);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
