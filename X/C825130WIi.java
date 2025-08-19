package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825130WIi implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C825120WIh(this.a);
    }

    public C825130WIi(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
