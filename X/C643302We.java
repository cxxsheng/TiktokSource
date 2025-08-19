package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C643302We implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C643202Wd(this.a);
    }

    public C643302We(ViewGroup viewGroup) {
        this.a = viewGroup;
    }
}
