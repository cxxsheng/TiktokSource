package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21117117de<OWNER extends BaseMVIDataStore<?>, T> implements InterfaceC21118217dp<OWNER, T>, ReadOnlyProperty {
    public String a = "unknown";
    public final BaseMVIDataStore<?> b;
    public final boolean c;

    public final T LIZ() {
        T t2 = (T) ((ConcurrentHashMap) this.b.d).get(this);
        if (!this.c || (!Intrinsics.areEqual(t2, C21109517cQ.LIZ) && t2 != null)) {
            if (Intrinsics.areEqual(t2, C21109517cQ.LIZ)) {
                return null;
            }
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("value of property [");
        sb.append(this.a);
        sb.append("] is not set.");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        return LIZ();
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty kProperty, Object obj2) {
        Map<Object, Object> map = this.b.d;
        if (obj2 == null) {
            obj2 = C21109517cQ.LIZ;
        }
        ((ConcurrentHashMap) map).put(this, obj2);
    }

    public C21117117de(BaseMVIDataStore<?> baseMVIDataStore, T t2, boolean z) {
        this.b = baseMVIDataStore;
        this.c = z;
        ((ConcurrentHashMap) baseMVIDataStore.d).put(this, t2 == null ? (T) C21109517cQ.LIZ : t2);
    }
}
