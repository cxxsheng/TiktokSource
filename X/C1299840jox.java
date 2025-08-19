package X;

import Y.AObjectS110S1100000_28;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live.msgcenter.interfaces.ReleaseScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0jox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299840jox implements InterfaceC2243881ClL {
    public final Map<String, C1299820jov> LIZ = new LinkedHashMap();
    public final Map<Integer, Observer<Object>> LIZIZ = new LinkedHashMap();

    @Override // X.InterfaceC2243881ClL
    public final Object getData(String str) {
        MutableLiveData<Object> mutableLiveData;
        C1299820jov c1299820jov = (C1299820jov) ((LinkedHashMap) this.LIZ).get(str);
        if (c1299820jov != null && (mutableLiveData = c1299820jov.LIZ) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC2243881ClL
    public final void LIZJ(ReleaseScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == ReleaseScene.EXIT_ROOM) {
            Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                if (!((C1299820jov) ((Map.Entry) it.next()).getValue()).LIZIZ) {
                    it.remove();
                }
            }
            return;
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    @Override // X.InterfaceC2243881ClL
    public final void LIZLLL(C2243901ClN subscriber, String str) {
        MutableLiveData<Object> mutableLiveData;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        androidx.lifecycle.Observer<? super Object> observer = (androidx.lifecycle.Observer) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(subscriber.hashCode()));
        if (observer != null) {
            C1299820jov c1299820jov = (C1299820jov) ((LinkedHashMap) this.LIZ).get(str);
            if (c1299820jov != null && (mutableLiveData = c1299820jov.LIZ) != null) {
                mutableLiveData.removeObserver(observer);
            }
            this.LIZIZ.remove(Integer.valueOf(subscriber.hashCode()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2243881ClL
    public final void LIZIZ(final C2243901ClN subscriber, String str) {
        T t2;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (str == null) {
            return;
        }
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C1299820jov c1299820jov = (C1299820jov) ((LinkedHashMap) this.LIZ).get(str);
            T t3 = 0;
            if (c1299820jov != null) {
                t2 = c1299820jov.LIZ;
            } else {
                t2 = 0;
            }
            objectRef.element = t2;
            if (t2 == 0) {
                LIZ(Boolean.FALSE, Unit.INSTANCE, str);
                C1299820jov c1299820jov2 = (C1299820jov) ((LinkedHashMap) this.LIZ).get(str);
                if (c1299820jov2 != null) {
                    t3 = c1299820jov2.LIZ;
                }
                objectRef.element = t3;
            }
            if (this.LIZIZ.containsKey(Integer.valueOf(subscriber.hashCode()))) {
                return;
            }
            final AObjectS110S1100000_28 aObjectS110S1100000_28 = new AObjectS110S1100000_28(subscriber, str, 3);
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0jou
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Object> mutableLiveData = objectRef.element;
                    if (mutableLiveData != null) {
                        mutableLiveData.observeForever(aObjectS110S1100000_28);
                    }
                    this.LIZIZ.put(Integer.valueOf(subscriber.hashCode()), aObjectS110S1100000_28);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.msg18.han1.dat54", "adlis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2243881ClL
    public final void LIZ(Boolean bool, final Object updateData, String dataName) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(dataName, "dataName");
        Intrinsics.checkNotNullParameter(updateData, "updateData");
        if (this.LIZ.containsKey(dataName)) {
            Object obj = ((LinkedHashMap) this.LIZ).get(dataName);
            Intrinsics.checkNotNull(obj);
            final C1299820jov c1299820jov = (C1299820jov) obj;
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0jow
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1299820jov.LIZ.setValue(updateData);
                }
            });
            return;
        }
        Map<String, C1299820jov> map = this.LIZ;
        MutableLiveData mutableLiveData = new MutableLiveData(updateData);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        map.put(dataName, new C1299820jov(mutableLiveData, zBooleanValue));
    }
}
