package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C644502Wq implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C644402Wp(this.a);
    }

    public C644502Wq(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
