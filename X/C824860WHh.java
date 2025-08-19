package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824860WHh implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C824850WHg(this.a);
    }

    public C824860WHh(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
