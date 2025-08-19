package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.navigation.Record;
import com.bytedance.scene.utlity.SceneInternalException;
import com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLogger;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2274071Dsw extends AbstractC2274651Dts implements InterfaceC720580S8f, InterfaceC2274151Dt4 {
    public boolean a;
    public boolean d;
    public boolean f;
    public final C2274041Dst b = new C2274041Dst();
    public String c = "";
    public final List<Fragment> e = new ArrayList();
    public final C2272291Dq4 g = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1Dq4
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentViewDestroyed(fm, f);
            ((ArrayList) this.a.e).remove(f);
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f, v, bundle);
            try {
                if (Intrinsics.areEqual(C0R66.LIZ(v), this.a) && !((ArrayList) this.a.e).contains(f)) {
                    ((ArrayList) this.a.e).add(f);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.roo.SCreationRootGroupScene$fragmentLifecycleCallbacks$1", "onFragmentViewCreated", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        }
    };

    public int LLJJIJIL() {
        return 1;
    }

    public abstract SCreationPageTag LLJJJ();

    public PublishPageAnimation.AnimPair LLJJJIL() {
        return null;
    }

    public PublishPageAnimation.AnimPair LLJJL() {
        return null;
    }

    public int LLJLIL() {
        return 1;
    }

    public boolean LLJLLIL() {
        return false;
    }

    public boolean LLJZIJLIL(Bundle bundle) {
        return true;
    }

    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public void onEnterAnimationComplete() {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    public void onTrimMemory(int i) {
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.a;
    }

    @Override // X.InterfaceC2274151Dt4
    public void LJJIII() {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void LLLII() {
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void finish() {
        try {
            LLJJIJIIJIL();
        } catch (SceneInternalException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.roo.SCreationRootGroupScene", "fin1", "com/bytedance/scene/utlity/SceneInternalException", ProfileManager.VERSION);
            SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.1Dsx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zIsFinishing;
                    boolean zIsFinishing2;
                    Lifecycle lifecycle;
                    Activity activity;
                    Lifecycle.State currentState;
                    Lifecycle lifecycle2;
                    InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SCreationRootGroupScene : exception=");
                    sb.append(e);
                    SCLogger.LIZ(StringBuilderCache.release(sb));
                    Activity activity2 = this.getActivity();
                    boolean zIsDestroyed = true;
                    if (activity2 == null) {
                        zIsFinishing = true;
                    } else {
                        zIsFinishing = activity2.isFinishing();
                    }
                    Lifecycle.State currentState2 = null;
                    if (!zIsFinishing && (activity = this.getActivity()) != null && !activity.isDestroyed()) {
                        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this);
                        if (navigationSceneLIZ != null && (lifecycle2 = navigationSceneLIZ.getLifecycle()) != null) {
                            currentState = lifecycle2.getCurrentState();
                        } else {
                            currentState = null;
                        }
                        if (currentState != Lifecycle.State.DESTROYED) {
                            this.LLJJIJIIJIL();
                            return;
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SCreationRootGroupScene : ");
                    sb2.append(this);
                    sb2.append(" isFinishing=");
                    Activity activity3 = this.getActivity();
                    if (activity3 == null) {
                        zIsFinishing2 = true;
                    } else {
                        zIsFinishing2 = activity3.isFinishing();
                    }
                    sb2.append(zIsFinishing2);
                    sb2.append(", isDestroyed=");
                    Activity activity4 = this.getActivity();
                    if (activity4 != null) {
                        zIsDestroyed = activity4.isDestroyed();
                    }
                    sb2.append(zIsDestroyed);
                    sb2.append("， currentState=");
                    NavigationScene navigationSceneLIZ2 = C0GY5.LIZ(this);
                    if (navigationSceneLIZ2 != null && (lifecycle = navigationSceneLIZ2.getLifecycle()) != null) {
                        currentState2 = lifecycle.getCurrentState();
                    }
                    sb2.append(currentState2);
                    SCLogger.LIZ(StringBuilderCache.release(sb2));
                }
            });
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onStop() {
        super.onStop();
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCreationRootGroupScene LifecycleLog: ");
        sb.append(this);
        sb.append(" onStop");
        SCLogger.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCreationRootGroupScene LifecycleLog: ");
        sb.append(this);
        sb.append(" onPause");
        SCLogger.LIZ(StringBuilderCache.release(sb));
        LLJLLL(Lifecycle.State.STARTED);
    }

    @Override // com.bytedance.scene.Scene
    public void onStart() {
        super.onStart();
        LLLII();
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCreationRootGroupScene LifecycleLog: ");
        sb.append(this);
        sb.append(" onStart");
        SCLogger.LIZ(StringBuilderCache.release(sb));
        LLJLLL(Lifecycle.State.STARTED);
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        this.a = false;
        super.onDestroyView();
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCreationRootGroupScene LifecycleLog: ");
        sb.append(this);
        sb.append(" onDestroyView");
        SCLogger.LIZ(StringBuilderCache.release(sb));
        if (!((ArrayList) this.e).isEmpty()) {
            FragmentManager supportFragmentManager = SceneExtensionsKt.LJ(this).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (!supportFragmentManager.isDestroyed()) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Iterator it = ((ArrayList) this.e).iterator();
                while (it.hasNext()) {
                    fragmentTransactionBeginTransaction.remove((Fragment) it.next());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        SceneExtensionsKt.LJ(this).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.g);
    }

    @Override // com.bytedance.scene.Scene
    public void onResume() {
        boolean z;
        super.onResume();
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCreationRootGroupScene LifecycleLog: ");
        sb.append(this);
        sb.append(" onResume");
        SCLogger.LIZ(StringBuilderCache.release(sb));
        LLJLLL(Lifecycle.State.RESUMED);
        if (this.b.LIZJ) {
            Record recordLJIJJLI = C0GY5.LIZIZ(this).d.LJIJJLI(this);
            if (recordLJIJJLI != null) {
                if (recordLJIJJLI.b) {
                    NavigationScene navigationSceneLIZIZ = C0GY5.LIZIZ(this);
                    NavigationScene.TranslucentOption translucentOption = NavigationScene.TranslucentOption.FROM_TRANSLUCENT;
                    C20342614c1.LIZ();
                    if (navigationSceneLIZIZ.d.LJIJJLI(this) != null) {
                        InterfaceC2274691Dtw interfaceC2274691Dtw = navigationSceneLIZIZ.d;
                        if (translucentOption == NavigationScene.TranslucentOption.TO_TRANSLUCENT) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC2274691Dtw.LJJIII(this, z);
                        return;
                    }
                    throw new IllegalArgumentException("Scene not found");
                }
                return;
            }
            throw new IllegalArgumentException("Scene not found");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIIJIL() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2274071Dsw.LLJJIJIIJIL():void");
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.a = false;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("SCreationRootGroupScene.embedded_scene_id", this.c);
    }

    public final void LLL(Function1<? super C2274041Dst, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (getView() == null) {
            config.invoke(this.b);
            this.b.getClass();
            setTheme(0);
            return;
        }
        throw new IllegalStateException("please invoke saaConfig before view created");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        boolean z;
        String string;
        this.a = true;
        super.onCreate(bundle);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (bundle == null || (string = bundle.getString("SCreationRootGroupScene.embedded_scene_id")) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.c = string;
        registerChildSceneLifecycleCallbacks(new C703120RbH() { // from class: X.1Dsz
            @Override // X.C703120RbH, X.InterfaceC2274701Dtx
            public final void LJJIII(Scene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene.getTheme() == 0) {
                    scene.setTheme(this.LIZ.getTheme());
                }
            }
        }, true);
    }

    public final void LLJLLL(Lifecycle.State state) {
        if (((ArrayList) this.e).isEmpty()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = SceneExtensionsKt.LJ(this).getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Iterator<Fragment> it = this.e.iterator();
        while (it.hasNext()) {
            fragmentTransactionBeginTransaction.setMaxLifecycle(it.next(), state);
        }
        try {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.roo.SCreationRootGroupScene", "moveFragmentsLifecycleState", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ToolsLogUtil.e(C1898460zOT.LIZIZ, "moveFragmentsLifecycleState", e);
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        Window window;
        View view;
        super.onActivityCreated(bundle);
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCreationRootGroupScene LifecycleLog: ");
        sb.append(this);
        sb.append(" onActivityCreated");
        SCLogger.LIZ(StringBuilderCache.release(sb));
        if (!this.b.LIZIZ && (view = getView()) != null) {
            view.setLayerType(1, null);
        }
        SceneExtensionsKt.LJ(this).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.g, false);
        NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.LLJJJ(this, new InterfaceC2276231DwQ() { // from class: X.1Dt0
                @Override // X.InterfaceC2276231DwQ
                public final boolean onBackPressed() {
                    return this.a.onBackPressed();
                }
            });
        }
        Activity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
    }

    public final void LLLFF(int i, Intent intent) {
        List<Scene> sceneList;
        this.f = true;
        NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
        if (navigationSceneLIZ != null && (sceneList = navigationSceneLIZ.getSceneList()) != null && sceneList.size() == 1) {
            Activity activity = getActivity();
            if (activity != null) {
                activity.setResult(i, intent);
                return;
            }
            return;
        }
        NavigationScene navigationSceneLIZ2 = C682030QiM.LIZ(this);
        if (navigationSceneLIZ2 == null) {
            return;
        }
        navigationSceneLIZ2.d.LJJIJ(this, new C2274001Dsp(i, intent));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }
}
