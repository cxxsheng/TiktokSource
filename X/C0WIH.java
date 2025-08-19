package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WIH implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WIG(this.a);
    }

    public C0WIH(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
