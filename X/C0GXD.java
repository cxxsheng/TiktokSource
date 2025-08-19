package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.WrapFlowLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0GXD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXD implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C0GXC(this.a);
    }

    public C0GXD(WrapFlowLayout wrapFlowLayout) {
        this.a = wrapFlowLayout;
    }
}
