package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHV implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WHU(this.a);
    }

    public C0WHV(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
