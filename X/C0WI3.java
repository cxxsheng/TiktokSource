package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WI3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WI3 implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WI2(this.a);
    }

    public C0WI3(RecyclerView recyclerView) {
        this.a = recyclerView;
    }
}
