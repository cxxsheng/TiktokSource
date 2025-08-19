package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825000WHv implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C824990WHu(this.a);
    }

    public C825000WHv(MeasureLinearLayout measureLinearLayout) {
        this.a = measureLinearLayout;
    }
}
