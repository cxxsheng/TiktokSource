package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view;

import X.C07F3;
import X.C1443540nYj;
import X.C624702Pa;
import X.InterfaceC1621510sBm;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppChooseListSettingDialog extends DialogFragment {
    public static final C1443540nYj Companion = new Object() { // from class: X.0nYj
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public MemoryStatus memoryStatus;
    public boolean showTalentTip;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getAttributes().windowAnimations = R.style.__res_0x7f120b8a;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded()) {
            return;
        }
        C07F3.LIZLLL().LIZ();
        C624702Pa.LJIIJJI(this, "mDismissed", Boolean.FALSE);
        C624702Pa.LJIIJJI(this, "mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.qqb);
        MemoryStatus memoryStatus = this.memoryStatus;
        MemoryStatus memoryStatus2 = null;
        if (memoryStatus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memoryStatus");
            memoryStatus = null;
        }
        int i = memoryStatus.a;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        liveSwitchButton.setChecked(z);
        if (this.showTalentTip) {
            _$_findCachedViewById(R.id.z01).setVisibility(0);
        }
        ((LiveSwitchButton) _$_findCachedViewById(R.id.qqb)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0nYg
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z2) {
                int i2;
                if (z2) {
                    i2 = R.string.__res_0x7f11a82c;
                } else {
                    i2 = R.string.__res_0x7f11a82a;
                }
                ToastUtil.centerToast(i2);
                ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).updateMemoryStatus(1, z2);
            }
        });
        _$_findCachedViewById(R.id.f2r).setVisibility(0);
        _$_findCachedViewById(R.id.skl).setVisibility(0);
        LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) _$_findCachedViewById(R.id.skk);
        MemoryStatus memoryStatus3 = this.memoryStatus;
        if (memoryStatus3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memoryStatus");
        } else {
            memoryStatus2 = memoryStatus3;
        }
        liveSwitchButton2.setChecked(memoryStatus2.LIZJ());
        ((LiveSwitchButton) _$_findCachedViewById(R.id.skk)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0nYe
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z2) {
                int i2;
                if (z2) {
                    i2 = R.string.__res_0x7f11a829;
                } else {
                    i2 = R.string.__res_0x7f11a828;
                }
                ToastUtil.centerToast(i2);
                ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).updateMemoryStatus(2, z2);
                if (z2) {
                    ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).reportDefaultOpenFirstExplainCardOn("", "panel_setting");
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 291));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fde, viewGroup, false);
    }
}
