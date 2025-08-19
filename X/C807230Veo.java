package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0Veo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807230Veo implements Iterator<View>, KMappedMarker {
    public int a;
    public final /* synthetic */ ViewGroup b;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.getChildCount()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final View next() {
        ViewGroup viewGroup = this.b;
        int i = this.a;
        this.a = i + 1;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
    }

    public C807230Veo(ViewGroup viewGroup) {
        this.b = viewGroup;
    }
}
