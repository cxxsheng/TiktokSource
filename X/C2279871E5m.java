package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.ScopeNameConflictException;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskManager;
import com.ss.android.ugc.aweme.rips2.RipsCore;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1E5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279871E5m implements InterfaceC1728110uxi {
    public LifecycleOwner LIZJ;
    public RipsBackPressDispatcher LIZLLL;
    public final RipsCore LIZ = new RipsCore();
    public final List<C2279881E5n> LIZIZ = new ArrayList();
    public final List<C1E66> LJ = new ArrayList();

    @Override // X.InterfaceC1728110uxi
    public final C19527011Ld LJ() {
        return this.LIZ.LJIILJJIL;
    }

    @Override // X.InterfaceC1728110uxi
    public final C2279821E5h LJI() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC1728110uxi
    public final InterfaceC834820WiD LIZ() {
        return this.LIZ.LJFF.LIZ();
    }

    @Override // X.InterfaceC1728110uxi
    public final RipsBackPressDispatcher LJII() {
        RipsBackPressDispatcher ripsBackPressDispatcher = this.LIZLLL;
        if (ripsBackPressDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackPressDispatcher");
        }
        return ripsBackPressDispatcher;
    }

    @Override // X.InterfaceC1728110uxi
    public final LifecycleOwner getLifecycleOwner() {
        LifecycleOwner lifecycleOwner = this.LIZJ;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
        }
        return lifecycleOwner;
    }

    @Override // X.InterfaceC1728110uxi
    public final Context LJIIIIZZ() {
        RipsCore ripsCore = this.LIZ;
        synchronized (ripsCore) {
            Context context = ripsCore.LJIIIIZZ.get(ThreadMethodProxy.currentThread());
            if (context == null) {
                StringBuilder sb = StringBuilderCache.get();
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" require one context, and now we have ");
                sb.append(((ArrayList) ripsCore.LJII).size());
                sb.append(" context");
                C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
                context = (Context) RipsDslKt.pop(ripsCore.LJII);
                if (context != null) {
                    ConcurrentHashMap<Thread, Context> concurrentHashMap = ripsCore.LJIIIIZZ;
                    Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread2, "Thread.currentThread()");
                    concurrentHashMap.put(threadCurrentThread2, context);
                } else {
                    return null;
                }
            }
            return context;
        }
    }

    @Override // X.InterfaceC1728110uxi
    public final void clean() {
        RipsCore ripsCore = this.LIZ;
        ((ArrayList) ripsCore.LJIIJJI).clear();
        ripsCore.LIZLLL.clear();
        ((ArrayList) ripsCore.LJII).clear();
        ripsCore.LJIIIIZZ.clear();
        TaskManager taskManager = ripsCore.LJIIJ;
        if (taskManager != null) {
            taskManager.LIZJ = 0;
            taskManager.LIZ.clear();
            taskManager.LIZIZ.clear();
            taskManager.LJ.clear();
        }
        ((LinkedHashMap) ripsCore.LIZJ).clear();
        ((LinkedHashMap) ripsCore.LJIIL).clear();
        C19527011Ld c19527011Ld = ripsCore.LJIILJJIL;
        ((LinkedHashMap) c19527011Ld.LIZ).clear();
        c19527011Ld.LIZIZ.clear();
        c19527011Ld.LIZJ = 0L;
        c19527011Ld.LIZLLL = 0L;
        c19527011Ld.LJ = 0L;
        ripsCore.LJIILIIL = false;
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LJ).clear();
    }

    @Override // X.InterfaceC1728110uxi
    public final void LIZJ(InterfaceC1867010yZk provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        RipsCore ripsCore = this.LIZ;
        ripsCore.getClass();
        ripsCore.LJFF = provider;
    }

    @Override // X.InterfaceC1728110uxi
    public final boolean LIZLLL(Class<? extends RipsUI<?, ?>> ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return this.LIZ.LIZ(ui);
    }

    @Override // X.InterfaceC1728110uxi
    public final void LIZIZ(Method method, Function1<? super Object[], ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(function1, "default");
        RipsCore ripsCore = this.LIZ;
        ripsCore.getClass();
        ripsCore.LIZJ.put(method, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(androidx.lifecycle.ViewModelStoreOwner r9, androidx.lifecycle.LifecycleOwner r10) {
        /*
            r8 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.rips2.RipsCore r0 = r8.LIZ
            X.1E5h r3 = r0.LIZLLL
            boolean r2 = r9 instanceof androidx.fragment.app.FragmentActivity
            if (r2 == 0) goto Ld0
            r4 = r9
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        L10:
            java.lang.Class<android.app.Application> r0 = android.app.Application.class
            r5 = 0
            java.lang.Object r0 = r3.LIZ(r0, r5)
            if (r0 != 0) goto L88
            java.lang.Class<androidx.lifecycle.ViewModelStoreOwner> r0 = androidx.lifecycle.ViewModelStoreOwner.class
            r3.LIZLLL(r0, r9, r5)
            boolean r0 = r9 instanceof X.C1E64
            java.lang.String r6 = "applicationContext"
            if (r0 == 0) goto La3
            r7 = r9
            X.1E64 r7 = (X.C1E64) r7
            boolean r0 = r7.enableContextProvider()
            if (r0 == 0) goto La3
            androidx.fragment.app.FragmentActivity r1 = r7.provideActivity()
            java.lang.Class<androidx.fragment.app.FragmentActivity> r0 = androidx.fragment.app.FragmentActivity.class
            X.0yaN r1 = r3.LIZLLL(r0, r1, r5)
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            r1.LIZ(r0)
            android.content.Context r1 = r7.provideContext()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r3.LIZLLL(r0, r1, r5)
            android.content.Context r1 = r7.provideApplicationContext()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r3.LIZLLL(r0, r1, r6)
            android.app.Application r1 = r7.provideApplication()
            java.lang.Class<android.app.Application> r0 = android.app.Application.class
            r3.LIZLLL(r0, r1, r5)
        L57:
            boolean r1 = r9 instanceof androidx.fragment.app.Fragment
            if (r1 == 0) goto L60
            java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
            r3.LIZLLL(r0, r9, r5)
        L60:
            if (r10 == 0) goto L89
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            r3.LIZLLL(r0, r10, r5)
            r8.LIZJ = r10
        L69:
            java.lang.Class<X.1E5m> r0 = X.C2279871E5m.class
            r3.LIZLLL(r0, r8, r5)
            java.lang.Class<X.0uxi> r0 = X.InterfaceC1728110uxi.class
            r3.LIZLLL(r0, r8, r5)
            com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher r1 = new com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher
            r1.<init>(r4)
            androidx.activity.OnBackPressedDispatcher r0 = r4.getOnBackPressedDispatcher()
            androidx.lifecycle.LifecycleOwner r9 = (androidx.lifecycle.LifecycleOwner) r9
            r0.addCallback(r9, r1)
            java.lang.Class<com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher> r0 = com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher.class
            r3.LIZLLL(r0, r1, r5)
            r8.LIZLLL = r1
        L88:
            return
        L89:
            if (r1 == 0) goto L96
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            r3.LIZLLL(r0, r9, r5)
            r0 = r9
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            r8.LIZJ = r0
            goto L69
        L96:
            if (r2 == 0) goto L69
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            r3.LIZLLL(r0, r9, r5)
            r0 = r9
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            r8.LIZJ = r0
            goto L69
        La3:
            java.lang.Class<androidx.fragment.app.FragmentActivity> r0 = androidx.fragment.app.FragmentActivity.class
            X.0yaN r1 = r3.LIZLLL(r0, r4, r5)
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            r1.LIZ(r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r3.LIZLLL(r0, r4, r5)
            android.content.Context r1 = r4.getApplicationContext()
            java.lang.String r0 = "activity.applicationContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r3.LIZLLL(r0, r1, r6)
            android.app.Application r1 = r4.getApplication()
            java.lang.String r0 = "activity.application"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Class<android.app.Application> r0 = android.app.Application.class
            r3.LIZLLL(r0, r1, r5)
            goto L57
        Ld0:
            boolean r0 = r9 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto Le2
            r0 = r9
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            androidx.fragment.app.FragmentActivity r4 = r0.requireActivity()
            java.lang.String r0 = "if (owner is Fragment) {…on(\"bad owner\")\n        }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            goto L10
        Le2:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "bad owner"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2279871E5m.LJIIJ(androidx.lifecycle.ViewModelStoreOwner, androidx.lifecycle.LifecycleOwner):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(RipsUI<?, ?> ui, Class<?> cls, Class<?> cls2, InterfaceC2277001Dxf interfaceC2277001Dxf) {
        LifecycleOwner lifecycleOwnerProvideLifeCycleOwner$rips_release;
        if (ui instanceof InterfaceC2276871DxS) {
            C2279821E5h c2279821E5h = this.LIZ.LIZLLL;
            String strScopeName = ((InterfaceC2276871DxS) ui).scopeName();
            c2279821E5h.getClass();
            Intrinsics.checkNotNullParameter(ui, "ui");
            if (strScopeName == null || strScopeName.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scope_key_");
                sb.append(c2279821E5h.LIZ.incrementAndGet());
                strScopeName = StringBuilderCache.release(sb);
            }
            if (((LinkedHashMap) c2279821E5h.LIZLLL).get(strScopeName) == null) {
                c2279821E5h.LIZIZ.put(ui, strScopeName);
                Object obj = ((LinkedHashMap) c2279821E5h.LIZLLL).get(c2279821E5h.LJIIJJI(ui.getParent()));
                Intrinsics.checkNotNull(obj);
                final InterfaceC2279861E5l interfaceC2279861E5l = (InterfaceC2279861E5l) obj;
                Map<String, InterfaceC2279861E5l> map = c2279821E5h.LIZLLL;
                final Function1<Class<? extends RipsServiceLogic>, RipsServiceLogic> function1 = c2279821E5h.LJFF;
                map.put(strScopeName, new C2279941E5t(interfaceC2279861E5l, function1) { // from class: X.1E5j
                    public final InterfaceC2279861E5l LIZLLL;

                    @Override // X.C2279941E5t, X.InterfaceC2279861E5l
                    public final <T> T LJIIIIZZ(Class<T> clazz) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        T t2 = (T) super.LJIIIIZZ(clazz);
                        if (t2 == null) {
                            return (T) this.LIZLLL.LJIIIIZZ(clazz);
                        }
                        return t2;
                    }

                    @Override // X.C2279941E5t, X.InterfaceC2279861E5l
                    public final <T> T getService(Class<T> clazz) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        T t2 = (T) super.LJIIIIZZ(clazz);
                        if (t2 == null) {
                            return (T) this.LIZLLL.getService(clazz);
                        }
                        return t2;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(function1);
                        Intrinsics.checkNotNullParameter(interfaceC2279861E5l, "upperScope");
                        Intrinsics.checkNotNullParameter(function1, "provider");
                        this.LIZLLL = interfaceC2279861E5l;
                    }

                    @Override // X.C2279941E5t, X.InterfaceC2279861E5l
                    public final <T> T LIZ(Class<T> clazz, String str) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        return (T) this.LIZLLL.LIZ(clazz, str);
                    }

                    @Override // X.C2279941E5t, X.InterfaceC2279861E5l
                    public final <T> T get(Class<T> clazz, String str) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        return (T) this.LIZLLL.get(clazz, str);
                    }

                    @Override // X.C2279941E5t, X.InterfaceC1866910yZa
                    public final <T> void LJII(Class<T> clazz, String str, Function0<? extends T> t2) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        this.LIZLLL.LJII(clazz, str, t2);
                    }

                    @Override // X.C2279941E5t, X.InterfaceC1866910yZa
                    public final InterfaceC1867400yaN LIZLLL(Class clazz, Object t2, String str) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        return this.LIZLLL.LIZLLL(clazz, t2, str);
                    }
                });
            } else {
                throw new ScopeNameConflictException(ui);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C2279881E5n(ui, cls, cls2, interfaceC2277001Dxf));
        NestedRipsUI<?, ?> parent = ui.getParent();
        if ((parent == null || (lifecycleOwnerProvideLifeCycleOwner$rips_release = parent.provideLifeCycleOwner$rips_release(ui)) == null) && (lifecycleOwnerProvideLifeCycleOwner$rips_release = this.LIZJ) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
        }
        ui.setLifecycleOwner(lifecycleOwnerProvideLifeCycleOwner$rips_release);
        ((ArrayList) this.LJ).add(ui);
        ui.onCreate();
    }

    @Override // X.InterfaceC1728110uxi
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void LJFF(InterfaceC2277001Dxf viewInstaller, T uiProvider, Class<T> uiClazz, Class<L> logicClazz, Class<S> stateClazz) {
        Intrinsics.checkNotNullParameter(viewInstaller, "viewInstaller");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        LJIIIZ(uiProvider, logicClazz, stateClazz, viewInstaller);
    }

    @Override // X.InterfaceC1728110uxi
    public final void bindInternal(RipsUI uiProvider, final int i, Class uiClazz, Class logicClazz, Class stateClazz) {
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        final RipsCore ripsCore = this.LIZ;
        LJIIIZ(uiProvider, logicClazz, stateClazz, new InterfaceC2277001Dxf(i, ripsCore) { // from class: X.0umA
            public final int LIZ;
            public final RipsCore LIZIZ;

            @Override // X.InterfaceC2277001Dxf
            public final void LIZIZ(RipsUI<?, ?> ripsUI) {
                Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
                C19527011Ld c19527011Ld = this.LIZIZ.LJIILJJIL;
                String strValueOf = String.valueOf(Reflection.getOrCreateKotlinClass(ripsUI.getClass()).getSimpleName());
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (ripsUI.needDoFirstFrameOpt()) {
                    ripsUI.onViewCreatedOpt(ripsUI.getMyView());
                } else {
                    ripsUI.onViewCreated(ripsUI.getMyView());
                }
                c19527011Ld.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_ui_on_view_created_duration_detail", strValueOf);
            }

            {
                Intrinsics.checkNotNullParameter(ripsCore, "ripsCore");
                this.LIZ = i;
                this.LIZIZ = ripsCore;
            }

            @Override // X.InterfaceC2277001Dxf
            public final void LIZ(View target, RipsUI<?, ?> ripsUI) {
                ViewParent viewParent;
                Object next;
                RipsUI ripsUI2;
                View myView;
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
                C2279821E5h c2279821E5h = this.LIZIZ.LIZLLL;
                c2279821E5h.getClass();
                String strLJIIJJI = c2279821E5h.LJIIJJI(ripsUI);
                Iterator it = ((LinkedHashMap) c2279821E5h.LIZIZ).entrySet().iterator();
                while (true) {
                    viewParent = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Map.Entry) next).getValue(), strLJIIJJI)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    ripsUI2 = (RipsUI) entry.getKey();
                } else {
                    ripsUI2 = null;
                }
                if (Intrinsics.areEqual(ripsUI2, ripsUI)) {
                    myView = this.LIZIZ.LIZ;
                    if (myView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    }
                } else if ((ripsUI2 == null || (myView = ripsUI2.getMyView()) == null) && (myView = this.LIZIZ.LIZ) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, this.LIZ);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                    if (parent instanceof ViewGroup) {
                        viewParent = parent;
                    }
                    ViewGroup viewGroup = (ViewGroup) viewParent;
                    if (viewGroup != null) {
                        int iIndexOfChild = viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if (layoutParams != null) {
                            viewGroup.addView(target, iIndexOfChild, layoutParams);
                        } else {
                            viewGroup.addView(target, iIndexOfChild);
                        }
                    }
                    View view = this.LIZIZ.LIZ;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    }
                    ripsUI.setRootView(view);
                    ripsUI.setMyView(target);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ripsUI's stub view is null, it's ");
                sb.append(ripsUI);
                sb.append(", id = ");
                sb.append(this.LIZ);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        });
    }
}
