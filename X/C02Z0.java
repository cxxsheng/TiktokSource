package X;

import com.bytedance.android.gamecp.common.utils.GsonList;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Z0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Z0 implements ListIterator<Object>, KMappedMarker {
    public int a;
    public final /* synthetic */ GsonList b;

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
            return UtilsKt.LIZLLL(jsonElement);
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
            return UtilsKt.LIZLLL(jsonElement);
        }
        return null;
    }

    public C02Z0(GsonList gsonList, int i) {
        this.b = gsonList;
        this.a = i;
    }
}
