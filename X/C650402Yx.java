package X;

import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650402Yx implements Iterator<Object>, KMappedMarker {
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
            return C650302Yw.LIZ(next);
        }
        return null;
    }

    public C650402Yx(JsbGsonList jsbGsonList) {
        Iterator<JsonElement> it = jsbGsonList.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        this.a = it;
    }
}
