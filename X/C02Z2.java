package X;

import com.bytedance.android.live.browser.GsonList;
import com.bytedance.android.live.browser.UtilsKt;
import com.google.gson.JsonElement;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Z2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Z2 implements Iterator<Object>, KMappedMarker {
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
            return UtilsKt.LIZIZ(next);
        }
        return null;
    }

    public C02Z2(GsonList gsonList) {
        Iterator<JsonElement> it = gsonList.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        this.a = it;
    }
}
