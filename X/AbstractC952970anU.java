package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.0anU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC952970anU<F extends T, T> extends AbstractC952980anV<T> {
    public abstract void LIZJ(C952940anR c952940anR, Object obj);

    public abstract int LIZLLL();

    public void LJ(C952940anR c952940anR, F f) {
    }

    @Override // X.AbstractC952980anV
    public final C952940anR LIZ(ViewGroup viewGroup) {
        return new C952940anR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), LIZLLL(), viewGroup, false));
    }
}
