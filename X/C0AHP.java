package X;

import com.bytedance.revenue.platform.api.core.model.ModelMetaOrJvmClass;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHP<T> implements ModelMetaOrJvmClass<T> {
    public final Class<T> LIZ;

    @Override // com.bytedance.revenue.platform.api.core.model.ModelMetaOrJvmClass
    public final Class<T> getType() {
        return this.LIZ;
    }

    public C0AHP(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }
}
