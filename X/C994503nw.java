package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.03nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C994503nw implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C994603nx(this.a);
    }

    public C994503nw(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
