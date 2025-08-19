package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Axf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C283840Axf<Type> {
    public final LifecycleOwner LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<String, List<Type>> LIZJ;
    public final ReentrantLock LIZLLL;

    public C283840Axf(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        this.LIZ = lifecycleOwner;
        String simpleName = C283840Axf.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.LIZIZ = simpleName;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ReentrantLock();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver(this) { // from class: X.0AxP
                public final /* synthetic */ C283840Axf<Object> a;

                {
                    this.a = this;
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (source != this.a.LIZ) {
                        return;
                    }
                    if (C276400Alf.LIZ[event.ordinal()] == 1) {
                        this.a.LIZJ.clear();
                        C283950Axq c283950Axq = C283950Axq.LIZIZ;
                        TypeIntrinsics.asMutableMap(C283950Axq.LIZIZ.LIZ).remove(source);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onStateChanged event name:");
                        sb.append(event.name());
                        StringBuilderCache.release(sb);
                    }
                }
            });
        }
    }

    public final Type LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZLLL.lock();
        List<Type> list = this.LIZJ.get(key);
        Type type = null;
        if (list != null && (!list.isEmpty())) {
            Type typeRemove = list.remove(0);
            if (typeRemove != null) {
                type = typeRemove;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCache ---> key:");
            sb.append(key);
            sb.append(", cacheObject:");
            sb.append(type);
            StringBuilderCache.release(sb);
        }
        this.LIZLLL.unlock();
        return type;
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZLLL.lock();
        List<Type> list = this.LIZJ.get(key);
        if (obj != null) {
            if (list != null) {
                list.add(obj);
            } else {
                this.LIZJ.put(key, CollectionsKt__CollectionsKt.mutableListOf(obj));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addCacheByKey list is empty!---> key:");
                sb.append(key);
                sb.append(", component:");
                sb.append(obj);
                StringBuilderCache.release(sb);
            }
            this.LIZLLL.unlock();
        }
    }
}
