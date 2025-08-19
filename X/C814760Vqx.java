package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0Vqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814760Vqx implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C814730Vqu(this.a);
    }

    public C814760Vqx(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
