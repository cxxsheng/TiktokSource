package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0SOQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SOQ implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0SOP(this.a);
    }

    public C0SOQ(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
