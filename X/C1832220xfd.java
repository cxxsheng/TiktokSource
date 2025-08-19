package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832220xfd {
    public static final Unit LIZJ = Unit.INSTANCE;
    public final ConcurrentHashMap<Object, Object> LIZ = new ConcurrentHashMap<>();
    public final Map<Object, List<AbstractC1832210xfc<? extends Object>>> LIZIZ = new LinkedHashMap();

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1832220xfd() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SharedData_<init>_handler");
    }

    public final String LIZLLL() {
        Object obj = this.LIZ.get("source");
        if (obj == null || !(obj instanceof String)) {
            return "base";
        }
        return (String) obj;
    }

    public final Boolean LIZ(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.LIZ.get(key);
        if (obj == null || !(obj instanceof Boolean)) {
            return null;
        }
        return (Boolean) obj;
    }

    public final Integer LIZJ(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.LIZ.get(key);
        if (obj == null || !(obj instanceof Integer)) {
            return null;
        }
        return (Integer) obj;
    }

    public final String LJ(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.LIZ.get(key);
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public final int LIZIZ(Object key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.LIZ.get(key);
        if (obj != null && (obj instanceof Integer)) {
            return ((Number) obj).intValue();
        }
        return i;
    }

    public final void LJII(Object key, AbstractC1832210xfc<? extends Object> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(key);
        if (list != null) {
            list.remove(observer);
        }
    }

    public final void LJI(Object key, Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Object, Object> concurrentHashMap = this.LIZ;
        if (obj == null) {
            obj2 = LIZJ;
        } else {
            obj2 = obj;
        }
        concurrentHashMap.put(key, obj2);
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(key);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC1832210xfc) it.next()).LIZ(obj);
            }
        }
    }

    public final void LJFF(Object key, AbstractC1832210xfc<? extends Object> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        List<AbstractC1832210xfc<? extends Object>> arrayList = (List) ((LinkedHashMap) this.LIZIZ).get(key);
        if (arrayList != null) {
            if (arrayList.contains(observer)) {
                return;
            }
        } else {
            arrayList = new ArrayList<>();
            this.LIZIZ.put(key, arrayList);
        }
        arrayList.add(observer);
        if (this.LIZ.containsKey(key) && observer.LIZ) {
            Object obj = this.LIZ.get(key);
            if (obj == LIZJ) {
                observer.LIZ(null);
            } else {
                observer.LIZ(obj);
            }
        }
    }
}
