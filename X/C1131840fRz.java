package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131840fRz extends AbstractC1130440fPj {
    public View c;

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.progress);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131840fRz(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
    }
}
