package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824800WHb implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C824790WHa(this.a);
    }

    public C824800WHb(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
