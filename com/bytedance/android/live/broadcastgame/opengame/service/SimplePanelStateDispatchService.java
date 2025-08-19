package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1428370nAG;
import X.C1465310o7q;
import X.C1466700oA5;
import X.C1466720oA7;
import X.C1466730oA8;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466620o9x;
import X.InterfaceC1466690oA4;
import X.InterfaceC1466740oA9;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SimplePanelStateDispatchService implements InterfaceC1466690oA4, InterfaceC1466620o9x, InterfaceC1466590o9u {
    public final /* synthetic */ C1428370nAG a;
    public final PluginContext b;
    public final List<InterfaceC1466740oA9> c;
    public final Lazy d;
    public final C1466730oA8 e;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466620o9x
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCancel() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCreate() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelFromLockScreen() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelInternalDestroy() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    public final C1466720oA7 LIZ() {
        return (C1466720oA7) this.d.getValue();
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
        C1465310o7q.LJFF("SimplePanelStateDispatchService", "turn to hide");
        C1466720oA7 c1466720oA7LIZ = LIZ();
        c1466720oA7LIZ.LIZ(C1466700oA5.LIZ(c1466720oA7LIZ.LIZ, false, false, 2));
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
        C1465310o7q.LJFF("SimplePanelStateDispatchService", "register lifecycle observer");
        Context context = this.b.getContext();
        if ((context instanceof AppCompatActivity) && context != null) {
            ((ComponentActivity) context).getLifecycle().addObserver(this.e);
        }
        C1466700oA5 c1466700oA5 = LIZ().LIZ;
        c1466700oA5.LIZ = false;
        c1466700oA5.LIZIZ = true;
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        C1465310o7q.LJFF("SimplePanelStateDispatchService", "unregister lifecycle observer");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1466740oA9) it.next()).LIZJ();
        }
        Context context = this.b.getContext();
        if ((context instanceof AppCompatActivity) && context != null) {
            ((ComponentActivity) context).getLifecycle().removeObserver(this.e);
        }
        this.a.LIZIZ();
        ((ArrayList) this.c).clear();
        C1466700oA5 c1466700oA5 = LIZ().LIZ;
        c1466700oA5.LIZ = false;
        c1466700oA5.LIZIZ = true;
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
        C1465310o7q.LJFF("SimplePanelStateDispatchService", "turn to show");
        C1466720oA7 c1466720oA7LIZ = LIZ();
        c1466720oA7LIZ.LIZ(C1466700oA5.LIZ(c1466720oA7LIZ.LIZ, true, false, 2));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0oA8] */
    public SimplePanelStateDispatchService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = new C1428370nAG();
        this.b = pluginContext;
        this.c = new ArrayList();
        this.d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 403));
        this.e = new ByteXGenericLifecycleObserver() { // from class: X.0oA8
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                C1466720oA7 c1466720oA7LIZ = this.a.LIZ();
                C1466700oA5 c1466700oA5LIZ = C1466700oA5.LIZ(c1466720oA7LIZ.LIZ, false, true, 1);
                Iterator it = ((ArrayList) c1466720oA7LIZ.LIZLLL.c).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1466740oA9) it.next()).onEnterForeground();
                }
                c1466720oA7LIZ.LIZ(c1466700oA5LIZ);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                C1466720oA7 c1466720oA7LIZ = this.a.LIZ();
                C1466700oA5 c1466700oA5LIZ = C1466700oA5.LIZ(c1466720oA7LIZ.LIZ, false, false, 1);
                Iterator it = ((ArrayList) c1466720oA7LIZ.LIZLLL.c).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1466740oA9) it.next()).onEnterBackground();
                }
                c1466720oA7LIZ.LIZ(c1466700oA5LIZ);
            }
        };
    }
}
