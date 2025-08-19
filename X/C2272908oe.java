package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.08oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2272908oe implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C2273008of(this.a);
    }

    public C2272908oe(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
