package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchFlowLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0Ge3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424560Ge3 implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C424530Ge0(this.a);
    }

    public C424560Ge3(InspireSearchFlowLayout inspireSearchFlowLayout) {
        this.a = inspireSearchFlowLayout;
    }
}
