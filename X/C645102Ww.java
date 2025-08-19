package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C645102Ww implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C645002Wv(this.a);
    }

    public C645102Ww(C1371290lgC c1371290lgC) {
        this.a = c1371290lgC;
    }
}
