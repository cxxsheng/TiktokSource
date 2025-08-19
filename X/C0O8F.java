package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0O8F, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8F implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0O8E(this.a);
    }

    public C0O8F(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
