package X;

import com.bytedance.android.gamecp.common.utils.GsonList;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.google.gson.JsonElement;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650602Yz implements Iterator<Object>, KMappedMarker {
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
            return UtilsKt.LIZLLL(next);
        }
        return null;
    }

    public C650602Yz(GsonList gsonList) {
        Iterator<JsonElement> it = gsonList.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        this.a = it;
    }
}
