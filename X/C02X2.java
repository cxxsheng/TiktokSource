package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02X2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02X2 implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C02X1(this.a);
    }

    public C02X2(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
