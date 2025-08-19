package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0xZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828510xZe implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C1828500xZd(this.a);
    }

    public C1828510xZe(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
