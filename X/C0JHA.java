package X;

import Y.ATListenerS619S0100000_11;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.minigame.merge.miniapp.view.swipeback.SwipeBackLayout;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0JHA, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JHA extends AbstractActivityC494880JMd implements C0JSZ {
    public SwipeBackLayout c;
    public boolean d;
    public C0JSS e;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
    }

    @Override // X.AbstractActivityC494880JMd, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C0JSS c0jss = this.e;
        if (c0jss != null) {
            ((ArrayList) c0jss.LIZ).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0jss);
            ((ArrayList) this.e.LIZ).remove(this);
            this.e = null;
        }
        super.onDestroy();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.v.swipeback.SwipeBackActivity", "com_minigame_merge_miniapp_view_swipeback_SwipeBackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable() { // from class: X.0JHB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JSS c0jss = this.a.e;
                if (c0jss != null) {
                    c0jss.LIZJ();
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX() > 0.0f) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
        }
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final View findViewById(int i) {
        SwipeBackLayout swipeBackLayout;
        View viewFindViewById = super.findViewById(i);
        if (viewFindViewById == null && (swipeBackLayout = this.c) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(swipeBackLayout, i);
        }
        return viewFindViewById;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.c.LIZ(this);
    }

    @Override // X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundDrawable(null);
        this.c = new SwipeBackLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new ViewGroup.LayoutParams(-1, -1));
        C0JSS c0jss = new C0JSS(this);
        this.e = c0jss;
        c0jss.LIZ(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.c, new ATListenerS619S0100000_11(this, 2));
        this.c.setOnSwipeBackListener(new InterfaceC2266281DgN() { // from class: X.0JHC
            @Override // X.InterfaceC2266281DgN
            public final void LIZ(FragmentActivity fragmentActivity) {
                this.LIZ.finish();
            }
        });
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
    }

    @Override // X.C0JSZ
    public final void onKeyboardHeightChanged(int i, int i2) {
        if (i > 0) {
            this.d = true;
        } else {
            this.d = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
