package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiDynamicView;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WIA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WIA implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0WI9(this.a);
    }

    public C0WIA(PoiCoiDynamicView poiCoiDynamicView) {
        this.a = poiCoiDynamicView;
    }
}
