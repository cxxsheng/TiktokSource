package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0Vqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814740Vqv implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C814710Vqs(this.a);
    }

    public C814740Vqv(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
