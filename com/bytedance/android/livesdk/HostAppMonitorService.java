package com.bytedance.android.livesdk;

import X.C1269040j1H;
import X.InterfaceC1269100j1N;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.HostAppMonitorService;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class HostAppMonitorService {
    public static final Lazy<HostAppMonitorService> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS312S0000000_15.get$arr$(124));
    public final ArrayList<InterfaceC1269100j1N> LIZ = new ArrayList<>();
    public C1269040j1H LIZIZ;
    public boolean LIZJ;

    public final boolean getCurrentIsBackground() {
        return this.LIZJ;
    }

    public final void LIZIZ(InterfaceC1269100j1N listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.remove(listener);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0j1H] */
    public final void LIZ(InterfaceC1269100j1N listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ == null) {
            this.LIZIZ = new InterfaceC1269100j1N() { // from class: X.0j1H
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivityDestroyed(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivityPaused(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivityResumed(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivityStarted(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivityStopped(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivityCreated(activity, bundle);
                    }
                }

                @Override // X.InterfaceC1269100j1N
                public final void LJ(boolean z, boolean z2) {
                    if (z2) {
                        this.a.getClass();
                    }
                    HostAppMonitorService hostAppMonitorService = this.a;
                    hostAppMonitorService.LIZJ = z;
                    Iterator<InterfaceC1269100j1N> it = hostAppMonitorService.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LJ(z, z2);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                    Iterator<InterfaceC1269100j1N> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onActivitySaveInstanceState(activity, outState);
                    }
                }
            };
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            if (iMiddlewareHostApp != null) {
                iMiddlewareHostApp.registerLiveLifeCycleListener(this.LIZIZ);
            }
        }
        if (!this.LIZ.contains(listener)) {
            this.LIZ.add(listener);
        }
    }
}
