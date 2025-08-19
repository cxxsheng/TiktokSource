package X;

import com.bytedance.android.live.core.tetris.layer.core.element.tetris.RecyclableTetrisElement;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.187O, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C187O implements C06LW {
    public static volatile C187O LIZLLL;
    public final ConcurrentHashMap<Class, C187Q> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class, WeakReference<C187Q>> LIZIZ = new ConcurrentHashMap<>();
    public final boolean LIZJ = C210025170q.LIZ.getValue().LIZIZ();

    public static C187O LIZJ() {
        if (LIZLLL == null) {
            synchronized (C187O.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C187O();
                }
            }
        }
        return LIZLLL;
    }

    public final void LIZIZ() {
        if (this.LIZJ) {
            Iterator<Map.Entry<Class, WeakReference<C187Q>>> it = this.LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                C187Q c187q = it.next().getValue().get();
                if (c187q != null) {
                    c187q.clearAfterDestroyed();
                }
            }
            this.LIZIZ.clear();
        } else {
            Iterator<Map.Entry<Class, C187Q>> it2 = this.LIZ.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().clearAfterDestroyed();
            }
            this.LIZ.clear();
        }
        ((HashMap) RecyclableTetrisElement.f5745t).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082 A[RETURN] */
    @Override // X.C06LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends X.C187Q> T LIZ(java.lang.Class<T> r7) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r6 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "pro12"
            java.lang.String r3 = "c.b.a.l.co.tet.wid.liv234"
            boolean r0 = r6.LIZJ
            r1 = 0
            if (r0 == 0) goto L6c
            java.util.concurrent.ConcurrentHashMap<java.lang.Class, java.lang.ref.WeakReference<X.187Q>> r0 = r6.LIZIZ
            java.lang.Object r0 = r0.get(r7)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L6a
            java.lang.Object r2 = r0.get()
            X.187Q r2 = (X.C187Q) r2
        L1b:
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = X.InterfaceC1698006e7.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L61
            if (r2 == 0) goto L42
            boolean r0 = r2.isAlive()
            if (r0 != 0) goto L3e
            boolean r0 = r2 instanceof com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            if (r0 == 0) goto L42
            r0 = r2
            com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget r0 = (com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget) r0
            boolean r0 = r0.isPreload()
            if (r0 == 0) goto L42
        L3e:
            r2.clearAfterDestroyed()
            r2 = r1
        L42:
            boolean r0 = r2 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L80
            r1 = r2
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
            boolean r0 = r0 instanceof androidx.lifecycle.LifecycleRegistry
            if (r0 == 0) goto L80
            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
            androidx.lifecycle.LifecycleRegistry r0 = (androidx.lifecycle.LifecycleRegistry) r0
            int r0 = r0.getObserverCount()
            if (r0 <= 0) goto L75
            r2.clearAfterDestroyed()
            goto L83
        L61:
            if (r2 == 0) goto L42
            boolean r0 = r2.isAlive()
            if (r0 == 0) goto L42
            goto L3e
        L6a:
            r2 = r1
            goto L1b
        L6c:
            java.util.concurrent.ConcurrentHashMap<java.lang.Class, X.187Q> r0 = r6.LIZ
            java.lang.Object r2 = r0.get(r7)
            X.187Q r2 = (X.C187Q) r2
            goto L1b
        L75:
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
            androidx.lifecycle.LifecycleRegistry r1 = (androidx.lifecycle.LifecycleRegistry) r1
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.INITIALIZED
            r1.markState(r0)
        L80:
            if (r2 == 0) goto L83
            return r2
        L83:
            java.lang.Object r2 = r7.newInstance()     // Catch: java.lang.InstantiationException -> La1 java.lang.IllegalAccessException -> Lad
            X.187Q r2 = (X.C187Q) r2     // Catch: java.lang.InstantiationException -> La1 java.lang.IllegalAccessException -> Lad
            r2.setRecyclable()     // Catch: java.lang.InstantiationException -> La1 java.lang.IllegalAccessException -> Lad
            boolean r0 = r6.LIZJ
            if (r0 == 0) goto L9b
            java.util.concurrent.ConcurrentHashMap<java.lang.Class, java.lang.ref.WeakReference<X.187Q>> r1 = r6.LIZIZ
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.put(r7, r0)
            return r2
        L9b:
            java.util.concurrent.ConcurrentHashMap<java.lang.Class, X.187Q> r0 = r6.LIZ
            r0.put(r7, r2)
            return r2
        La1:
            r1 = move-exception
            java.lang.String r0 = "java/lang/InstantiationException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
        Lad:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalAccessException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C187O.LIZ(java.lang.Class):X.187Q");
    }
}
