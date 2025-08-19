package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395040FUd implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C395030FUc(this.a);
    }

    public C395040FUd(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
