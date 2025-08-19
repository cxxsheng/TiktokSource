package X;

import android.R;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.DraftPreviewActivity;
import java.util.List;

/* renamed from: X.0RhF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractActivityC706820RhF extends AbsActivityAdaptationActivity {
    public View g;
    public int h;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public ViewOnLayoutChangeListenerC706830RhG i = new View.OnLayoutChangeListener() { // from class: X.0RhG
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            boolean z;
            AbstractActivityC706820RhF abstractActivityC706820RhF = this.a;
            abstractActivityC706820RhF.getClass();
            int i9 = i3 - i;
            int i10 = i7 - i5;
            if (i9 != i10) {
                z = true;
            } else {
                z = false;
            }
            if ((i4 == i8 || !abstractActivityC706820RhF.j4()) && !z) {
                return;
            }
            int iLJFF = C706770RhA.LJFF(abstractActivityC706820RhF);
            if (abstractActivityC706820RhF.h != iLJFF || z) {
                abstractActivityC706820RhF.h = iLJFF;
                AVScreenAdaptPresenter.LIZ.LJFF(iLJFF);
                abstractActivityC706820RhF.yc0();
            }
            if (i9 == i10) {
                return;
            }
            abstractActivityC706820RhF.o4();
        }
    };

    public int getBgColor() {
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public boolean j4() {
        return true;
    }

    public int k4() {
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public abstract void l4(boolean z, boolean z2);

    public abstract void n4();

    public void o4() {
    }

    public abstract void q4(boolean z);

    public void r4(int i, int i2) {
    }

    public boolean t4() {
        return this instanceof DraftPreviewActivity;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        View view = this.g;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.i);
            this.i = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ada1.BaseScreenAdaptActivity", "com_ss_android_ugc_aweme_adaptation_BaseScreenAdaptActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.e) {
            this.e = false;
            int iLJFF = C706770RhA.LJFF(this);
            this.h = iLJFF;
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
                aVScreenAdaptPresenter.LJFF(this.h);
            }
            yc0();
            boolean z = this.f;
            View view = this.g;
            if (view != null) {
                if (z) {
                    view.addOnLayoutChangeListener(this.i);
                } else {
                    view.removeOnLayoutChangeListener(this.i);
                }
            }
        }
    }

    public final void yc0() {
        n4();
        boolean zLIZLLL = C2276541Dwv.LIZLLL(this);
        switch (AVScreenAdaptPresenter.LIZ.LJIIIZ()) {
            case 1:
            case 4:
                q4(true);
                l4(true, zLIZLLL);
                break;
            case 2:
            case 5:
                q4(false);
                l4(true, zLIZLLL);
                break;
            case 3:
            case 6:
                q4(true);
                l4(false, zLIZLLL);
                break;
            default:
                q4(false);
                l4(false, zLIZLLL);
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.d) {
            this.d = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
            if (!t4()) {
                C706790RhC.LJ(this);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), k4());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(getBgColor());
            r4(C706770RhA.LJIILIIL(this), AVScreenAdaptPresenter.LIZ.LJIILJJIL(this));
            this.g = findViewById(R.id.content);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.f = true;
    }
}
