package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WIV implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WIU(this.a);
    }

    public C0WIV(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
