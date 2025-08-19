package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0xPM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822130xPM implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C1822140xPN(this.a);
    }

    public C1822130xPM(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
