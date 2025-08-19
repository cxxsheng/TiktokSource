package X;

import Y.AObjectS110S1100000_28;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.msgcenter.interfaces.ReleaseScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0jp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299870jp0 implements InterfaceC2243871ClK {
    public final Map<String, C1299850joy> LIZ = new LinkedHashMap();
    public final Map<Integer, Observer<Object>> LIZIZ = new LinkedHashMap();

    @Override // X.InterfaceC2243871ClK
    public final Object getData(String str) {
        MutableLiveData<Object> mutableLiveData;
        C1299850joy c1299850joy = (C1299850joy) ((LinkedHashMap) this.LIZ).get(str);
        if (c1299850joy != null && (mutableLiveData = c1299850joy.LIZ) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC2243871ClK
    public final void LIZIZ(ReleaseScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == ReleaseScene.EXIT_ROOM) {
            Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                if (!((C1299850joy) ((Map.Entry) it.next()).getValue()).LIZIZ) {
                    it.remove();
                }
            }
            return;
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    @Override // X.InterfaceC2243871ClK
    public final void LIZLLL(C2243891ClM subscriber, String str) {
        MutableLiveData<Object> mutableLiveData;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        androidx.lifecycle.Observer<? super Object> observer = (androidx.lifecycle.Observer) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(subscriber.hashCode()));
        if (observer != null) {
            C1299850joy c1299850joy = (C1299850joy) ((LinkedHashMap) this.LIZ).get(str);
            if (c1299850joy != null && (mutableLiveData = c1299850joy.LIZ) != null) {
                mutableLiveData.removeObserver(observer);
            }
            this.LIZIZ.remove(Integer.valueOf(subscriber.hashCode()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2243871ClK
    public final void LIZJ(final C2243891ClM subscriber, String str) {
        T t2;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (str == null) {
            return;
        }
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C1299850joy c1299850joy = (C1299850joy) ((LinkedHashMap) this.LIZ).get(str);
            T t3 = 0;
            if (c1299850joy != null) {
                t2 = c1299850joy.LIZ;
            } else {
                t2 = 0;
            }
            objectRef.element = t2;
            if (t2 == 0) {
                LIZ(Boolean.FALSE, Unit.INSTANCE, str);
                C1299850joy c1299850joy2 = (C1299850joy) ((LinkedHashMap) this.LIZ).get(str);
                if (c1299850joy2 != null) {
                    t3 = c1299850joy2.LIZ;
                }
                objectRef.element = t3;
            }
            if (this.LIZIZ.containsKey(Integer.valueOf(subscriber.hashCode()))) {
                return;
            }
            final AObjectS110S1100000_28 aObjectS110S1100000_28 = new AObjectS110S1100000_28(subscriber, str, 2);
            Runnable runnable = new Runnable() { // from class: X.0jp1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Object> mutableLiveData = objectRef.element;
                    if (mutableLiveData != null) {
                        mutableLiveData.observeForever(aObjectS110S1100000_28);
                    }
                    this.LIZIZ.put(Integer.valueOf(subscriber.hashCode()), aObjectS110S1100000_28);
                }
            };
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                runnable.run();
            } else {
                C952350amU.LIZIZ().post(runnable);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.msg18.han1.dat54", "adlis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2243871ClK
    public final void LIZ(Boolean bool, final Object updateData, String dataName) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(dataName, "dataName");
        Intrinsics.checkNotNullParameter(updateData, "updateData");
        if (this.LIZ.containsKey(dataName)) {
            Object obj = ((LinkedHashMap) this.LIZ).get(dataName);
            Intrinsics.checkNotNull(obj);
            final C1299850joy c1299850joy = (C1299850joy) obj;
            Runnable runnable = new Runnable() { // from class: X.0joz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1299850joy.LIZ.setValue(updateData);
                }
            };
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                runnable.run();
                return;
            } else {
                C952350amU.LIZIZ().post(runnable);
                return;
            }
        }
        Map<String, C1299850joy> map = this.LIZ;
        MutableLiveData mutableLiveData = new MutableLiveData(updateData);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        map.put(dataName, new C1299850joy(mutableLiveData, zBooleanValue));
    }
}
