package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C644102Wm implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C644002Wl(this.a);
    }

    public C644102Wm(C1371290lgC c1371290lgC) {
        this.a = c1371290lgC;
    }
}
