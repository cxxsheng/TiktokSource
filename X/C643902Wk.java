package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C643902Wk implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C643802Wj(this.a);
    }

    public C643902Wk(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
