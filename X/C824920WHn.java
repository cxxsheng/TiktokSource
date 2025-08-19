package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824920WHn implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C824910WHm(this.a);
    }

    public C824920WHn(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
