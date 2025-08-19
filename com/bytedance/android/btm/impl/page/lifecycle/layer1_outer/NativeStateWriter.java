package com.bytedance.android.btm.impl.page.lifecycle.layer1_outer;

import X.C1F0A;
import X.C438700H2b;
import android.os.SystemClock;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS137S1000000_50;

/* loaded from: classes47.dex */
public final class NativeStateWriter {
    public static void LIZIZ(Object obj) {
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            pageInfoStackLJIIIIZZ.setNativeState(BtmPageLifecycle.State.CREATED);
            LIZ("onCreated", obj);
        }
        C1F0A c1f0aLJFF = BtmPageRecorder.LJFF(obj);
        if (c1f0aLJFF != null) {
            c1f0aLJFF.LIZIZ = BtmPageLifecycle.State.CREATED;
        }
    }

    public static void LIZJ(Object obj) {
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            pageInfoStackLJIIIIZZ.setNativeState(BtmPageLifecycle.State.DESTROYED);
            LIZ("onDestroyed", obj);
        }
        if (obj != null) {
            BtmPageRecorder.LJ.remove(new C438700H2b(obj));
        }
    }

    public static void LIZLLL(Object obj) {
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            pageInfoStackLJIIIIZZ.setNativeState(BtmPageLifecycle.State.PAUSED);
            LIZ("onPaused", obj);
        }
        C1F0A c1f0aLJFF = BtmPageRecorder.LJFF(obj);
        if (c1f0aLJFF != null) {
            c1f0aLJFF.LIZIZ = BtmPageLifecycle.State.PAUSED;
            c1f0aLJFF.LIZ = 0L;
        }
    }

    public static void LJ(Object obj) {
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            pageInfoStackLJIIIIZZ.setNativeState(BtmPageLifecycle.State.RESUMED);
            LIZ("onResumed", obj);
        }
        C1F0A c1f0aLJFF = BtmPageRecorder.LJFF(obj);
        if (c1f0aLJFF != null) {
            c1f0aLJFF.LIZIZ = BtmPageLifecycle.State.RESUMED;
            c1f0aLJFF.LIZ = SystemClock.elapsedRealtime();
        }
    }

    public static void LIZ(String str, Object obj) {
        String canonicalName = obj.getClass().getCanonicalName();
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeStateWriter_");
        sb.append(str);
        aLogger.btmLayer1(StringBuilderCache.release(sb), false, new ALambdaS137S1000000_50(canonicalName, 29));
    }
}
