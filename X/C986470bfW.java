package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0bfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986470bfW implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C986450bfU(this.a);
    }

    public C986470bfW(RecyclerView recyclerView) {
        this.a = recyclerView;
    }
}
