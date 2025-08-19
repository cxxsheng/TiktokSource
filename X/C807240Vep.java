package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0Vep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807240Vep implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C807230Veo(this.a);
    }

    public C807240Vep(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
