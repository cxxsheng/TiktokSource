package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.layout.SwipeOverlayFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import java.util.List;

/* renamed from: X.0XE4, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XE4 extends AmeSSActivity {
    public int mBackAnimation;
    public TextView mBackBtn;
    public boolean mFinishAnimating;
    public boolean mIsNightMode;
    public View mNightModeOverlay;
    public TextView mRightBtn;
    public ProgressBar mRightProgress;
    public View mRootView;
    public SwipeOverlayFrameLayout mSwipeOverlay;
    public int mThemeMode;
    public View mTitleBar;
    public TextView mTitleView;

    public void com_ss_android_ugc_aweme_base_activity_AmeBaseActivity__onStop$___twin___() {
        super.onStop();
    }

    public int getBackAnimation() {
        return 0;
    }

    public int getDayBackgroundRes() {
        return R.color.__res_0x7f060982;
    }

    public int getLayout() {
        return R.layout.__res_0x7f0d217d;
    }

    public int getNightBackgroundRes() {
        return R.color.__res_0x7f060983;
    }

    public int getThemeMode() {
        return 0;
    }

    public int getTitleBarLayout() {
        return R.layout.__res_0x7f0d2187;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_base_activity_AmeBaseActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_base_activity_AmeBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void setDayNightThemeModeUgly() {
        this.mThemeMode = 0;
    }

    public boolean useSwipe() {
        return true;
    }

    public boolean useSwipeRight() {
        return true;
    }

    public TextView getBackBtn() {
        return this.mBackBtn;
    }

    public TextView getRightBtn() {
        return this.mRightBtn;
    }

    public TextView getTitleView() {
        return this.mTitleView;
    }

    public void onBackBtnClick() {
        onBackPressed();
    }

    public void onCreateHook() {
        supportRequestWindowFeature(10);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        tryRefreshTheme();
    }

    public void hideTitleBar() {
        View view = this.mTitleBar;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void showTitleBar() {
        View view = this.mTitleBar;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void tryRefreshTheme() throws Resources.NotFoundException {
        if (this.mIsNightMode) {
            this.mIsNightMode = false;
            onDayNightThemeChanged();
        }
    }

    public void finishAfterAnimation() {
        if (isFinishing()) {
            return;
        }
        if (this.mRootView != null) {
            if (this.mFinishAnimating) {
                return;
            }
            this.mFinishAnimating = true;
            try {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_out_right);
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0XE5
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        C0XE4 c0xe4 = this.a;
                        c0xe4.mFinishAnimating = false;
                        c0xe4.finish();
                        this.a.overridePendingTransition(0, 0);
                    }
                });
                this.mRootView.startAnimation(animationLoadAnimation);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.act.ame4", "fin1afani", "java/lang/Throwable", ProfileManager.VERSION);
                finish();
                return;
            }
        }
        finish();
    }

    public void init() {
        SwipeOverlayFrameLayout swipeOverlayFrameLayout;
        int themeMode = getThemeMode();
        this.mThemeMode = themeMode;
        if (themeMode != 1 && themeMode != 2) {
            this.mThemeMode = 0;
        }
        this.mRootView = findViewById(R.id.root_view);
        this.mTitleBar = findViewById(R.id.title_bar);
        this.mNightModeOverlay = findViewById(R.id.olh);
        View view = this.mTitleBar;
        if (view != null) {
            this.mBackBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
            this.mRightBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mTitleBar, R.id.r7z);
            this.mTitleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mTitleBar, R.id.title);
            this.mRightProgress = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mTitleBar, R.id.r7k);
        }
        TextView textView = this.mBackBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1472));
        }
        View viewFindViewById = findViewById(R.id.uw0);
        if (viewFindViewById != null && (viewFindViewById instanceof SwipeOverlayFrameLayout)) {
            this.mSwipeOverlay = (SwipeOverlayFrameLayout) viewFindViewById;
        }
        if (useSwipe() && (swipeOverlayFrameLayout = this.mSwipeOverlay) != null) {
            swipeOverlayFrameLayout.setOnSwipeListener(new SwipeOverlayFrameLayout.OnSwipeListener() { // from class: X.0XE6
                @Override // com.bytedance.ies.uikit.layout.SwipeOverlayFrameLayout.OnSwipeListener
                public final boolean onSwipeLeft() {
                    if (this.LIZ.useSwipe() && !this.LIZ.useSwipeRight()) {
                        this.LIZ.onBackPressed();
                        return true;
                    }
                    return false;
                }

                @Override // com.bytedance.ies.uikit.layout.SwipeOverlayFrameLayout.OnSwipeListener
                public final boolean onSwipeRight() {
                    if (this.LIZ.useSwipe() && this.LIZ.useSwipeRight()) {
                        this.LIZ.onBackPressed();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    public void onDayNightThemeChanged() throws Resources.NotFoundException {
        int dayBackgroundRes;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.mThemeMode;
        if (i6 == 1) {
            return;
        }
        if (i6 == 2) {
            View view = this.mNightModeOverlay;
            if (view != null) {
                if (this.mIsNightMode) {
                    view.setVisibility(0);
                    return;
                } else {
                    view.setVisibility(8);
                    return;
                }
            }
            return;
        }
        Resources resources = getResources();
        if (this.mIsNightMode) {
            dayBackgroundRes = getNightBackgroundRes();
            i = R.drawable.__res_0x7f0841f3;
            i2 = R.color.__res_0x7f061b5a;
            i3 = R.drawable.__res_0x7f0841fc;
            i4 = R.drawable.__res_0x7f0841f6;
            i5 = R.color.__res_0x7f0611a3;
        } else {
            dayBackgroundRes = getDayBackgroundRes();
            i = R.drawable.__res_0x7f0841f2;
            i2 = R.color.__res_0x7f061b58;
            i3 = R.drawable.__res_0x7f0841fb;
            i4 = R.drawable.__res_0x7f0841f5;
            i5 = R.color.__res_0x7f0611a2;
        }
        ColorStateList colorStateList = resources.getColorStateList(i5);
        View view2 = this.mRootView;
        if (view2 != null) {
            view2.setBackgroundResource(dayBackgroundRes);
        }
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        }
        View view3 = this.mTitleBar;
        if (view3 != null) {
            view3.setBackgroundResource(i);
        }
        TextView textView2 = this.mBackBtn;
        if (textView2 != null) {
            UIUtils.setViewBackgroundWithPadding(textView2, i3);
            this.mBackBtn.setTextColor(colorStateList);
            this.mBackBtn.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.mBackBtn.setCompoundDrawablesWithIntrinsicBounds(i4, 0, 0, 0);
        }
        TextView textView3 = this.mRightBtn;
        if (textView3 != null) {
            UIUtils.setViewBackgroundWithPadding(textView3, i3);
            this.mRightBtn.setTextColor(colorStateList);
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(C0XE4 c0xe4) {
        c0xe4.com_ss_android_ugc_aweme_base_activity_AmeBaseActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c0xe4.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.act.ame4", "com_ss_android_ugc_aweme_base_activity_AmeBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void com_ss_android_ugc_aweme_base_activity_AmeBaseActivity__onCreate$___twin___(Bundle bundle) {
        this.mBackAnimation = getBackAnimation();
        super.onCreate(bundle);
        onCreateHook();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, getLayout());
        init();
    }

    public static void com_ss_android_ugc_aweme_base_activity_AmeBaseActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(C0XE4 c0xe4, Bundle bundle) {
        String name = c0xe4.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(c0xe4.getSupportFragmentManager());
        }
        c0xe4.com_ss_android_ugc_aweme_base_activity_AmeBaseActivity__onCreate$___twin___(bundle);
    }
}
