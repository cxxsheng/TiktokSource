package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02WK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02WK implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C02WJ(this.a);
    }

    public C02WK(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
