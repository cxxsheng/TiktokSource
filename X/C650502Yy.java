package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonList;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650502Yy implements ListIterator<Object>, KMappedMarker {
    public int a;
    public final /* synthetic */ JsbGsonList b;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.a > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.a.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        JsonArray jsonArray = this.b.a;
        int i = this.a;
        this.a = i + 1;
        JsonElement jsonElement = jsonArray.get(i);
        if (jsonElement != null) {
            return C650302Yw.LIZ(jsonElement);
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        JsonArray jsonArray = this.b.a;
        int i = this.a - 1;
        this.a = i;
        JsonElement jsonElement = jsonArray.get(i);
        if (jsonElement != null) {
            return C650302Yw.LIZ(jsonElement);
        }
        return null;
    }

    public C650502Yy(JsbGsonList jsbGsonList, int i) {
        this.b = jsbGsonList;
        this.a = i;
    }
}
