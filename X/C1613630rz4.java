package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1613630rz4<T> extends AbstractC1612520rxH<T> {
    public final InterfaceC1613660rz7 LIZ;
    public boolean LIZIZ;

    @Override // X.AbstractC1612520rxH
    public void LIZ(T t2) {
    }

    @Override // X.AbstractC1612520rxH
    public void LIZIZ() {
        this.LIZIZ = false;
        ViewGroup container = this.LIZ.getContainer();
        if (container != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            container.setVisibility(8);
        }
        this.LIZ.onUnload();
    }

    public void LIZJ() {
        ViewGroup container = this.LIZ.getContainer();
        if (container != null) {
            this.LIZ.LIZ();
            container.setVisibility(8);
            if (container.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            }
            this.LIZIZ = false;
        }
    }

    public C1613630rz4(C1612170rwi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }
}
