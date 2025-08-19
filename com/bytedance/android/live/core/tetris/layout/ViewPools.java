package com.bytedance.android.live.core.tetris.layout;

import X.C955890asC;
import X.C955900asD;
import X.InterfaceC955940asH;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ViewPools implements ByteXGenericLifecycleObserver {
    public static final ViewPools INSTANCE = new ViewPools();
    public static final Map<AppCompatActivity, IViewPool> a = new LinkedHashMap();
    public static C955890asC b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void forceRelease() {
        C955890asC c955890asC = b;
        if (c955890asC != null) {
            b = null;
            c955890asC.LIZJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        C955890asC c955890asC = b;
        if ((c955890asC instanceof C955890asC) && c955890asC != null) {
            Context context = c955890asC.a;
            if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            forceRelease();
        }
    }

    @JvmStatic
    public static final IViewPool obtainUniversalViewPool(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C955890asC c955890asC = b;
        if (c955890asC != null) {
            return c955890asC;
        }
        C955890asC c955890asC2 = new C955890asC(activity);
        b = c955890asC2;
        activity.getLifecycle().addObserver(INSTANCE);
        return c955890asC2;
    }

    @JvmStatic
    public static final IViewPool obtainViewPool(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (TetrisOptABHelper.INSTANCE.enablePreload()) {
            C955890asC c955890asC = b;
            if (c955890asC != null) {
                return c955890asC;
            }
            C955890asC c955890asC2 = new C955890asC(activity);
            b = c955890asC2;
            activity.getLifecycle().addObserver(INSTANCE);
            return c955890asC2;
        }
        Map<AppCompatActivity, IViewPool> map = a;
        if (map.containsKey(activity)) {
            Object obj = ((LinkedHashMap) map).get(activity);
            Intrinsics.checkNotNull(obj);
            return (IViewPool) obj;
        }
        C955900asD c955900asD = new C955900asD(activity);
        map.put(activity, c955900asD);
        InterfaceC955940asH interfaceC955940asH = new InterfaceC955940asH() { // from class: X.0asG
            @Override // X.InterfaceC955940asH
            public final void LIZ(AppCompatActivity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Map<AppCompatActivity, IViewPool> map2 = ViewPools.a;
                if (map2.containsKey(activity2)) {
                    map2.remove(activity2);
                }
            }
        };
        if (c955900asD.e) {
            return c955900asD;
        }
        c955900asD.g = interfaceC955940asH;
        c955900asD.e = true;
        c955900asD.a.getLifecycle().addObserver(c955900asD);
        return c955900asD;
    }
}
