package X;

import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.datasource.DataSource;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0z2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885010z2m<T> implements Supplier<DataSource<T>> {
    public final List<Supplier<DataSource<T>>> LIZ;
    public final boolean LIZIZ;

    @Override // com.facebook.common.internal.Supplier
    public final Object get() {
        return new C1885030z2o(this);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("list", this.LIZ);
        return stringHelper.toString();
    }

    public C1885010z2m(List list) {
        Preconditions.checkArgument(!((ArrayList) list).isEmpty(), "List of suppliers is empty!");
        this.LIZ = list;
        this.LIZIZ = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1885010z2m)) {
            return false;
        }
        return Objects.equal(this.LIZ, ((C1885010z2m) obj).LIZ);
    }
}
