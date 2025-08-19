package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825110WIg implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C825100WIf(this.a);
    }

    public C825110WIg(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
