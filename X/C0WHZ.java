package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHZ implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WHY(this.a);
    }

    public C0WHZ(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
