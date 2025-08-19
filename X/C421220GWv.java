package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.WrapFlowLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0GWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421220GWv implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C421160GWp(this.a);
    }

    public C421220GWv(WrapFlowLayout wrapFlowLayout) {
        this.a = wrapFlowLayout;
    }
}
