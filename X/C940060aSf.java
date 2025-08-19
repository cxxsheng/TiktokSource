package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.play.live.ILiveSDKProxyCacheEquals;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940060aSf {
    public final ConcurrentHashMap<Integer, WeakReference<?>> LIZ = new ConcurrentHashMap<>();
    public int LIZIZ = 100;

    public final <T> T LIZ(Object obj, Function0<? extends T> creator, Function1<? super T, Unit> updater) {
        Object obj2;
        ILiveSDKProxyCacheEquals iLiveSDKProxyCacheEquals;
        boolean z;
        InterfaceC940070aSg interfaceC940070aSg;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(updater, "updater");
        if (this.LIZ.size() > this.LIZIZ) {
            synchronized (this.LIZ) {
                int size = this.LIZ.size();
                int i = this.LIZIZ;
                if (size > i) {
                    this.LIZIZ = i + 50;
                    Iterator<Map.Entry<Integer, WeakReference<?>>> it = this.LIZ.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().get() == null) {
                            it.remove();
                        }
                    }
                }
            }
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        T tInvoke = null;
        try {
            WeakReference<?> weakReference = this.LIZ.get(Integer.valueOf(iIdentityHashCode));
            if (weakReference != null && (obj2 = weakReference.get()) != null) {
                if (obj2 instanceof ILiveSDKProxyCacheEquals) {
                    iLiveSDKProxyCacheEquals = (ILiveSDKProxyCacheEquals) obj2;
                } else {
                    iLiveSDKProxyCacheEquals = null;
                }
                boolean z2 = false;
                if (iLiveSDKProxyCacheEquals != null && !iLiveSDKProxyCacheEquals.liveProxyCacheEquals(obj)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!(!z)) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    if (obj2 instanceof InterfaceC940070aSg) {
                        interfaceC940070aSg = (InterfaceC940070aSg) obj2;
                    } else {
                        interfaceC940070aSg = null;
                    }
                    if (interfaceC940070aSg != null && !interfaceC940070aSg.liveProxyCacheEquals(obj)) {
                        z2 = true;
                    }
                    if (!(!z2)) {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        tInvoke = (Object) obj2;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ini.l.liv718", "cawra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (tInvoke == null) {
            tInvoke = creator.invoke();
            this.LIZ.put(Integer.valueOf(iIdentityHashCode), new WeakReference<>(tInvoke));
        }
        updater.invoke(tInvoke);
        return tInvoke;
    }
}
