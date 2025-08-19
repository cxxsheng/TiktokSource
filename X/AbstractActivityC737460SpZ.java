package X;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0SpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractActivityC737460SpZ extends ActivityC1298470jmk {
    public View d;
    public int e;
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public ViewOnLayoutChangeListenerC737450SpY f = new View.OnLayoutChangeListener() { // from class: X.0SpY
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            AbstractActivityC737460SpZ abstractActivityC737460SpZ = this.a;
            abstractActivityC737460SpZ.getClass();
            if (i4 != i8) {
                int iLJFF = C706770RhA.LJFF(abstractActivityC737460SpZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i8);
                sb.append("->");
                sb.append(i4);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(abstractActivityC737460SpZ.e);
                sb.append("->");
                sb.append(iLJFF);
                CrashlyticsWrapper.log(4, "TeenScreenAdapt", StringBuilderCache.release(sb));
                if (abstractActivityC737460SpZ.e != iLJFF) {
                    abstractActivityC737460SpZ.e = iLJFF;
                    C706850RhI.LIZ.LJFF(iLJFF);
                    abstractActivityC737460SpZ.yc0();
                }
            }
        }
    };

    public abstract void Y3();

    public abstract void Z3();

    public abstract void a4(boolean z);

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        View view = this.d;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.f);
            this.f = null;
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.cre2.ba.adaption.BaseScreenAdaptActivity", "com_ss_android_ugc_aweme_teen_creation_base_adaption_BaseScreenAdaptActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.b) {
            this.b = false;
            int iLJFF = C706770RhA.LJFF(this);
            this.e = iLJFF;
            C706850RhI c706850RhI = C706850RhI.LIZ;
            if (iLJFF != c706850RhI.LJI()) {
                c706850RhI.LJFF(this.e);
            }
            yc0();
            if (this.c) {
                this.d.addOnLayoutChangeListener(this.f);
            } else {
                this.d.removeOnLayoutChangeListener(this.f);
            }
        }
    }

    public final void yc0() {
        Z3();
        switch (C706850RhI.LIZ.LJII()) {
            case 1:
            case 4:
                a4(true);
                Y3();
                break;
            case 2:
            case 5:
                a4(false);
                Y3();
                break;
            case 3:
            case 6:
                a4(true);
                Y3();
                break;
            default:
                a4(false);
                Y3();
                break;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        String str;
        super.onStart();
        if (this.a) {
            this.a = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
            String str2 = Build.DISPLAY;
            if ((str2 != null && str2.contains("Flyme")) || ((str = Build.USER) != null && str.equals("flyme"))) {
                StatusBarUtils.setTranslucent(this);
            } else {
                StatusBarUtils.setTransparentSystemUI(this);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ViewCompat.MEASURED_STATE_MASK);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            C706770RhA.LJIILIIL(this);
            C706850RhI.LIZ.LJIIIIZZ(this);
            this.d = findViewById(R.id.content);
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.c = true;
    }
}
