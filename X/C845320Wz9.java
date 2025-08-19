package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845320Wz9 implements InterfaceC845550WzW {
    public final View LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final DuxTextView LJ;

    @Override // X.InterfaceC845510WzS
    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC845510WzS
    public final boolean LJFF() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC845510WzS
    public final boolean LJIIJJI() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC845510WzS
    public final View getRootView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC845520WzT
    public final DuxTextView getTitleView() {
        return this.LJ;
    }

    public C845320Wz9(View rootView, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.oqm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
