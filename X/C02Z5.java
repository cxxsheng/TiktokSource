package X;

import com.bytedance.android.annie.param.GsonList;
import com.bytedance.android.annie.param.UtilsKt;
import com.google.gson.JsonElement;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Z5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Z5 implements Iterator<Object>, KMappedMarker {
    public final Iterator<JsonElement> a;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        JsonElement next = this.a.next();
        if (next != null) {
            return UtilsKt.LJI(next);
        }
        return null;
    }

    public C02Z5(GsonList gsonList) {
        Iterator<JsonElement> it = gsonList.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "delegate.iterator()");
        this.a = it;
    }
}
