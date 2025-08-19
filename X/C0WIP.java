package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WIP implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WIO(this.a);
    }

    public C0WIP(RecyclerView recyclerView) {
        this.a = recyclerView;
    }
}
