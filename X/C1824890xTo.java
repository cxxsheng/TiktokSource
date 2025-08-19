package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0xTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824890xTo implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C1824870xTm(this.a);
    }

    public C1824890xTo(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
