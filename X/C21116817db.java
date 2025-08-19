package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21116817db<OWNER extends BaseMVIDataStore<?>, P> implements ReadOnlyProperty<OWNER, P> {
    public final P a;

    /* JADX WARN: Multi-variable type inference failed */
    public C21116817db(C21117117de c21117117de) {
        this.a = c21117117de;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        return this.a;
    }
}
