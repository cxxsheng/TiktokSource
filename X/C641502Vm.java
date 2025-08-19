package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C641502Vm implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C641402Vl(this.a);
    }

    public C641502Vm(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
