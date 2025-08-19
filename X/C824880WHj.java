package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824880WHj implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C824870WHi(this.a);
    }

    public C824880WHj(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
