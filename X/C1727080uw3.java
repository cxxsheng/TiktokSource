package X;

import androidx.lifecycle.ViewModel;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727080uw3 extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Map<String, Object> a = new LinkedHashMap();
    public final Map<Type, Object> b = new ConcurrentHashMap();

    public final Object Yk1(Type key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((ConcurrentHashMap) this.b).get(key);
    }

    public final void al1(String key, Object instance) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a.put(key, instance);
    }

    public final void Zk1(Object instance, Type key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(instance, "instance");
        ((ConcurrentHashMap) this.b).put(key, instance);
    }
}
