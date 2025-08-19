package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C640802Vf implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C640902Vg(this.a);
    }

    public C640802Vf(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
