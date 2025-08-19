package androidx.appcompat.app;

import X.AbstractC2232801CKl;
import X.C0H7H;
import X.C0HKO;
import X.C0HNJ;
import X.C1CJD;
import X.C1CJF;
import X.C1CJG;
import X.C1CJJ;
import X.C1CJP;
import X.C1CKR;
import X.C1CL1;
import X.C1CL7;
import X.C1CL8;
import X.C1CLD;
import X.C1CLG;
import X.C1CLH;
import X.C1CLL;
import X.C1CLM;
import X.C2220531Bom;
import X.C2232471CJe;
import X.C2232781CKj;
import X.C2232811CKm;
import X.C2233141CLt;
import X.InterfaceC1017720cTv;
import X.InterfaceC2232761CKh;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements C1CJP, LayoutInflater.Factory2 {
    public static boolean sInstalledExceptionHandler;
    public ActionBar mActionBar;
    public C1CLD mActionMenuPresenterCallback;
    public AbstractC2232801CKl mActionMode;
    public PopupWindow mActionModePopup;
    public ActionBarContextView mActionModeView;
    public boolean mActivityHandlesUiMode;
    public boolean mActivityHandlesUiModeChecked;
    public final AppCompatCallback mAppCompatCallback;
    public C2233141CLt mAppCompatViewInflater;
    public C2232781CKj mAppCompatWindowCallback;
    public C0HNJ mAutoBatteryNightModeManager;
    public C0HNJ mAutoTimeNightModeManager;
    public boolean mBaseContextAttached;
    public boolean mClosingActionMenu;
    public final Context mContext;
    public boolean mCreated;
    public C1CL8 mDecorContentParent;
    public boolean mEnableDefaultActionBarUp;
    public ViewPropertyAnimatorCompat mFadeAnim;
    public boolean mFeatureIndeterminateProgress;
    public boolean mFeatureProgress;
    public boolean mHandleNativeActionModes;
    public boolean mHasActionBar;
    public final Object mHost;
    public int mInvalidatePanelMenuFeatures;
    public boolean mInvalidatePanelMenuPosted;
    public final Runnable mInvalidatePanelMenuRunnable;
    public boolean mIsDestroyed;
    public boolean mIsFloating;
    public C1CLG mLayoutIncludeDetector;
    public int mLocalNightMode;
    public boolean mLongPressBackDown;
    public MenuInflater mMenuInflater;
    public boolean mOverlayActionBar;
    public boolean mOverlayActionMode;
    public C1CL7 mPanelMenuPresenterCallback;
    public PanelFeatureState[] mPanels;
    public PanelFeatureState mPreparedPanel;
    public Runnable mShowActionModePopup;
    public boolean mStarted;
    public View mStatusGuard;
    public ViewGroup mSubDecor;
    public boolean mSubDecorInstalled;
    public Rect mTempRect1;
    public Rect mTempRect2;
    public int mThemeResId;
    public CharSequence mTitle;
    public TextView mTitleView;
    public Window mWindow;
    public boolean mWindowNoTitle;
    public static final RenamedSimpleArrayMap<String, Integer> sLocalNightModes = new RenamedSimpleArrayMap<>();
    public static final boolean IS_PRE_LOLLIPOP = false;
    public static final int[] sWindowBackgroundStyleable = {R.attr.windowBackground};
    public static final boolean sCanReturnDifferentContext = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean sCanApplyOverrideConfiguration = true;

    public static void android_view_ViewGroup_fork_by_sceneContext_setId(ViewGroup viewGroup, int i) {
        viewGroup.setId(i);
        SceneContextHookUtil.setViewInvokePoint(viewGroup, "androidx.appcompat.app.AppCompatDelegateImpl.createSubDecor()");
    }

    public static void androidx_appcompat_app_AppCompatDelegateImpl_279154247_android_view_WindowManager_removeView(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public static void androidx_appcompat_app_AppCompatDelegateImpl_330691037_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    public static void androidx_appcompat_widget_ContentFrameLayout_fork_by_sceneContext_setId(ContentFrameLayout contentFrameLayout, int i) {
        contentFrameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(contentFrameLayout, "androidx.appcompat.app.AppCompatDelegateImpl.createSubDecor()");
    }

    private int sanitizeWindowFeatureId(int i) {
        if (i == 8) {
            return 108;
        }
        if (i == 9) {
            return 109;
        }
        return i;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onSubDecorInstalled(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int getLocalNightMode() {
        return this.mLocalNightMode;
    }

    public ViewGroup getSubDecor() {
        return this.mSubDecor;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean isHandleNativeActionModesEnabled() {
        return this.mHandleNativeActionModes;
    }

    public final ActionBar peekSupportActionBar() {
        return this.mActionBar;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean applyDayNight() {
        return applyDayNight(true);
    }

    public void endOnGoingFadeAnimation() {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.mFadeAnim;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.cancel();
        }
    }

    public final C0HNJ getAutoTimeNightModeManager() {
        return getAutoTimeNightModeManager(this.mContext);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final ActionBarDrawerToggle$Delegate getDrawerToggleDelegate() {
        return new ActionBarDrawerToggle$Delegate() { // from class: X.1CLB
            @Override // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
            public final Context getActionBarThemedContext() {
                return this.LIZ.getActionBarThemedContext();
            }

            @Override // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
            public final void setActionBarUpIndicator(Drawable drawable, int i) {
                ActionBar supportActionBar = this.LIZ.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.LJIILIIL(drawable);
                    supportActionBar.LJIIL(i);
                }
            }
        };
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar getSupportActionBar() {
        initWindowDecorActionBar();
        return this.mActionBar;
    }

    public final Window.Callback getWindowCallback() {
        return this.mWindow.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onStart() {
        this.mStarted = true;
        applyDayNight();
    }

    private int calculateNightMode() {
        int i = this.mLocalNightMode;
        if (i == -100) {
            return AppCompatDelegate.getDefaultNightMode();
        }
        return i;
    }

    private void cleanupAutoManagers() {
        C0HNJ c0hnj = this.mAutoTimeNightModeManager;
        if (c0hnj != null) {
            c0hnj.LIZ();
        }
        C0HNJ c0hnj2 = this.mAutoBatteryNightModeManager;
        if (c0hnj2 != null) {
            c0hnj2.LIZ();
        }
    }

    private void throwFeatureRequestIfSubDecorInstalled() {
        if (!this.mSubDecorInstalled) {
        } else {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final Context getActionBarThemedContext() {
        Context contextLJ;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar == null || (contextLJ = supportActionBar.LJ()) == null) {
            return this.mContext;
        }
        return contextLJ;
    }

    public final CharSequence getTitle() {
        Object obj = this.mHost;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.mTitle;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onPostResume() {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.LJIILJJIL(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onStop() {
        this.mStarted = false;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.LJIILJJIL(false);
        }
    }

    private void ensureWindow() {
        if (this.mWindow == null) {
            Object obj = this.mHost;
            if (obj instanceof Activity) {
                attachToWindow(((Activity) obj).getWindow());
            }
        }
        if (this.mWindow != null) {
        } else {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private AppCompatActivity tryUnwrapContext() {
        for (Context baseContext = this.mContext; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater getMenuInflater() {
        Context contextLJ;
        if (this.mMenuInflater == null) {
            initWindowDecorActionBar();
            ActionBar actionBar = this.mActionBar;
            if (actionBar != null) {
                contextLJ = actionBar.LJ();
            } else {
                contextLJ = this.mContext;
            }
            this.mMenuInflater = new C2232471CJe(contextLJ);
        }
        return this.mMenuInflater;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void installViewFactory() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        if (layoutInflaterFrom.getFactory() == null) {
            LayoutInflaterCompat.setFactory2(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void invalidateOptionsMenu() {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null && supportActionBar.LJFF()) {
            return;
        }
        invalidatePanelMenu(0);
    }

    public boolean onBackPressed() {
        AbstractC2232801CKl abstractC2232801CKl = this.mActionMode;
        if (abstractC2232801CKl != null) {
            abstractC2232801CKl.LIZ();
            return true;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null && supportActionBar.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final boolean shouldAnimateActionModeView() {
        ViewGroup viewGroup;
        if (this.mSubDecorInstalled && (viewGroup = this.mSubDecor) != null && ViewCompat.isLaidOut(viewGroup)) {
            return true;
        }
        return false;
    }

    private void initWindowDecorActionBar() {
        ensureSubDecor();
        if (this.mHasActionBar && this.mActionBar == null) {
            Object obj = this.mHost;
            if (obj instanceof Activity) {
                this.mActionBar = new C2232811CKm((Activity) this.mHost, this.mOverlayActionBar);
            } else if (obj instanceof Dialog) {
                this.mActionBar = new C2232811CKm((Dialog) this.mHost);
            }
            ActionBar actionBar = this.mActionBar;
            if (actionBar != null) {
                actionBar.LJIIJJI(this.mEnableDefaultActionBarUp);
            }
        }
    }

    public void dismissPopups() {
        C1CJJ c1cjj;
        C1CL8 c1cl8 = this.mDecorContentParent;
        if (c1cl8 != null) {
            c1cl8.LJII();
        }
        if (this.mActionModePopup != null) {
            TimonTransmit.android_view_View_removeCallbacks(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow), this.mShowActionModePopup);
            if (this.mActionModePopup.isShowing()) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.mActionModePopup);
                } catch (IllegalArgumentException unused) {
                }
            }
            this.mActionModePopup = null;
        }
        endOnGoingFadeAnimation();
        PanelFeatureState panelState = getPanelState(0, false);
        if (panelState != null && (c1cjj = panelState.LJII) != null) {
            c1cjj.close();
        }
    }

    private void ensureSubDecor() {
        if (!this.mSubDecorInstalled) {
            this.mSubDecor = createSubDecor();
            CharSequence title = getTitle();
            if (!TextUtils.isEmpty(title)) {
                C1CL8 c1cl8 = this.mDecorContentParent;
                if (c1cl8 != null) {
                    c1cl8.setWindowTitle(title);
                } else if (peekSupportActionBar() != null) {
                    peekSupportActionBar().LJIILL(title);
                } else {
                    TextView textView = this.mTitleView;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
            applyFixedSizeWindow();
            onSubDecorInstalled(this.mSubDecor);
            this.mSubDecorInstalled = true;
            PanelFeatureState panelState = getPanelState(0, false);
            if (!this.mIsDestroyed) {
                if (panelState == null || panelState.LJII == null) {
                    invalidatePanelMenu(108);
                }
            }
        }
    }

    private boolean isActivityManifestHandlingUiMode() throws PackageManager.NameNotFoundException {
        int i;
        boolean z;
        if (!this.mActivityHandlesUiModeChecked && (this.mHost instanceof Activity)) {
            PackageManager packageManager = this.mContext.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    i = 269221888;
                } else if (i2 >= 24) {
                    i = 786432;
                } else {
                    i = 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.mContext, this.mHost.getClass()), i);
                if (activityInfo != null && (activityInfo.configChanges & 512) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.mActivityHandlesUiMode = z;
            } catch (PackageManager.NameNotFoundException unused) {
                this.mActivityHandlesUiMode = false;
            }
        }
        this.mActivityHandlesUiModeChecked = true;
        return this.mActivityHandlesUiMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroy() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mHost
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AppCompatDelegate.removeActivityDelegate(r3)
        L9:
            boolean r0 = r3.mInvalidatePanelMenuPosted
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.mWindow
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            java.lang.Runnable r0 = r3.mInvalidatePanelMenuRunnable
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L18:
            r0 = 0
            r3.mStarted = r0
            r0 = 1
            r3.mIsDestroyed = r0
            int r1 = r3.mLocalNightMode
            r0 = -100
            if (r1 == r0) goto L52
            java.lang.Object r1 = r3.mHost
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L52
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r0 = r1.isChangingConfigurations()
            if (r0 == 0) goto L52
            androidx.collection.RenamedSimpleArrayMap<java.lang.String, java.lang.Integer> r2 = androidx.appcompat.app.AppCompatDelegateImpl.sLocalNightModes
            java.lang.Object r0 = r3.mHost
            java.lang.Class r0 = r0.getClass()
            java.lang.String r1 = r0.getName()
            int r0 = r3.mLocalNightMode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
        L47:
            androidx.appcompat.app.ActionBar r0 = r3.mActionBar
            if (r0 == 0) goto L4e
            r0.LJII()
        L4e:
            r3.cleanupAutoManagers()
            return
        L52:
            androidx.collection.RenamedSimpleArrayMap<java.lang.String, java.lang.Integer> r1 = androidx.appcompat.app.AppCompatDelegateImpl.sLocalNightModes
            java.lang.Object r0 = r3.mHost
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            r1.remove(r0)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.onDestroy():void");
    }

    private void applyFixedSizeWindow() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mSubDecor, R.id.content);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow);
        contentFrameLayout.g.set(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getPaddingLeft(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getPaddingTop(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getPaddingBottom());
        if (ViewCompat.isLaidOut(contentFrameLayout)) {
            contentFrameLayout.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.windowIsFloating, R.attr.windowAnimationStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040000, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040010, com.ss.android.ugc.aweme.R.attr.__res_0x7f040011, com.ss.android.ugc.aweme.R.attr.__res_0x7f040012, com.ss.android.ugc.aweme.R.attr.__res_0x7f040013, com.ss.android.ugc.aweme.R.attr.__res_0x7f040014, com.ss.android.ugc.aweme.R.attr.__res_0x7f040015, com.ss.android.ugc.aweme.R.attr.__res_0x7f040016, com.ss.android.ugc.aweme.R.attr.__res_0x7f040017, com.ss.android.ugc.aweme.R.attr.__res_0x7f040018, com.ss.android.ugc.aweme.R.attr.__res_0x7f040019, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040042, com.ss.android.ugc.aweme.R.attr.__res_0x7f040077, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400eb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ec, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ee, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ef, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fd, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040100, com.ss.android.ugc.aweme.R.attr.__res_0x7f040101, com.ss.android.ugc.aweme.R.attr.__res_0x7f040108, com.ss.android.ugc.aweme.R.attr.__res_0x7f040112, com.ss.android.ugc.aweme.R.attr.__res_0x7f040113, com.ss.android.ugc.aweme.R.attr.__res_0x7f040114, com.ss.android.ugc.aweme.R.attr.__res_0x7f040115, com.ss.android.ugc.aweme.R.attr.__res_0x7f04014a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402aa, com.ss.android.ugc.aweme.R.attr.colorControlActivated, com.ss.android.ugc.aweme.R.attr.colorControlHighlight, com.ss.android.ugc.aweme.R.attr.colorControlNormal, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402f5, com.ss.android.ugc.aweme.R.attr.colorAccent, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402ff, com.ss.android.ugc.aweme.R.attr.colorPrimary, com.ss.android.ugc.aweme.R.attr.colorPrimaryDark, com.ss.android.ugc.aweme.R.attr.__res_0x7f040332, com.ss.android.ugc.aweme.R.attr.__res_0x7f04033a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403ce, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403cf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040441, com.ss.android.ugc.aweme.R.attr.__res_0x7f040466, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f040502, com.ss.android.ugc.aweme.R.attr.__res_0x7f04050c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040527, com.ss.android.ugc.aweme.R.attr.dropdownListPreferredItemHeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040660, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040870, com.ss.android.ugc.aweme.R.attr.__res_0x7f040873, com.ss.android.ugc.aweme.R.attr.__res_0x7f040874, com.ss.android.ugc.aweme.R.attr.__res_0x7f040875, com.ss.android.ugc.aweme.R.attr.__res_0x7f040876, com.ss.android.ugc.aweme.R.attr.__res_0x7f040877, com.ss.android.ugc.aweme.R.attr.__res_0x7f040878, com.ss.android.ugc.aweme.R.attr.__res_0x7f040988, com.ss.android.ugc.aweme.R.attr.__res_0x7f040989, com.ss.android.ugc.aweme.R.attr.__res_0x7f04098a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a04, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a06, com.ss.android.ugc.aweme.R.attr.selectableItemBackground, com.ss.android.ugc.aweme.R.attr.selectableItemBackgroundBorderless, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a8c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa6, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa7, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040be8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040bfc, com.ss.android.ugc.aweme.R.attr.spinnerDropDownItemStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c7f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d2e, com.ss.android.ugc.aweme.R.attr.windowActionBar, com.ss.android.ugc.aweme.R.attr.windowNoTitle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d90, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d92, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d93, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d99, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e00, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e05, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e06, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ef5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f36, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f37, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f38, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f39, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3e});
        typedArrayObtainStyledAttributes.getValue(125, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(126, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(123)) {
            typedArrayObtainStyledAttributes.getValue(123, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(124)) {
            typedArrayObtainStyledAttributes.getValue(124, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(BuildConfig.VERSION_CODE)) {
            typedArrayObtainStyledAttributes.getValue(BuildConfig.VERSION_CODE, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(122)) {
            typedArrayObtainStyledAttributes.getValue(122, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private ViewGroup createSubDecor() throws NoSuchMethodException, SecurityException {
        ViewGroup viewGroup;
        Context contextThemeWrapper;
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.windowIsFloating, R.attr.windowAnimationStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040000, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040010, com.ss.android.ugc.aweme.R.attr.__res_0x7f040011, com.ss.android.ugc.aweme.R.attr.__res_0x7f040012, com.ss.android.ugc.aweme.R.attr.__res_0x7f040013, com.ss.android.ugc.aweme.R.attr.__res_0x7f040014, com.ss.android.ugc.aweme.R.attr.__res_0x7f040015, com.ss.android.ugc.aweme.R.attr.__res_0x7f040016, com.ss.android.ugc.aweme.R.attr.__res_0x7f040017, com.ss.android.ugc.aweme.R.attr.__res_0x7f040018, com.ss.android.ugc.aweme.R.attr.__res_0x7f040019, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040042, com.ss.android.ugc.aweme.R.attr.__res_0x7f040077, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400eb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ec, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ee, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ef, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fd, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040100, com.ss.android.ugc.aweme.R.attr.__res_0x7f040101, com.ss.android.ugc.aweme.R.attr.__res_0x7f040108, com.ss.android.ugc.aweme.R.attr.__res_0x7f040112, com.ss.android.ugc.aweme.R.attr.__res_0x7f040113, com.ss.android.ugc.aweme.R.attr.__res_0x7f040114, com.ss.android.ugc.aweme.R.attr.__res_0x7f040115, com.ss.android.ugc.aweme.R.attr.__res_0x7f04014a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402aa, com.ss.android.ugc.aweme.R.attr.colorControlActivated, com.ss.android.ugc.aweme.R.attr.colorControlHighlight, com.ss.android.ugc.aweme.R.attr.colorControlNormal, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402f5, com.ss.android.ugc.aweme.R.attr.colorAccent, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402ff, com.ss.android.ugc.aweme.R.attr.colorPrimary, com.ss.android.ugc.aweme.R.attr.colorPrimaryDark, com.ss.android.ugc.aweme.R.attr.__res_0x7f040332, com.ss.android.ugc.aweme.R.attr.__res_0x7f04033a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403ce, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403cf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040441, com.ss.android.ugc.aweme.R.attr.__res_0x7f040466, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f040502, com.ss.android.ugc.aweme.R.attr.__res_0x7f04050c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040527, com.ss.android.ugc.aweme.R.attr.dropdownListPreferredItemHeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040660, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040870, com.ss.android.ugc.aweme.R.attr.__res_0x7f040873, com.ss.android.ugc.aweme.R.attr.__res_0x7f040874, com.ss.android.ugc.aweme.R.attr.__res_0x7f040875, com.ss.android.ugc.aweme.R.attr.__res_0x7f040876, com.ss.android.ugc.aweme.R.attr.__res_0x7f040877, com.ss.android.ugc.aweme.R.attr.__res_0x7f040878, com.ss.android.ugc.aweme.R.attr.__res_0x7f040988, com.ss.android.ugc.aweme.R.attr.__res_0x7f040989, com.ss.android.ugc.aweme.R.attr.__res_0x7f04098a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a04, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a06, com.ss.android.ugc.aweme.R.attr.selectableItemBackground, com.ss.android.ugc.aweme.R.attr.selectableItemBackgroundBorderless, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a8c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa6, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa7, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040be8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040bfc, com.ss.android.ugc.aweme.R.attr.spinnerDropDownItemStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c7f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d2e, com.ss.android.ugc.aweme.R.attr.windowActionBar, com.ss.android.ugc.aweme.R.attr.windowNoTitle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d90, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d92, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d93, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d99, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e00, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e05, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e06, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ef5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f36, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f37, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f38, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f39, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3e});
        if (typedArrayObtainStyledAttributes.hasValue(106)) {
            if (typedArrayObtainStyledAttributes.getBoolean(107, false)) {
                requestWindowFeature(1);
            } else if (typedArrayObtainStyledAttributes.getBoolean(106, false)) {
                requestWindowFeature(108);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
                requestWindowFeature(109);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(120, false)) {
                requestWindowFeature(10);
            }
            this.mIsFloating = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            ensureWindow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
            if (!this.mWindowNoTitle) {
                if (this.mIsFloating) {
                    viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00ad, (ViewGroup) null);
                    this.mOverlayActionBar = false;
                    this.mHasActionBar = false;
                } else if (this.mHasActionBar) {
                    TypedValue typedValue = new TypedValue();
                    this.mContext.getTheme().resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ee, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        contextThemeWrapper = new ContextThemeWrapper(this.mContext, typedValue.resourceId);
                    } else {
                        contextThemeWrapper = this.mContext;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(contextThemeWrapper).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00b8, (ViewGroup) null);
                    C1CL8 c1cl8 = (C1CL8) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.fs0);
                    this.mDecorContentParent = c1cl8;
                    c1cl8.setWindowCallback(getWindowCallback());
                    if (this.mOverlayActionBar) {
                        this.mDecorContentParent.LJIIIIZZ(109);
                    }
                    if (this.mFeatureProgress) {
                        this.mDecorContentParent.LJIIIIZZ(2);
                    }
                    if (this.mFeatureIndeterminateProgress) {
                        this.mDecorContentParent.LJIIIIZZ(5);
                    }
                } else {
                    viewGroup = null;
                }
            } else {
                viewGroup = this.mOverlayActionMode ? (ViewGroup) layoutInflaterFrom.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00b7, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00b6, (ViewGroup) null);
            }
            if (viewGroup != null) {
                ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: X.1CLA
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                        int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
                        int iUpdateStatusGuard = this.a.updateStatusGuard(windowInsetsCompat, null);
                        if (systemWindowInsetTop != iUpdateStatusGuard) {
                            windowInsetsCompat = windowInsetsCompat.replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), iUpdateStatusGuard, windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                        }
                        return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
                    }
                });
                if (this.mDecorContentParent == null) {
                    this.mTitleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.title);
                }
                Method method = ViewUtils.LIZ;
                try {
                    Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                    if (!method2.isAccessible()) {
                        method2.setAccessible(true);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, viewGroup, new Object[0]);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, R.id.content);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup2, 0);
                        contentFrameLayout.addView(childAt);
                    }
                    android_view_ViewGroup_fork_by_sceneContext_setId(viewGroup2, -1);
                    androidx_appcompat_widget_ContentFrameLayout_fork_by_sceneContext_setId(contentFrameLayout, R.id.content);
                    if (viewGroup2 instanceof FrameLayout) {
                        viewGroup2.setForeground(null);
                    }
                }
                this.mWindow.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new InterfaceC1017720cTv() { // from class: X.1CLK
                    @Override // X.InterfaceC1017720cTv
                    public final void k0() {
                    }

                    @Override // X.InterfaceC1017720cTv
                    public final void onDetachedFromWindow() {
                        this.a.dismissPopups();
                    }
                });
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.mHasActionBar + ", windowActionBarOverlay: " + this.mOverlayActionBar + ", android:windowIsFloating: " + this.mIsFloating + ", windowActionModeOverlay: " + this.mOverlayActionMode + ", windowNoTitle: " + this.mWindowNoTitle + " }");
        }
        typedArrayObtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onPostCreate(Bundle bundle) {
        ensureSubDecor();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setHandleNativeActionModesEnabled(boolean z) {
        this.mHandleNativeActionModes = z;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setTheme(int i) {
        this.mThemeResId = i;
    }

    public static final class PanelFeatureState {
        public final int LIZ;
        public int LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public C2220531Bom LJ;
        public View LJFF;
        public View LJI;
        public C1CJJ LJII;
        public C1CJF LJIIIIZZ;
        public ContextThemeWrapper LJIIIZ;
        public boolean LJIIJ;
        public boolean LJIIJJI;
        public boolean LJIIL;
        public boolean LJIILIIL;
        public boolean LJIILJJIL;
        public Bundle LJIILL;

        public PanelFeatureState(int i) {
            this.LIZ = i;
        }

        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1CLE
                @Override // android.os.Parcelable.Creator
                public final Object[] newArray(int i) {
                    return new AppCompatDelegateImpl.PanelFeatureState.SavedState[i];
                }

                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(Parcel parcel) {
                    return AppCompatDelegateImpl.PanelFeatureState.SavedState.LIZ(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public final AppCompatDelegateImpl.PanelFeatureState.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return AppCompatDelegateImpl.PanelFeatureState.SavedState.LIZ(parcel, classLoader);
                }
            };
            public int a;
            public boolean b;
            public Bundle c;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public static SavedState LIZ(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.a = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                savedState.b = z;
                if (z) {
                    savedState.c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b ? 1 : 0);
                if (this.b) {
                    parcel.writeBundle(this.c);
                }
            }
        }
    }

    @Override // X.C1CJP
    public void onMenuModeChange(C1CJJ c1cjj) {
        reopenMenu(true);
    }

    private C0HNJ getAutoBatteryNightModeManager(final Context context) {
        if (this.mAutoBatteryNightModeManager == null) {
            this.mAutoBatteryNightModeManager = new C0HNJ(context) { // from class: X.0Hru
                public final PowerManager LIZJ;

                @Override // X.C0HNJ
                public final void LIZLLL() {
                    this.LIZLLL.applyDayNight();
                }

                @Override // X.C0HNJ
                public final IntentFilter LIZIZ() {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                    return intentFilter;
                }

                @Override // X.C0HNJ
                public final int LIZJ() {
                    if (this.LIZJ.isPowerSaveMode()) {
                        return 2;
                    }
                    return 1;
                }

                {
                    super(this.LIZLLL);
                    this.LIZJ = (PowerManager) context.getApplicationContext().getSystemService("power");
                }
            };
        }
        return this.mAutoBatteryNightModeManager;
    }

    public void closePanel(int i) {
        closePanel(getPanelState(i, true), true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public <T extends View> T findViewById(int i) {
        ensureSubDecor();
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.mWindow, i);
    }

    public void onMenuOpened(int i) {
        ActionBar supportActionBar;
        if (i == 108 && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.LIZJ(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setLocalNightMode(int i) {
        if (this.mLocalNightMode != i) {
            this.mLocalNightMode = i;
            if (this.mBaseContextAttached) {
                applyDayNight();
            }
        }
    }

    private void invalidatePanelMenu(int i) {
        this.mInvalidatePanelMenuFeatures = (1 << i) | this.mInvalidatePanelMenuFeatures;
        if (!this.mInvalidatePanelMenuPosted) {
            ViewCompat.postOnAnimation(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow), this.mInvalidatePanelMenuRunnable);
            this.mInvalidatePanelMenuPosted = true;
        }
    }

    private void updateStatusGuardColor(View view) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if ((ViewCompat.getWindowSystemUiVisibility(view) & 8192) != 0) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, com.ss.android.ugc.aweme.R.color.__res_0x7f0602b3);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, com.ss.android.ugc.aweme.R.color.__res_0x7f0602b2);
        }
        view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    public void checkCloseActionMenu(C1CJJ c1cjj) {
        if (this.mClosingActionMenu) {
            return;
        }
        this.mClosingActionMenu = true;
        this.mDecorContentParent.LJII();
        Window.Callback windowCallback = getWindowCallback();
        if (windowCallback != null && !this.mIsDestroyed) {
            windowCallback.onPanelClosed(108, c1cjj);
        }
        this.mClosingActionMenu = false;
    }

    public PanelFeatureState findMenuPanel(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.mPanels;
        if (panelFeatureStateArr != null) {
            for (PanelFeatureState panelFeatureState : panelFeatureStateArr) {
                if (panelFeatureState != null && panelFeatureState.LJII == menu) {
                    return panelFeatureState;
                }
            }
            return null;
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onConfigurationChanged(Configuration configuration) throws PackageManager.NameNotFoundException {
        ActionBar supportActionBar;
        if (this.mHasActionBar && this.mSubDecorInstalled && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.LJI();
        }
        AppCompatDrawableManager.get().onConfigurationChanged(this.mContext);
        applyDayNight(false);
    }

    public void onPanelClosed(int i) {
        if (i == 108) {
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.LIZJ(false);
                return;
            }
            return;
        }
        if (i != 0) {
            return;
        }
        PanelFeatureState panelState = getPanelState(i, true);
        if (!panelState.LJIIL) {
            return;
        }
        closePanel(panelState, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        C1CL8 c1cl8 = this.mDecorContentParent;
        if (c1cl8 != null) {
            c1cl8.setWindowTitle(charSequence);
            return;
        }
        if (peekSupportActionBar() != null) {
            peekSupportActionBar().LJIILL(charSequence);
            return;
        }
        TextView textView = this.mTitleView;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    private boolean applyDayNight(boolean z) throws PackageManager.NameNotFoundException {
        if (this.mIsDestroyed) {
            return false;
        }
        int iCalculateNightMode = calculateNightMode();
        boolean zUpdateForNightMode = updateForNightMode(mapNightMode(this.mContext, iCalculateNightMode), z);
        if (iCalculateNightMode == 0) {
            getAutoTimeNightModeManager(this.mContext).LJ();
        } else {
            C0HNJ c0hnj = this.mAutoTimeNightModeManager;
            if (c0hnj != null) {
                c0hnj.LIZ();
            }
            if (iCalculateNightMode == 3) {
                getAutoBatteryNightModeManager(this.mContext).LJ();
                return zUpdateForNightMode;
            }
        }
        C0HNJ c0hnj2 = this.mAutoBatteryNightModeManager;
        if (c0hnj2 != null) {
            c0hnj2.LIZ();
        }
        return zUpdateForNightMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CKj, android.view.Window$Callback] */
    private void attachToWindow(Window window) {
        if (this.mWindow == null) {
            final Window.Callback callback = window.getCallback();
            if (!(callback instanceof C2232781CKj)) {
                ?? r0 = new WindowCallbackWrapper(callback) { // from class: X.1CKj
                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final void onContentChanged() {
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                        return null;
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                        if (!this.a.dispatchKeyEvent(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                        if (!super.dispatchKeyShortcutEvent(keyEvent) && !this.a.onKeyShortcut(keyEvent.getKeyCode(), keyEvent)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final boolean onCreatePanelMenu(int i, Menu menu) {
                        if (i == 0 && !(menu instanceof C1CJJ)) {
                            return false;
                        }
                        return super.onCreatePanelMenu(i, menu);
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final boolean onMenuOpened(int i, Menu menu) {
                        super.onMenuOpened(i, menu);
                        this.a.onMenuOpened(i);
                        return true;
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final void onPanelClosed(int i, Menu menu) {
                        super.onPanelClosed(i, menu);
                        this.a.onPanelClosed(i);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0, types: [X.1CKh, X.1CKi] */
                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                        if (this.a.isHandleNativeActionModesEnabled() && i == 0) {
                            ?? r1 = new InterfaceC2232761CKh(this.a.mContext, callback2) { // from class: X.1CKi
                                public final ActionMode.Callback LIZ;
                                public final Context LIZIZ;
                                public final ArrayList<C2232791CKk> LIZJ = new ArrayList<>();
                                public final RenamedSimpleArrayMap<Menu, Menu> LIZLLL = new RenamedSimpleArrayMap<>();

                                @Override // X.InterfaceC2232761CKh
                                public final void LIZIZ(AbstractC2232801CKl abstractC2232801CKl) {
                                    this.LIZ.onDestroyActionMode(LJ(abstractC2232801CKl));
                                }

                                public final C2232791CKk LJ(AbstractC2232801CKl abstractC2232801CKl) {
                                    int size = this.LIZJ.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        C2232791CKk c2232791CKk = this.LIZJ.get(i2);
                                        if (c2232791CKk != null && c2232791CKk.LIZIZ == abstractC2232801CKl) {
                                            return c2232791CKk;
                                        }
                                    }
                                    C2232791CKk c2232791CKk2 = new C2232791CKk(this.LIZIZ, abstractC2232801CKl);
                                    this.LIZJ.add(c2232791CKk2);
                                    return c2232791CKk2;
                                }

                                {
                                    this.LIZIZ = context;
                                    this.LIZ = callback2;
                                }

                                @Override // X.InterfaceC2232761CKh
                                public final boolean LIZ(AbstractC2232801CKl abstractC2232801CKl, MenuItem menuItem) {
                                    return this.LIZ.onActionItemClicked(LJ(abstractC2232801CKl), new C1CJX(this.LIZIZ, (C1CJY) menuItem));
                                }

                                @Override // X.InterfaceC2232761CKh
                                public final boolean LIZJ(AbstractC2232801CKl abstractC2232801CKl, C1CJJ c1cjj) {
                                    ActionMode.Callback callback3 = this.LIZ;
                                    C2232791CKk c2232791CKkLJ = LJ(abstractC2232801CKl);
                                    Menu c1cjz = this.LIZLLL.get(c1cjj);
                                    if (c1cjz == null) {
                                        c1cjz = new C1CJZ(this.LIZIZ, c1cjj);
                                        this.LIZLLL.put(c1cjj, c1cjz);
                                    }
                                    return callback3.onPrepareActionMode(c2232791CKkLJ, c1cjz);
                                }

                                @Override // X.InterfaceC2232761CKh
                                public final boolean LIZLLL(AbstractC2232801CKl abstractC2232801CKl, C1CJJ c1cjj) {
                                    ActionMode.Callback callback3 = this.LIZ;
                                    C2232791CKk c2232791CKkLJ = LJ(abstractC2232801CKl);
                                    Menu c1cjz = this.LIZLLL.get(c1cjj);
                                    if (c1cjz == null) {
                                        c1cjz = new C1CJZ(this.LIZIZ, c1cjj);
                                        this.LIZLLL.put(c1cjj, c1cjz);
                                    }
                                    return callback3.onCreateActionMode(c2232791CKkLJ, c1cjz);
                                }
                            };
                            AbstractC2232801CKl abstractC2232801CKlStartSupportActionMode = this.a.startSupportActionMode(r1);
                            if (abstractC2232801CKlStartSupportActionMode != null) {
                                return r1.LJ(abstractC2232801CKlStartSupportActionMode);
                            }
                            return null;
                        }
                        return super.onWindowStartingActionMode(callback2, i);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean onPreparePanel(int r4, android.view.View r5, android.view.Menu r6) {
                        /*
                            r3 = this;
                            boolean r0 = r6 instanceof X.C1CJJ
                            if (r0 == 0) goto Ld
                            r2 = r6
                            X.1CJJ r2 = (X.C1CJJ) r2
                        L7:
                            r1 = 0
                            if (r4 != 0) goto Lf
                            if (r2 != 0) goto L11
                            return r1
                        Ld:
                            r2 = 0
                            goto L7
                        Lf:
                            if (r2 == 0) goto L15
                        L11:
                            r0 = 1
                            r2.setOverrideVisibleItems(r0)
                        L15:
                            boolean r0 = super.onPreparePanel(r4, r5, r6)
                            if (r2 == 0) goto L1e
                            r2.setOverrideVisibleItems(r1)
                        L1e:
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2232781CKj.onPreparePanel(int, android.view.View, android.view.Menu):boolean");
                    }

                    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                    public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
                        C1CJJ c1cjj;
                        AppCompatDelegateImpl.PanelFeatureState panelState = this.a.getPanelState(0, true);
                        if (panelState != null && (c1cjj = panelState.LJII) != null) {
                            super.onProvideKeyboardShortcuts(list, c1cjj, i);
                        } else {
                            super.onProvideKeyboardShortcuts(list, menu, i);
                        }
                    }
                };
                this.mAppCompatWindowCallback = r0;
                window.setCallback(r0);
                TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.mContext, (AttributeSet) null, sWindowBackgroundStyleable);
                Drawable drawableLIZIZ = tintTypedArrayObtainStyledAttributes.LIZIZ(0);
                if (drawableLIZIZ != null) {
                    window.setBackgroundDrawable(drawableLIZIZ);
                }
                tintTypedArrayObtainStyledAttributes.recycle();
                this.mWindow = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private C0HNJ getAutoTimeNightModeManager(Context context) {
        if (this.mAutoTimeNightModeManager == null) {
            if (C1CLH.LIZLLL == null) {
                Context applicationContext = context.getApplicationContext();
                C1CLH.LIZLLL = new C1CLH(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            final C1CLH c1clh = C1CLH.LIZLLL;
            this.mAutoTimeNightModeManager = new C0HNJ(c1clh) { // from class: X.1CL2
                public final C1CLH LIZJ;

                @Override // X.C0HNJ
                public final void LIZLLL() {
                    this.LIZLLL.applyDayNight();
                }

                @Override // X.C0HNJ
                public final IntentFilter LIZIZ() {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.TIME_SET");
                    intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                    intentFilter.addAction("android.intent.action.TIME_TICK");
                    return intentFilter;
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x00e4  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
                @Override // X.C0HNJ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int LIZJ() {
                    /*
                        Method dump skipped, instructions count: 236
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1CL2.LIZJ():int");
                }

                {
                    super(this.LIZLLL);
                    this.LIZJ = c1clh;
                }
            };
        }
        return this.mAutoTimeNightModeManager;
    }

    private boolean shouldInheritContext(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow);
        while (viewParent != viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView && (viewParent instanceof View) && !ViewCompat.isAttachedToWindow((View) viewParent)) {
            viewParent = viewParent.getParent();
            if (viewParent == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0025 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasWindowFeature(int r4) {
        /*
            r3 = this;
            int r2 = r3.sanitizeWindowFeatureId(r4)
            r1 = 1
            if (r2 == r1) goto L33
            r0 = 2
            if (r2 == r0) goto L30
            r0 = 5
            if (r2 == r0) goto L2d
            r0 = 10
            if (r2 == r0) goto L2a
            r0 = 108(0x6c, float:1.51E-43)
            if (r2 == r0) goto L27
            r0 = 109(0x6d, float:1.53E-43)
            if (r2 != r0) goto L1d
            boolean r0 = r3.mOverlayActionBar
        L1b:
            if (r0 != 0) goto L26
        L1d:
            android.view.Window r0 = r3.mWindow
            boolean r0 = r0.hasFeature(r4)
            if (r0 != 0) goto L26
            r1 = 0
        L26:
            return r1
        L27:
            boolean r0 = r3.mHasActionBar
            goto L1b
        L2a:
            boolean r0 = r3.mOverlayActionMode
            goto L1b
        L2d:
            boolean r0 = r3.mFeatureIndeterminateProgress
            goto L1b
        L30:
            boolean r0 = r3.mFeatureProgress
            goto L1b
        L33:
            boolean r0 = r3.mWindowNoTitle
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.hasWindowFeature(int):boolean");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        this.mBaseContextAttached = true;
        applyDayNight(false);
        ensureWindow();
        Object obj = this.mHost;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    if (C0H7H.LIZJ(activity.getComponentName(), activity) != null) {
                        ActionBar actionBarPeekSupportActionBar = peekSupportActionBar();
                        if (actionBarPeekSupportActionBar == null) {
                            this.mEnableDefaultActionBarUp = true;
                        } else {
                            actionBarPeekSupportActionBar.LJIIJJI(true);
                        }
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
            }
            AppCompatDelegate.addActiveDelegate(this);
        }
        this.mCreated = true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(int i) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mSubDecor, R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        LayoutInflater.from(this.mContext).inflate(i, viewGroup);
        getWrapped().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public AbstractC2232801CKl startSupportActionMode(InterfaceC2232761CKh interfaceC2232761CKh) {
        AppCompatCallback appCompatCallback;
        if (interfaceC2232761CKh != null) {
            AbstractC2232801CKl abstractC2232801CKl = this.mActionMode;
            if (abstractC2232801CKl != null) {
                abstractC2232801CKl.LIZ();
            }
            C1CL1 c1cl1 = new C1CL1(this, interfaceC2232761CKh);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                AbstractC2232801CKl abstractC2232801CKlLJIILLIIL = supportActionBar.LJIILLIIL(c1cl1);
                this.mActionMode = abstractC2232801CKlLJIILLIIL;
                if (abstractC2232801CKlLJIILLIIL != null && (appCompatCallback = this.mAppCompatCallback) != null) {
                    appCompatCallback.onSupportActionModeStarted(abstractC2232801CKlLJIILLIIL);
                }
            }
            if (this.mActionMode == null) {
                this.mActionMode = startSupportActionModeFromWindow(c1cl1);
            }
            return this.mActionMode;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.1CL7] */
    private boolean initializePanelContent(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.LJI;
        if (view != null) {
            panelFeatureState.LJFF = view;
            return true;
        }
        if (panelFeatureState.LJII == null) {
            return false;
        }
        if (this.mPanelMenuPresenterCallback == null) {
            this.mPanelMenuPresenterCallback = new C1CJG() { // from class: X.1CL7
                @Override // X.C1CJG
                public final boolean LIZ(C1CJJ c1cjj) {
                    Window.Callback windowCallback;
                    if (c1cjj == c1cjj.getRootMenu()) {
                        AppCompatDelegateImpl appCompatDelegateImpl = this.a;
                        if (appCompatDelegateImpl.mHasActionBar && (windowCallback = appCompatDelegateImpl.getWindowCallback()) != null && !this.a.mIsDestroyed) {
                            windowCallback.onMenuOpened(108, c1cjj);
                            return true;
                        }
                        return true;
                    }
                    return true;
                }

                @Override // X.C1CJG
                public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
                    boolean z2;
                    C1CJJ rootMenu = c1cjj.getRootMenu();
                    if (rootMenu != c1cjj) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    AppCompatDelegateImpl appCompatDelegateImpl = this.a;
                    if (z2) {
                        c1cjj = rootMenu;
                    }
                    AppCompatDelegateImpl.PanelFeatureState panelFeatureStateFindMenuPanel = appCompatDelegateImpl.findMenuPanel(c1cjj);
                    if (panelFeatureStateFindMenuPanel != null) {
                        if (z2) {
                            this.a.callOnPanelClosed(panelFeatureStateFindMenuPanel.LIZ, panelFeatureStateFindMenuPanel, rootMenu);
                            this.a.closePanel(panelFeatureStateFindMenuPanel, true);
                        } else {
                            this.a.closePanel(panelFeatureStateFindMenuPanel, z);
                        }
                    }
                }
            };
        }
        C1CL7 c1cl7 = this.mPanelMenuPresenterCallback;
        if (panelFeatureState.LJIIIIZZ == null) {
            C1CJF c1cjf = new C1CJF(panelFeatureState.LJIIIZ);
            panelFeatureState.LJIIIIZZ = c1cjf;
            c1cjf.e = c1cl7;
            panelFeatureState.LJII.addMenuPresenter(panelFeatureState.LJIIIIZZ);
        }
        C1CJF c1cjf2 = panelFeatureState.LJIIIIZZ;
        C2220531Bom c2220531Bom = panelFeatureState.LJ;
        if (c1cjf2.d == null) {
            c1cjf2.d = (ExpandedMenuView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(c1cjf2.b, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00ae, c2220531Bom, false);
            if (c1cjf2.f == null) {
                c1cjf2.f = new C1CJD(c1cjf2);
            }
            c1cjf2.d.setAdapter((ListAdapter) c1cjf2.f);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(c1cjf2.d, c1cjf2);
        }
        ExpandedMenuView expandedMenuView = c1cjf2.d;
        panelFeatureState.LJFF = expandedMenuView;
        if (expandedMenuView != null) {
            return true;
        }
        return false;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Object obj = this.mHost;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof AppCompatDialog)) && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow)) != null && ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && getWrapped().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            return onKeyDown(keyCode, keyEvent);
        }
        return onKeyUp(keyCode, keyEvent);
    }

    public void doInvalidatePanelMenu(int i) {
        PanelFeatureState panelState;
        PanelFeatureState panelState2 = getPanelState(i, true);
        if (panelState2.LJII != null) {
            Bundle bundle = new Bundle();
            panelState2.LJII.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                panelState2.LJIILL = bundle;
            }
            panelState2.LJII.stopDispatchingItemsChanged();
            panelState2.LJII.clear();
        }
        panelState2.LJIILJJIL = true;
        panelState2.LJIILIIL = true;
        if ((i == 108 || i == 0) && this.mDecorContentParent != null && (panelState = getPanelState(0, false)) != null) {
            panelState.LJIIJ = false;
            preparePanel(panelState, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean requestWindowFeature(int i) {
        int iSanitizeWindowFeatureId = sanitizeWindowFeatureId(i);
        if (this.mWindowNoTitle && iSanitizeWindowFeatureId == 108) {
            return false;
        }
        if (this.mHasActionBar && iSanitizeWindowFeatureId == 1) {
            this.mHasActionBar = false;
        } else if (iSanitizeWindowFeatureId != 1) {
            if (iSanitizeWindowFeatureId != 2) {
                if (iSanitizeWindowFeatureId != 5) {
                    if (iSanitizeWindowFeatureId != 10) {
                        if (iSanitizeWindowFeatureId != 108) {
                            if (iSanitizeWindowFeatureId != 109) {
                                return this.mWindow.requestFeature(iSanitizeWindowFeatureId);
                            }
                            throwFeatureRequestIfSubDecorInstalled();
                            this.mOverlayActionBar = true;
                            return true;
                        }
                        throwFeatureRequestIfSubDecorInstalled();
                        this.mHasActionBar = true;
                        return true;
                    }
                    throwFeatureRequestIfSubDecorInstalled();
                    this.mOverlayActionMode = true;
                    return true;
                }
                throwFeatureRequestIfSubDecorInstalled();
                this.mFeatureIndeterminateProgress = true;
                return true;
            }
            throwFeatureRequestIfSubDecorInstalled();
            this.mFeatureProgress = true;
            return true;
        }
        throwFeatureRequestIfSubDecorInstalled();
        this.mWindowNoTitle = true;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(View view) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mSubDecor, R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        viewGroup.addView(view);
        getWrapped().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setSupportActionBar(Toolbar toolbar) {
        if (!(this.mHost instanceof Activity)) {
            return;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (!(supportActionBar instanceof C2232811CKm)) {
            this.mMenuInflater = null;
            if (supportActionBar != null) {
                supportActionBar.LJII();
            }
            if (toolbar != null) {
                C1CKR c1ckr = new C1CKR(toolbar, getTitle(), this.mAppCompatWindowCallback);
                this.mActionBar = c1ckr;
                this.mWindow.setCallback(c1ckr.LIZJ);
            } else {
                this.mActionBar = null;
                this.mWindow.setCallback(this.mAppCompatWindowCallback);
            }
            invalidateOptionsMenu();
            return;
        }
        throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
    }

    private boolean initializePanelMenu(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.mContext;
        int i = panelFeatureState.LIZ;
        if ((i == 0 || i == 108) && this.mDecorContentParent != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ee, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ef, typedValue, true);
            } else {
                theme.resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ef, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            } else if (themeNewTheme != null) {
            }
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
            contextThemeWrapper.getTheme().setTo(themeNewTheme);
            context = contextThemeWrapper;
        }
        C1CJJ c1cjj = new C1CJJ(context);
        c1cjj.setCallback(this);
        C1CJJ c1cjj2 = panelFeatureState.LJII;
        if (c1cjj != c1cjj2) {
            if (c1cjj2 != null) {
                c1cjj2.removeMenuPresenter(panelFeatureState.LJIIIIZZ);
            }
            panelFeatureState.LJII = c1cjj;
            if (panelFeatureState.LJIIIIZZ != null) {
                c1cjj.addMenuPresenter(panelFeatureState.LJIIIIZZ);
            }
        }
        return true;
    }

    private void reopenMenu(boolean z) {
        C1CL8 c1cl8 = this.mDecorContentParent;
        if (c1cl8 != null && c1cl8.LJFF() && (!ViewConfiguration.get(this.mContext).hasPermanentMenuKey() || this.mDecorContentParent.LJ())) {
            Window.Callback windowCallback = getWindowCallback();
            if (this.mDecorContentParent.LIZLLL() && z) {
                this.mDecorContentParent.LIZ();
                if (!this.mIsDestroyed) {
                    windowCallback.onPanelClosed(108, getPanelState(0, true).LJII);
                    return;
                }
                return;
            }
            if (windowCallback == null || this.mIsDestroyed) {
                return;
            }
            if (this.mInvalidatePanelMenuPosted && (this.mInvalidatePanelMenuFeatures & 1) != 0) {
                TimonTransmit.android_view_View_removeCallbacks(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow), this.mInvalidatePanelMenuRunnable);
                this.mInvalidatePanelMenuRunnable.run();
            }
            PanelFeatureState panelState = getPanelState(0, true);
            C1CJJ c1cjj = panelState.LJII;
            if (c1cjj == null || panelState.LJIILJJIL || !windowCallback.onPreparePanel(0, panelState.LJI, c1cjj)) {
                return;
            }
            windowCallback.onMenuOpened(108, panelState.LJII);
            this.mDecorContentParent.LIZIZ();
            return;
        }
        PanelFeatureState panelState2 = getPanelState(0, true);
        panelState2.LJIILIIL = true;
        closePanel(panelState2, false);
        openPanel(panelState2, null);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context attachBaseContext2(Context context) {
        Configuration configurationGenerateConfigDelta;
        this.mBaseContextAttached = true;
        int iMapNightMode = mapNightMode(context, calculateNightMode());
        if (sCanApplyOverrideConfiguration && (context instanceof android.view.ContextThemeWrapper)) {
            try {
                ((android.view.ContextThemeWrapper) context).applyOverrideConfiguration(createOverrideConfigurationForDayNight(context, iMapNightMode, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(createOverrideConfigurationForDayNight(context, iMapNightMode, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!sCanReturnDifferentContext) {
            super.attachBaseContext2(context);
            return context;
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        if (!configuration2.equals(configuration3)) {
            configurationGenerateConfigDelta = generateConfigDelta(configuration2, configuration3);
        } else {
            configurationGenerateConfigDelta = null;
        }
        Configuration configurationCreateOverrideConfigurationForDayNight = createOverrideConfigurationForDayNight(context, iMapNightMode, configurationGenerateConfigDelta);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, com.ss.android.ugc.aweme.R.style.__res_0x7f12055b);
        contextThemeWrapper.applyOverrideConfiguration(configurationCreateOverrideConfigurationForDayNight);
        try {
            if (context.getTheme() != null) {
                Resources.Theme theme = contextThemeWrapper.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    C1CLM.LIZ(theme);
                } else {
                    synchronized (C1CLL.LIZ) {
                        if (!C1CLL.LIZJ) {
                            try {
                                Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                                C1CLL.LIZIZ = declaredMethod;
                                declaredMethod.setAccessible(true);
                            } catch (NoSuchMethodException unused3) {
                            }
                            C1CLL.LIZJ = true;
                        }
                        Method method = C1CLL.LIZIZ;
                        if (method != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, theme, new Object[0]);
                            } catch (IllegalAccessException | InvocationTargetException unused4) {
                                C1CLL.LIZIZ = null;
                            }
                        }
                    }
                }
            }
        } catch (NullPointerException unused5) {
        }
        super.attachBaseContext2(contextThemeWrapper);
        return contextThemeWrapper;
    }

    private boolean initializePanelDecor(PanelFeatureState panelFeatureState) {
        Context actionBarThemedContext = getActionBarThemedContext();
        panelFeatureState.getClass();
        TypedValue typedValue = new TypedValue();
        Resources.Theme themeNewTheme = actionBarThemedContext.getResources().newTheme();
        themeNewTheme.setTo(actionBarThemedContext.getTheme());
        themeNewTheme.resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e8, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            themeNewTheme.applyStyle(i, true);
        }
        themeNewTheme.resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f040989, typedValue, true);
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            themeNewTheme.applyStyle(i2, true);
        } else {
            themeNewTheme.applyStyle(com.ss.android.ugc.aweme.R.style.__res_0x7f1200f8, true);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(actionBarThemedContext, 0);
        contextThemeWrapper.getTheme().setTo(themeNewTheme);
        panelFeatureState.LJIIIZ = contextThemeWrapper;
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(new int[]{R.attr.windowIsFloating, R.attr.windowAnimationStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040000, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040010, com.ss.android.ugc.aweme.R.attr.__res_0x7f040011, com.ss.android.ugc.aweme.R.attr.__res_0x7f040012, com.ss.android.ugc.aweme.R.attr.__res_0x7f040013, com.ss.android.ugc.aweme.R.attr.__res_0x7f040014, com.ss.android.ugc.aweme.R.attr.__res_0x7f040015, com.ss.android.ugc.aweme.R.attr.__res_0x7f040016, com.ss.android.ugc.aweme.R.attr.__res_0x7f040017, com.ss.android.ugc.aweme.R.attr.__res_0x7f040018, com.ss.android.ugc.aweme.R.attr.__res_0x7f040019, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040042, com.ss.android.ugc.aweme.R.attr.__res_0x7f040077, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400eb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ec, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ee, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ef, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fd, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040100, com.ss.android.ugc.aweme.R.attr.__res_0x7f040101, com.ss.android.ugc.aweme.R.attr.__res_0x7f040108, com.ss.android.ugc.aweme.R.attr.__res_0x7f040112, com.ss.android.ugc.aweme.R.attr.__res_0x7f040113, com.ss.android.ugc.aweme.R.attr.__res_0x7f040114, com.ss.android.ugc.aweme.R.attr.__res_0x7f040115, com.ss.android.ugc.aweme.R.attr.__res_0x7f04014a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402aa, com.ss.android.ugc.aweme.R.attr.colorControlActivated, com.ss.android.ugc.aweme.R.attr.colorControlHighlight, com.ss.android.ugc.aweme.R.attr.colorControlNormal, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402f5, com.ss.android.ugc.aweme.R.attr.colorAccent, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402ff, com.ss.android.ugc.aweme.R.attr.colorPrimary, com.ss.android.ugc.aweme.R.attr.colorPrimaryDark, com.ss.android.ugc.aweme.R.attr.__res_0x7f040332, com.ss.android.ugc.aweme.R.attr.__res_0x7f04033a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403ce, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403cf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040441, com.ss.android.ugc.aweme.R.attr.__res_0x7f040466, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f040502, com.ss.android.ugc.aweme.R.attr.__res_0x7f04050c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040527, com.ss.android.ugc.aweme.R.attr.dropdownListPreferredItemHeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040660, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040870, com.ss.android.ugc.aweme.R.attr.__res_0x7f040873, com.ss.android.ugc.aweme.R.attr.__res_0x7f040874, com.ss.android.ugc.aweme.R.attr.__res_0x7f040875, com.ss.android.ugc.aweme.R.attr.__res_0x7f040876, com.ss.android.ugc.aweme.R.attr.__res_0x7f040877, com.ss.android.ugc.aweme.R.attr.__res_0x7f040878, com.ss.android.ugc.aweme.R.attr.__res_0x7f040988, com.ss.android.ugc.aweme.R.attr.__res_0x7f040989, com.ss.android.ugc.aweme.R.attr.__res_0x7f04098a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a04, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a06, com.ss.android.ugc.aweme.R.attr.selectableItemBackground, com.ss.android.ugc.aweme.R.attr.selectableItemBackgroundBorderless, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a8c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa6, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa7, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040be8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040bfc, com.ss.android.ugc.aweme.R.attr.spinnerDropDownItemStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c7f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d2e, com.ss.android.ugc.aweme.R.attr.windowActionBar, com.ss.android.ugc.aweme.R.attr.windowNoTitle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d90, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d92, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d93, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d99, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e00, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e05, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e06, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ef5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f36, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f37, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f38, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f39, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3e});
        panelFeatureState.LIZIZ = typedArrayObtainStyledAttributes.getResourceId(90, 0);
        panelFeatureState.LIZLLL = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        panelFeatureState.LJ = new C2220531Bom(this, panelFeatureState.LJIIIZ);
        panelFeatureState.LIZJ = 81;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.AbstractC2232801CKl startSupportActionModeFromWindow(X.InterfaceC2232761CKh r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.startSupportActionModeFromWindow(X.1CKh):X.1CKl");
    }

    public AppCompatDelegateImpl(Activity activity, AppCompatCallback appCompatCallback) {
        this(activity, null, appCompatCallback, activity);
    }

    public AppCompatDelegateImpl(Dialog dialog, AppCompatCallback appCompatCallback) {
        this(dialog.getContext(), dialog.getWindow(), appCompatCallback, dialog);
    }

    private boolean onKeyDownPanel(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            PanelFeatureState panelState = getPanelState(i, true);
            if (!panelState.LJIIL) {
                return preparePanel(panelState, keyEvent);
            }
            return false;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ensureSubDecor();
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mSubDecor, R.id.content)).addView(view, layoutParams);
        getWrapped().onContentChanged();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i != 4) {
            if (i == 82) {
                onKeyDownPanel(0, keyEvent);
                return true;
            }
        } else {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.mLongPressBackDown = z;
        }
        return false;
    }

    @Override // X.C1CJP
    public boolean onMenuItemSelected(C1CJJ c1cjj, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateFindMenuPanel;
        Window.Callback windowCallback = getWindowCallback();
        if (windowCallback != null && !this.mIsDestroyed && (panelFeatureStateFindMenuPanel = findMenuPanel(c1cjj.getRootMenu())) != null) {
            return windowCallback.onMenuItemSelected(panelFeatureStateFindMenuPanel.LIZ, menuItem);
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mSubDecor, R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        viewGroup.addView(view, layoutParams);
        getWrapped().onContentChanged();
    }

    public PanelFeatureState getPanelState(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.mPanels;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.mPanels = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState == null) {
            PanelFeatureState panelFeatureState2 = new PanelFeatureState(i);
            panelFeatureStateArr[i] = panelFeatureState2;
            return panelFeatureState2;
        }
        return panelFeatureState;
    }

    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null && supportActionBar.LJIIIIZZ(i, keyEvent)) {
            return true;
        }
        if (this.mPreparedPanel != null && performPanelShortcut(this.mPreparedPanel, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState = this.mPreparedPanel;
            if (panelFeatureState != null) {
                panelFeatureState.LJIIJJI = true;
            }
            return true;
        }
        if (this.mPreparedPanel == null) {
            PanelFeatureState panelState = getPanelState(0, true);
            preparePanel(panelState, keyEvent);
            boolean zPerformPanelShortcut = performPanelShortcut(panelState, keyEvent.getKeyCode(), keyEvent, 1);
            panelState.LJIIJ = false;
            if (zPerformPanelShortcut) {
                return true;
            }
        }
        return false;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 82) {
                onKeyUpPanel(0, keyEvent);
                return true;
            }
        } else {
            boolean z = this.mLongPressBackDown;
            this.mLongPressBackDown = false;
            PanelFeatureState panelState = getPanelState(0, false);
            if (panelState != null && panelState.LJIIL) {
                if (!z) {
                    closePanel(panelState, true);
                }
                return true;
            }
            if (onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean onKeyUpPanel(int r6, android.view.KeyEvent r7) {
        /*
            r5 = this;
            X.1CKl r0 = r5.mActionMode
            r2 = 0
            if (r0 == 0) goto L6
            return r2
        L6:
            r3 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r4 = r5.getPanelState(r6, r3)
            if (r6 != 0) goto L58
            X.1CL8 r0 = r5.mDecorContentParent
            if (r0 == 0) goto L58
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L58
            android.content.Context r0 = r5.mContext
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            boolean r0 = r0.hasPermanentMenuKey()
            if (r0 != 0) goto L58
            X.1CL8 r0 = r5.mDecorContentParent
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L51
            boolean r0 = r5.mIsDestroyed
            if (r0 != 0) goto L79
            boolean r0 = r5.preparePanel(r4, r7)
            if (r0 == 0) goto L79
            X.1CL8 r0 = r5.mDecorContentParent
            boolean r3 = r0.LIZIZ()
        L3b:
            if (r3 == 0) goto L50
        L3d:
            android.content.Context r0 = r5.mContext
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r1.getSystemService(r0)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            if (r0 == 0) goto L50
            r0.playSoundEffect(r2)
        L50:
            return r3
        L51:
            X.1CL8 r0 = r5.mDecorContentParent
            boolean r3 = r0.LIZ()
            goto L3b
        L58:
            boolean r1 = r4.LJIIL
            if (r1 != 0) goto L74
            boolean r0 = r4.LJIIJJI
            if (r0 != 0) goto L74
            boolean r0 = r4.LJIIJ
            if (r0 == 0) goto L79
            boolean r0 = r4.LJIILJJIL
            if (r0 == 0) goto L70
            r4.LJIIJ = r2
            boolean r0 = r5.preparePanel(r4, r7)
            if (r0 == 0) goto L79
        L70:
            r5.openPanel(r4, r7)
            goto L3d
        L74:
            r5.closePanel(r4, r3)
            r3 = r1
            goto L3b
        L79:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.onKeyUpPanel(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean updateForNightMode(int r8, boolean r9) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r7 = this;
            android.content.Context r0 = r7.mContext
            r6 = 0
            android.content.res.Configuration r1 = r7.createOverrideConfigurationForDayNight(r0, r8, r6)
            boolean r5 = r7.isActivityManifestHandlingUiMode()
            android.content.Context r0 = r7.mContext
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.uiMode
            r4 = r0 & 48
            int r0 = r1.uiMode
            r3 = r0 & 48
            r2 = 1
            if (r4 == r3) goto L55
            if (r9 == 0) goto L55
            if (r5 != 0) goto L55
            boolean r0 = r7.mBaseContextAttached
            if (r0 == 0) goto L55
            boolean r0 = androidx.appcompat.app.AppCompatDelegateImpl.sCanReturnDifferentContext
            if (r0 != 0) goto L30
            boolean r0 = r7.mCreated
            if (r0 == 0) goto L55
        L30:
            java.lang.Object r1 = r7.mHost
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L55
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r0 = r1.isChild()
            if (r0 != 0) goto L55
            java.lang.Object r0 = r7.mHost
            android.app.Activity r0 = (android.app.Activity) r0
            androidx.core.app.ActivityCompat.recreate(r0)
            r0 = 1
        L46:
            r2 = r0
            if (r2 == 0) goto L54
        L49:
            java.lang.Object r1 = r7.mHost
            boolean r0 = r1 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto L54
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            r1.onNightModeChanged(r8)
        L54:
            return r2
        L55:
            r0 = 0
            if (r4 == r3) goto L46
            r7.updateResourcesConfigurationForNightMode(r3, r5, r6)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.updateForNightMode(int, boolean):boolean");
    }

    public void closePanel(PanelFeatureState panelFeatureState, boolean z) {
        C2220531Bom c2220531Bom;
        C1CL8 c1cl8;
        if (z && panelFeatureState.LIZ == 0 && (c1cl8 = this.mDecorContentParent) != null && c1cl8.LIZLLL()) {
            checkCloseActionMenu(panelFeatureState.LJII);
            return;
        }
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        if (windowManager != null && panelFeatureState.LJIIL && (c2220531Bom = panelFeatureState.LJ) != null) {
            androidx_appcompat_app_AppCompatDelegateImpl_279154247_android_view_WindowManager_removeView(windowManager, c2220531Bom);
            if (z) {
                callOnPanelClosed(panelFeatureState.LIZ, panelFeatureState, null);
            }
        }
        panelFeatureState.LJIIJ = false;
        panelFeatureState.LJIIJJI = false;
        panelFeatureState.LJIIL = false;
        panelFeatureState.LJFF = null;
        panelFeatureState.LJIILIIL = true;
        if (this.mPreparedPanel == panelFeatureState) {
            this.mPreparedPanel = null;
        }
    }

    public int mapNightMode(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i != 0) {
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        return getAutoBatteryNightModeManager(context).LIZJ();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return getAutoTimeNightModeManager(context).LIZJ();
            }
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0081, code lost:
    
        if (r3.f.getCount() > 0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void openPanel(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.openPanel(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.1CLD] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean preparePanel(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r9, android.view.KeyEvent r10) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):boolean");
    }

    public static Configuration generateConfigDelta(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f = configuration.fontScale;
            float f2 = configuration2.fontScale;
            if (f != f2) {
                configuration3.fontScale = f2;
            }
            int i = configuration.mcc;
            int i2 = configuration2.mcc;
            if (i != i2) {
                configuration3.mcc = i2;
            }
            int i3 = configuration.mnc;
            int i4 = configuration2.mnc;
            if (i3 != i4) {
                configuration3.mnc = i4;
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                LocaleList locales = configuration.getLocales();
                LocaleList locales2 = configuration2.getLocales();
                if (!locales.equals(locales2)) {
                    configuration3.setLocales(locales2);
                    configuration3.locale = configuration2.locale;
                }
            } else if (!C0HKO.LIZ(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & CameraPositionConfigMaxFrameSize.DEFAULT;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & CameraPositionConfigMaxFrameSize.DEFAULT)) {
                configuration3.screenLayout |= i25 & CameraPositionConfigMaxFrameSize.DEFAULT;
            }
            if (i5 >= 26) {
                int i26 = configuration.colorMode & 3;
                int i27 = configuration2.colorMode & 3;
                if (i26 != i27) {
                    configuration3.colorMode |= i27;
                }
                int i28 = configuration.colorMode & 12;
                int i29 = configuration2.colorMode & 12;
                if (i28 != i29) {
                    configuration3.colorMode |= i29;
                }
            }
            int i30 = configuration.uiMode & 15;
            int i31 = configuration2.uiMode;
            if (i30 != (i31 & 15)) {
                configuration3.uiMode |= i31 & 15;
            }
            int i32 = configuration.uiMode & 48;
            int i33 = configuration2.uiMode;
            if (i32 != (i33 & 48)) {
                configuration3.uiMode |= i33 & 48;
            }
            int i34 = configuration.screenWidthDp;
            int i35 = configuration2.screenWidthDp;
            if (i34 != i35) {
                configuration3.screenWidthDp = i35;
            }
            int i36 = configuration.screenHeightDp;
            int i37 = configuration2.screenHeightDp;
            if (i36 != i37) {
                configuration3.screenHeightDp = i37;
            }
            int i38 = configuration.smallestScreenWidthDp;
            int i39 = configuration2.smallestScreenWidthDp;
            if (i38 != i39) {
                configuration3.smallestScreenWidthDp = i39;
            }
            int i40 = configuration.densityDpi;
            int i41 = configuration2.densityDpi;
            if (i40 != i41) {
                configuration3.densityDpi = i41;
            }
        }
        return configuration3;
    }

    public final int updateStatusGuard(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        int systemWindowInsetTop;
        boolean z;
        int systemWindowInsetLeft;
        int systemWindowInsetRight;
        boolean z2;
        int i = 0;
        if (windowInsetsCompat != null) {
            systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        } else if (rect != null) {
            systemWindowInsetTop = rect.top;
        } else {
            systemWindowInsetTop = 0;
        }
        ActionBarContextView actionBarContextView = this.mActionModeView;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mActionModeView.getLayoutParams();
            z = true;
            if (this.mActionModeView.isShown()) {
                if (this.mTempRect1 == null) {
                    this.mTempRect1 = new Rect();
                    this.mTempRect2 = new Rect();
                }
                Rect rect2 = this.mTempRect1;
                Rect rect3 = this.mTempRect2;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                }
                ViewGroup viewGroup = this.mSubDecor;
                Method method = ViewUtils.LIZ;
                if (method != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewGroup, new Object[]{rect2, rect3});
                    } catch (Exception unused) {
                    }
                }
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this.mSubDecor);
                if (rootWindowInsets == null) {
                    systemWindowInsetLeft = 0;
                    systemWindowInsetRight = 0;
                } else {
                    systemWindowInsetLeft = rootWindowInsets.getSystemWindowInsetLeft();
                    systemWindowInsetRight = rootWindowInsets.getSystemWindowInsetRight();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && this.mStatusGuard == null) {
                    View view = new View(this.mContext);
                    this.mStatusGuard = view;
                    view.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = systemWindowInsetLeft;
                    layoutParams.rightMargin = systemWindowInsetRight;
                    this.mSubDecor.addView(this.mStatusGuard, -1, layoutParams);
                } else {
                    View view2 = this.mStatusGuard;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != systemWindowInsetLeft || marginLayoutParams2.rightMargin != systemWindowInsetRight) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = systemWindowInsetLeft;
                            marginLayoutParams2.rightMargin = systemWindowInsetRight;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mStatusGuard, marginLayoutParams2);
                        }
                    }
                }
                View view3 = this.mStatusGuard;
                if (view3 != null) {
                    if (view3.getVisibility() != 0) {
                        updateStatusGuardColor(this.mStatusGuard);
                    }
                } else {
                    z = false;
                }
                if (!this.mOverlayActionMode && z) {
                    systemWindowInsetTop = 0;
                }
                if (z2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mActionModeView, marginLayoutParams);
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mActionModeView, marginLayoutParams);
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        View view4 = this.mStatusGuard;
        if (view4 != null) {
            if (!z) {
                i = 8;
            }
            view4.setVisibility(i);
        }
        return systemWindowInsetTop;
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback) {
        this(context, window, appCompatCallback, context);
    }

    public AppCompatDelegateImpl(Context context, Activity activity, AppCompatCallback appCompatCallback) {
        this(context, null, appCompatCallback, activity);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private Configuration createOverrideConfigurationForDayNight(Context context, int i, Configuration configuration) {
        int i2;
        if (i != 1) {
            if (i != 2) {
                i2 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
            } else {
                i2 = 32;
            }
        } else {
            i2 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void callOnPanelClosed(int r3, androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r4, android.view.Menu r5) {
        /*
            r2 = this;
            if (r5 != 0) goto L16
            if (r4 != 0) goto Lf
            if (r3 < 0) goto L19
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[] r1 = r2.mPanels
            int r0 = r1.length
            if (r3 >= r0) goto L19
            r4 = r1[r3]
            if (r4 == 0) goto L19
        Lf:
            X.1CJJ r5 = r4.LJII
        L11:
            boolean r0 = r4.LJIIL
            if (r0 != 0) goto L19
            return
        L16:
            if (r4 == 0) goto L19
            goto L11
        L19:
            boolean r0 = r2.mIsDestroyed
            if (r0 != 0) goto L26
            X.1CKj r0 = r2.mAppCompatWindowCallback
            android.view.Window$Callback r0 = r0.getWrapped()
            r0.onPanelClosed(r3, r5)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.callOnPanelClosed(int, androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.Menu):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateResourcesConfigurationForNightMode(int i, boolean z, Configuration configuration) {
        Resources resources = this.mContext.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            ResourcesFlusher.flush(resources);
        }
        int i2 = this.mThemeResId;
        if (i2 != 0) {
            this.mContext.setTheme(i2);
            this.mContext.getTheme().applyStyle(this.mThemeResId, true);
        }
        if (z) {
            Object obj = this.mHost;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof LifecycleOwner) {
                    if (((LifecycleOwner) activity).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else {
                    if (!this.mStarted) {
                        return;
                    }
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return createView(view, str, context, attributeSet);
    }

    private boolean performPanelShortcut(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        C1CJJ c1cjj;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.LJIIJ || preparePanel(panelFeatureState, keyEvent)) && (c1cjj = panelFeatureState.LJII) != null && (zPerformShortcut = c1cjj.performShortcut(i, keyEvent, i2)) && (i2 & 1) == 0 && this.mDecorContentParent == null) {
            closePanel(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        RenamedSimpleArrayMap<String, Integer> renamedSimpleArrayMap;
        Integer num;
        AppCompatActivity appCompatActivityTryUnwrapContext;
        this.mHandleNativeActionModes = true;
        this.mLocalNightMode = -100;
        this.mInvalidatePanelMenuRunnable = new Runnable() { // from class: X.1CLI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppCompatDelegateImpl appCompatDelegateImpl = this.a;
                if ((appCompatDelegateImpl.mInvalidatePanelMenuFeatures & 1) != 0) {
                    appCompatDelegateImpl.doInvalidatePanelMenu(0);
                }
                AppCompatDelegateImpl appCompatDelegateImpl2 = this.a;
                if ((appCompatDelegateImpl2.mInvalidatePanelMenuFeatures & 4096) != 0) {
                    appCompatDelegateImpl2.doInvalidatePanelMenu(108);
                }
                AppCompatDelegateImpl appCompatDelegateImpl3 = this.a;
                appCompatDelegateImpl3.mInvalidatePanelMenuPosted = false;
                appCompatDelegateImpl3.mInvalidatePanelMenuFeatures = 0;
            }
        };
        this.mContext = context;
        this.mAppCompatCallback = appCompatCallback;
        this.mHost = obj;
        if ((obj instanceof Dialog) && (appCompatActivityTryUnwrapContext = tryUnwrapContext()) != null) {
            this.mLocalNightMode = appCompatActivityTryUnwrapContext.getDelegate().getLocalNightMode();
        }
        if (this.mLocalNightMode == -100 && (num = (renamedSimpleArrayMap = sLocalNightModes).get(obj.getClass().getName())) != null) {
            this.mLocalNightMode = num.intValue();
            renamedSimpleArrayMap.remove(obj.getClass().getName());
        }
        if (window != null) {
            attachToWindow(window);
        }
        AppCompatDrawableManager.preload();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View createView(android.view.View r19, java.lang.String r20, android.content.Context r21, android.util.AttributeSet r22) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.createView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }
}
