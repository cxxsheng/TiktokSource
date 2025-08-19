package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0S, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z0S extends ScrollStateObserver {
    public final View j;
    public final int[] k;
    public final Rect l;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        return "top_one";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILJJIL() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View view = this.j;
        if (view.isAttachedToWindow() && view.getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.k);
            Rect rect = this.l;
            int[] iArr = this.k;
            int i = iArr[0];
            rect.set(i, iArr[1], view.getWidth() + i, this.k[1] + view.getHeight());
        } else {
            this.l.set(0, 0, 0, 0);
        }
        return this.l;
    }

    public C0Z0S(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.j = targetView;
        this.k = new int[2];
        this.l = new Rect();
    }
}
