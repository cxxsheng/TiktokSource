package X;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820530W0q extends C0W06 {
    public final Lazy c;

    @Override // X.C0W08
    public final boolean isVisible() {
        Integer cache = SharePrefCache.inst().getCanIm().getCache();
        if (cache == null || cache.intValue() != 1 || IMProxy.get().isImReduction() || !ComplianceServiceProvider.parentalService().showChatLockEntrance()) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        ChatBlockSetting chatBlockSettingLJIIJ;
        ArrayList<String> arrayListLIZ;
        InterfaceC821540W4n spService;
        Intent intent = new Intent();
        intent.putExtra("enter_from", "privacy_setting");
        PrivacyManagerChatSettingFragmentV2 privacyManagerChatSettingFragmentV2LIZ = C820520W0p.LIZ(intent);
        InterfaceC821540W4n spService2 = IMProxy.get().getSpService();
        if (spService2 != null && (chatBlockSettingLJIIJ = spService2.LJIIJ()) != null && (arrayListLIZ = chatBlockSettingLJIIJ.LIZ()) != null && arrayListLIZ.isEmpty() && chatBlockSettingLJIIJ.LJI() == 0 && chatBlockSettingLJIIJ.LIZIZ() == 1) {
            ChatBlockSetting chatBlockSetting = new ChatBlockSetting(0, chatBlockSettingLJIIJ.LIZJ(), chatBlockSettingLJIIJ.LJ(), chatBlockSettingLJIIJ.LIZLLL(), new ArrayList(), chatBlockSettingLJIIJ.LIZ(), chatBlockSettingLJIIJ.LJI());
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (spService = iIMService.getSpService()) != null) {
                spService.LIZ(GsonUtil.toJson(chatBlockSetting));
            }
            PrivacySettingViewModel privacySettingViewModel = this.b;
            if (privacySettingViewModel != null) {
                privacySettingViewModel.Zk1(chatBlockSetting, AFLambdaS377S0000000_19.get$arr$(476));
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        fragmentTransactionBeginTransaction.replace(R.id.un6, privacyManagerChatSettingFragmentV2LIZ, (String) null);
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820530W0q(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragmentActivity, 571));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820530W0q.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(C820530W0q c820530W0q, View view) {
        String simpleName;
        c820530W0q.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            c820530W0q.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820530W0q.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyPrivateMessagePermissionItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyPrivateMessagePermissionItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
