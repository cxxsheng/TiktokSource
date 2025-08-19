package com.bytedance.android.livesdk.chatroom.ui;

import X.C0QIM;
import X.C0QIN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1621630sBy;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class EditIntroductionActivity extends AppCompatActivity {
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
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ui.EditIntroductionActivity", "com_bytedance_android_livesdk_chatroom_ui_EditIntroductionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.ui.EditIntroductionActivity", "com_bytedance_android_livesdk_chatroom_ui_EditIntroductionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        boolean z;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Bundle extras;
        String string3;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        Bundle extras5;
        String string4;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null && (extras5 = intent.getExtras()) != null && (string4 = extras5.getString("upload_callback_key")) != null && ((LinkedHashMap) C0QIN.LIZ).get(string4) == null) {
            ALogger.i("EditIntroductionActivityLog", "upload callback is null, finish edit activity");
            finish();
        }
        int iLJ = C1621630sBy.LJ(R.color.white);
        Window window = getWindow();
        if (window != null && window.getStatusBarColor() != iLJ) {
            window.setStatusBarColor(iLJ);
        }
        C0QIM.LIZ(getWindow(), 8192);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3c80);
        EditIntroductionFragment editIntroductionFragment = new EditIntroductionFragment();
        Bundle bundle2 = new Bundle();
        Intent intent2 = getIntent();
        if (intent2 != null && (extras4 = intent2.getExtras()) != null) {
            string = extras4.getString("upload_callback_key");
        } else {
            string = null;
        }
        bundle2.putString("upload_callback_key", string);
        Intent intent3 = getIntent();
        String str = "";
        if (intent3 == null || (extras3 = intent3.getExtras()) == null || (string2 = extras3.getString("edit_content")) == null) {
            string2 = "";
        }
        bundle2.putString("edit_content", string2);
        Intent intent4 = getIntent();
        if (intent4 != null && (extras2 = intent4.getExtras()) != null) {
            z = extras2.getBoolean("add_image_directly");
        } else {
            z = false;
        }
        bundle2.putBoolean("add_image_directly", z);
        Intent intent5 = getIntent();
        if (intent5 != null && (extras = intent5.getExtras()) != null && (string3 = extras.getString("upload_image_url_perfix_key")) != null) {
            str = string3;
        }
        bundle2.putString("upload_image_url_perfix_key", str);
        editIntroductionFragment.setArguments(bundle2);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(R.id.hf4, editIntroductionFragment);
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
