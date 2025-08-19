package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WIT implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WIS(this.a);
    }

    public C0WIT(RecyclerView recyclerView) {
        this.a = recyclerView;
    }
}
