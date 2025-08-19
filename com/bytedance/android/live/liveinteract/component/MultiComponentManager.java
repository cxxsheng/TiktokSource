package com.bytedance.android.live.liveinteract.component;

import X.AbstractC268500AXl;
import X.C09RM;
import X.C09RO;
import X.C09S7;
import X.C09SD;
import X.C09SR;
import X.C09SX;
import X.C09SZ;
import X.C09T4;
import X.C09T6;
import X.C09TG;
import X.C09TK;
import X.C09TO;
import X.C09TS;
import X.C09UI;
import X.C0A2B;
import X.C0A2W;
import X.C0A51;
import X.C0A90;
import X.C0AEM;
import X.C0C8G;
import X.C0C9Z;
import X.C183P;
import X.C183Q;
import X.C21125317ey;
import X.C21139717hI;
import X.C21194417q7;
import X.C21206617s5;
import X.C2415609Rv;
import X.C2416409Sd;
import X.C2416809Sh;
import X.C2419009Td;
import X.C2587109yE;
import X.C264340AHl;
import X.C268510AXm;
import X.C268580AXt;
import X.C273620AhB;
import X.C668970Q5s;
import X.InterfaceC1429805bx;
import X.InterfaceC268520AXn;
import X.InterfaceC292650BSi;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkPanelService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiComponentManager implements InterfaceC1429805bx, ByteXGenericLifecycleObserver {
    public static final Lazy<MultiComponentManager> e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS301S0000000_5.get$arr$(579));
    public LifecycleRegistry a;
    public final ConcurrentHashMap<Class<? extends InterfaceC268520AXn>, AbstractC268500AXl<? extends InterfaceC268520AXn>> b = new ConcurrentHashMap<>();
    public final CompositeDisposable c = new CompositeDisposable();
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            return null;
        }
        return lifecycleRegistry;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(":onDestroy: ");
        ALogger.d("MultiComponentManager", StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(":onCreate: ");
        ALogger.d("MultiComponentManager", StringBuilderCache.release(sb));
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            lifecycleRegistry = null;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(":onPause: ");
        ALogger.d("MultiComponentManager", StringBuilderCache.release(sb));
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            lifecycleRegistry = null;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(":onResume: ");
        ALogger.d("MultiComponentManager", StringBuilderCache.release(sb));
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            lifecycleRegistry = null;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(":onStart: ");
        ALogger.d("MultiComponentManager", StringBuilderCache.release(sb));
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            lifecycleRegistry = null;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(":onStop: ");
        ALogger.d("MultiComponentManager", StringBuilderCache.release(sb));
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            lifecycleRegistry = null;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final void LJ() {
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleRegistry");
            lifecycleRegistry = null;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        for (AbstractC268500AXl<? extends InterfaceC268520AXn> abstractC268500AXl : this.b.values()) {
            Intrinsics.checkNotNullExpressionValue(abstractC268500AXl, "next(...)");
            AbstractC268500AXl<? extends InterfaceC268520AXn> abstractC268500AXl2 = abstractC268500AXl;
            LifecycleObserver lifecycleObserver = abstractC268500AXl2.LIZIZ;
            if (lifecycleObserver != null) {
                abstractC268500AXl2.LIZ.getLifecycle().removeObserver(lifecycleObserver);
            }
            abstractC268500AXl2.LIZIZ = null;
        }
        this.b.clear();
        this.c.clear();
    }

    public final <T extends InterfaceC268520AXn> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.d) {
            ALogger.w("MultiComponentManager", "component manager has not init.");
        }
        AbstractC268500AXl<? extends InterfaceC268520AXn> abstractC268500AXl = this.b.get(clazz);
        if (abstractC268500AXl != null) {
            if (abstractC268500AXl.LIZIZ == null) {
                T t3 = (T) abstractC268500AXl.LIZ();
                abstractC268500AXl.LIZIZ = t3;
                if (t3 != null) {
                    abstractC268500AXl.LIZ.getLifecycle().addObserver(t3);
                }
            }
            t2 = abstractC268500AXl.LIZIZ;
        } else {
            t2 = null;
        }
        if (!(t2 instanceof InterfaceC268520AXn)) {
            return null;
        }
        return t2;
    }

    public final void LIZLLL(Context context) {
        C268510AXm c268510AXm;
        if (C273620AhB.LIZ.getValue().booleanValue() && context != null) {
            AbstractC268500AXl<? extends InterfaceC268520AXn> abstractC268500AXl = this.b.get(C0C8G.class);
            Context context2 = null;
            if ((abstractC268500AXl instanceof C268510AXm) && (c268510AXm = (C268510AXm) abstractC268500AXl) != null) {
                context2 = c268510AXm.LIZJ;
            }
            if (this.d && Intrinsics.areEqual(context, context2)) {
                ALogger.i("MultiComponentManager", "release call");
                LJ();
                this.d = false;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release call do nothing, mInit=");
            sb.append(this.d);
            sb.append(" releaseContext=");
            sb.append(context);
            sb.append(" contextInit=");
            sb.append(context2);
            ALogger.w("MultiComponentManager", StringBuilderCache.release(sb));
            return;
        }
        LJ();
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, Context context, DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C273620AhB.LIZ.getValue().booleanValue() && this.d) {
            ALogger.i("MultiComponentManager", "release before init");
            LJ();
            this.d = false;
        }
        Pair pairLIZ = C183P.LIZ(AFLambdaS301S0000000_5.get$arr$(580));
        C0C9Z c0c9z = (C0C9Z) pairLIZ.getFirst();
        C183Q.LIZ("ComponentGlobalDataContext", c0c9z);
        c0c9z.b = dataCenter;
        this.c.add((Disposable) pairLIZ.getSecond());
        this.a = new LifecycleRegistry(this);
        lifecycleOwner.getLifecycle().addObserver(this);
        this.b.put(InterfaceC292650BSi.class, new AbstractC268500AXl<InterfaceC292650BSi>(this) { // from class: X.0AXo
            @Override // X.AbstractC268500AXl
            public final InterfaceC268520AXn LIZ() {
                return new LinkPanelService();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
            }
        });
        if (!C668970Q5s.LJJJ()) {
            this.b.put(C0C8G.class, new C268510AXm(context, this));
        }
        if (z) {
            LIZ(C0C8G.class);
        }
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C0AEM.LJ.LIZIZ();
            C21125317ey.LJ.LIZIZ();
            C09SZ.LJ.LIZIZ();
            C09SR.LJ.LIZIZ();
            C09S7.LJ.LIZIZ();
            C09TK.LJ.LIZIZ();
            C21206617s5.LJ.LIZIZ();
            C2419009Td.LJ.LIZIZ();
            C0A2W.LJ.LIZIZ();
            C2416809Sh.LJ.LIZIZ();
            C21194417q7.LJ.LIZIZ();
            C2587109yE.LJ.LIZIZ();
            C09UI.LJ.LIZIZ();
            C09SX.LJ.LIZIZ();
            C09TG.LJ.LIZIZ();
            C09RM.LJ.LIZIZ();
            C268580AXt.LJ.LIZIZ();
            C09T6.LJ.LIZIZ();
            C09TS.LJ.LIZIZ();
            C09SD.LJ.LIZIZ();
            C09TO.LJ.LIZIZ();
            C21139717hI.LJ.LIZIZ();
            C2416409Sd.LJ.LIZIZ();
            C09T4.LJ.LIZIZ();
            C264340AHl.LJ.LIZIZ();
            C0A51.LJ.LIZIZ();
            C09RO.LJ.LIZIZ();
            C0A2B.LJ.LIZIZ();
            C2415609Rv.LJ.LIZIZ();
        }
        C0A90.LJ.LIZIZ();
        this.d = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init complete ");
        sb.append(context);
        ALogger.i("MultiComponentManager", StringBuilderCache.release(sb));
    }
}
