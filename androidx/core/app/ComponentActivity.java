package androidx.core.app;

import X.C1DWY;
import X.C2273171DrU;
import android.R;
import android.app.Activity;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.AndroidOActivityLancet;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes44.dex */
public class ComponentActivity extends Activity implements LifecycleOwner, KeyEventDispatcher.Component {
    public RenamedSimpleArrayMap<Class<? extends C1DWY>, C1DWY> mExtraDataMap = new RenamedSimpleArrayMap<>();
    public LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);

    public void androidx_core_app_ComponentActivity__onStop$___twin___() {
        super.onStop();
    }

    public void androidx_core_app_ComponentActivity__setRequestedOrientation$___twin___(int i) {
        INVOKESPECIAL_androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_AndroidOActivityLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity
    public void onStop() {
        androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_AndroidOActivityLancet_setRequestedOrientation(this, i);
    }

    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public void androidx_core_app_ComponentActivity__onCreate$___twin___(Bundle bundle) {
        INVOKESPECIAL_androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        C2273171DrU.LIZIZ(this);
    }

    public final boolean shouldDumpInternalState(String[] strArr) {
        return !shouldSkipDump(strArr);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public <T extends C1DWY> T getExtraData(Class<T> cls) {
        return (T) this.mExtraDataMap.get(cls);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.mLifecycleRegistry.markState(Lifecycle.State.CREATED);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void putExtraData(C1DWY c1dwy) {
        this.mExtraDataMap.put(c1dwy.getClass(), c1dwy);
    }

    public static void androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(ComponentActivity componentActivity) {
        componentActivity.androidx_core_app_ComponentActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(componentActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, keyEvent)) {
            return true;
        }
        return KeyEventDispatcher.LIZ(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean shouldSkipDump(java.lang.String[] r3) {
        /*
            r2 = 0
            if (r3 == 0) goto L12
            int r0 = r3.length
            if (r0 <= 0) goto L12
            r1 = r3[r2]
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -645125871: goto L33;
                case 100470631: goto L4c;
                case 472614934: goto L43;
                case 1159329357: goto L23;
                case 1455016274: goto L13;
                default: goto L12;
            }
        L12:
            return r2
        L13:
            java.lang.String r0 = "--autofill"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r1 < r0) goto L22
            r2 = 1
        L22:
            return r2
        L23:
            java.lang.String r0 = "--contentcapture"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 < r0) goto L32
            r2 = 1
        L32:
            return r2
        L33:
            java.lang.String r0 = "--translation"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r1 < r0) goto L12
            r2 = 1
            return r2
        L43:
            java.lang.String r0 = "--list-dumpables"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L55
            return r2
        L4c:
            java.lang.String r0 = "--dump-dumpable"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L55
            return r2
        L55:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r1 < r0) goto L5c
            r2 = 1
        L5c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ComponentActivity.shouldSkipDump(java.lang.String[]):boolean");
    }

    public static void androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_AndroidOActivityLancet_onCreate(ComponentActivity componentActivity, Bundle bundle) {
        AndroidOActivityLancet.tryFixAndroidOBugForOnCreate(componentActivity);
        componentActivity.androidx_core_app_ComponentActivity__onCreate$___twin___(bundle);
    }

    public static void INVOKESPECIAL_androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(Activity activity, int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (activity.getClass().getSimpleName().equals("LivePlayActivity") || activity.getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    public static void INVOKESPECIAL_androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void androidx_core_app_ComponentActivity_com_ss_android_ugc_aweme_lancet_AndroidOActivityLancet_setRequestedOrientation(ComponentActivity componentActivity, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            componentActivity.androidx_core_app_ComponentActivity__setRequestedOrientation$___twin___(i);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = componentActivity.obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (!z) {
            componentActivity.androidx_core_app_ComponentActivity__setRequestedOrientation$___twin___(i);
        }
    }
}
