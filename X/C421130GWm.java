package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0GWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421130GWm implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C421140GWn(this.a);
    }

    public C421130GWm(WrapLineFlowLayout wrapLineFlowLayout) {
        this.a = wrapLineFlowLayout;
    }
}
