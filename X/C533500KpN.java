package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533500KpN {
    public static final C958903iC LIZ;
    public static final C958903iC LIZIZ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.03iC] */
    static {
        int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        final Pair pair = TuplesKt.to(Integer.valueOf(effectiveConnectionType), Integer.valueOf(effectiveConnectionType));
        ?? r2 = new MutableLiveData<T>(pair) { // from class: X.03iC
            public final HashMap<String, WeakReference<Observer<?>>> a = new HashMap<>();

            @Override // androidx.lifecycle.LiveData
            public final void removeObservers(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                super.removeObservers(owner);
            }

            @Override // androidx.lifecycle.LiveData
            public final void removeObserver(Observer<? super T> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                super.removeObserver(observer);
                this.a.remove(observer.toString());
            }

            @Override // androidx.lifecycle.LiveData
            public final void observeForever(Observer<? super T> observer) throws Exception {
                boolean z;
                Intrinsics.checkNotNullParameter(observer, "observer");
                try {
                    super.observeForever(observer);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.man.mon29", "obsfor14", "java/lang/Exception", ProfileManager.VERSION);
                    HashMap<String, WeakReference<Observer<?>>> map = this.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<Map.Entry<String, WeakReference<Observer<?>>>> it = map.entrySet().iterator();
                    while (true) {
                        z = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry<String, WeakReference<Observer<?>>> next = it.next();
                        if (next.getValue().get() == null) {
                            linkedHashMap.put(next.getKey(), next.getValue());
                        }
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((Map.Entry) it2.next()).getKey());
                    }
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default != null && strJoinToString$default.length() != 0) {
                        z = false;
                    }
                    if (z) {
                        StringBuilder sb = new StringBuilder();
                        HashMap<String, WeakReference<Observer<?>>> map2 = this.a;
                        ArrayList arrayList2 = new ArrayList(map2.size());
                        Iterator<Map.Entry<String, WeakReference<Observer<?>>>> it3 = map2.entrySet().iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(it3.next().getKey());
                        }
                        sb.append(arrayList2);
                        sb.append(" (");
                        sb.append(hasObservers());
                        sb.append("). ");
                        sb.append(e.getMessage());
                        throw new Exception(sb.toString(), e);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strJoinToString$default);
                    sb2.append(" (");
                    sb2.append(hasObservers());
                    sb2.append(").");
                    sb2.append(e.getMessage());
                    throw new Exception(StringBuilderCache.release(sb2), e);
                }
            }

            @Override // androidx.lifecycle.LiveData
            public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                super.observe(owner, observer);
                this.a.put(observer.toString(), new WeakReference<>(observer));
            }
        };
        LIZ = r2;
        LIZIZ = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZ() {
        T value = LIZIZ.getValue();
        Intrinsics.checkNotNull(value);
        return ((Number) ((Pair) value).getSecond()).intValue();
    }
}
