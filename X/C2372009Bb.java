package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.09Bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2372009Bb implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C2371909Ba(this.a);
    }

    public C2372009Bb(ViewPager2 viewPager2) {
        this.a = viewPager2;
    }
}
