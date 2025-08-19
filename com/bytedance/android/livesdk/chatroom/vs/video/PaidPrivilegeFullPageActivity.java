package com.bytedance.android.livesdk.chatroom.vs.video;

import X.C06ZM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1505605oB;
import X.C1877107Gs;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdkapi.paid.PaidPrivilegeItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;

/* loaded from: classes53.dex */
public final class PaidPrivilegeFullPageActivity extends AppCompatActivity {
    public static final /* synthetic */ int c = 0;
    public PaidPrivilegeItem a;
    public MultiVideoFragment b;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        MultiVideoFragment multiVideoFragment = this.b;
        if (multiVideoFragment != null) {
            C06ZM.LIZ(multiVideoFragment.q);
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.b = null;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.vi.PaidPrivilegeFullPageActivity", "com_bytedance_android_livesdk_chatroom_vs_video_PaidPrivilegeFullPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.vs.vi.PaidPrivilegeFullPageActivity", "com_bytedance_android_livesdk_chatroom_vs_video_PaidPrivilegeFullPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object serializable;
        Integer type;
        Window window;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        String name = PaidPrivilegeFullPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1505605oB.LIZ(getWindow());
        C1505605oB.LIZLLL(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d400d);
        Intent intent = getIntent();
        PaidPrivilegeItem paidPrivilegeItem = null;
        if (intent != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "paid_privilege_arguments")) != null) {
            serializable = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getSerializable("paid_privilege_item");
        } else {
            serializable = null;
        }
        if (serializable instanceof PaidPrivilegeItem) {
            paidPrivilegeItem = (PaidPrivilegeItem) serializable;
        }
        this.a = paidPrivilegeItem;
        if (paidPrivilegeItem != null && paidPrivilegeItem.getNeedBanRecord4Paid() && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
        }
        PaidPrivilegeItem paidPrivilegeItem2 = this.a;
        if (paidPrivilegeItem2 != null && (type = paidPrivilegeItem2.getType()) != null) {
            if (type.intValue() == 5) {
                String hybridSchema = paidPrivilegeItem2.getHybridSchema();
                C1877107Gs c1877107Gs = new C1877107Gs();
                c1877107Gs.c = hybridSchema;
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.hkp, c1877107Gs);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            if (type.intValue() != 6) {
                return;
            }
            MultiVideoFragment multiVideoFragment = new MultiVideoFragment();
            multiVideoFragment.c = paidPrivilegeItem2;
            FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.hkp, multiVideoFragment);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            this.b = multiVideoFragment;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PaidPrivilegeFullPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
