package X;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.view.NoViewActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.153m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractActivityC205003153m extends FragmentActivity implements NoViewActivity {
    public static int d;
    public final boolean a = true;
    public boolean b;
    public FrameLayout c;

    public abstract int W3();

    public void initActions() {
    }

    public abstract void initData();

    public abstract void initViews();

    public static boolean X3() {
        if (d > 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.a) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.b) {
            d--;
            this.b = true;
            C204989152y.LJII();
            if (!X3()) {
                C204989152y.LJIILJJIL();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.di.BaseDialogActivity", "com_bytedance_ug_sdk_luckydog_window_dialog_BaseDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        if (!isFinishing()) {
            d--;
            this.b = true;
        }
        super.finish();
        overridePendingTransition(0, 0);
        C204989152y.LJII();
        if (!X3()) {
            C204989152y.LJIILJJIL();
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        d++;
        IDialogCallback iDialogCallback = C204989152y.LIZJ;
        if (iDialogCallback != null) {
            iDialogCallback.onShow();
        }
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0b65);
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, -1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
                window.setStatusBarColor(0);
            }
            overridePendingTransition(0, 0);
            this.c = (FrameLayout) findViewById(R.id.lal);
            int iW3 = W3();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (iW3 > 0) {
                LayoutInflater.from(this).inflate(iW3, this.c);
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            initViews();
            initData();
            initActions();
            C204989152y.LIZIZ = false;
            new WeakReference(this);
            LuckyDogALog.i("BaseDialogActivity", "onCreateCostTime= " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", inflateCostTime= " + jCurrentTimeMillis3);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.di.BaseDialogActivity", "com_bytedance_ug_sdk_luckydog_window_dialog_BaseDialogActivity__onCreate$___twin___", "java/lang/RuntimeException", ProfileManager.VERSION);
            LuckyDogALog.e("BaseDialogActivity", e.getMessage());
            String name2 = getClass().getName();
            String message = e.getMessage();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("dialog_name", name2).put("os_version", Build.VERSION.SDK_INT).put("error_msg", message);
                LuckyDogAppLog.onAppLogEvent("luckydog_dialog_crash", jSONObject);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendDialogCrashEvent", "org/json/JSONException", ProfileManager.VERSION);
                LuckyDogLogger.e("WindowEventHelper", e2.getLocalizedMessage(), e2);
            }
            C204989152y.LIZIZ = false;
            finish();
        }
    }
}
