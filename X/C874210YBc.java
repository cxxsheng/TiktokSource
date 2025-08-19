package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;

/* renamed from: X.0YBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C874210YBc extends ScrollStateObserver {
    public final InterfaceC874230YBe j;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public String LJIIL() {
        return "SearchVideoCellAutoPlayHelper";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final boolean LJIILL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return this.j.V1();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILJJIL() {
        return this.j.LLLLIIL();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        this.j.pause();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIIJZLJL() {
        this.j.pause();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        InterfaceC874230YBe interfaceC874230YBe = this.j;
        if (interfaceC874230YBe == null) {
            return null;
        }
        return interfaceC874230YBe.LLLLIIL();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final boolean LJIILLIIL() {
        if (this.c && this.j.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJJII() {
        this.c = true;
        this.j.play();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        View viewLLLLIIL = this.j.LLLLIIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLLLLIIL, iArr);
        int i = iArr[0];
        rect.set(i, iArr[1], viewLLLLIIL.getWidth() + i, iArr[1] + viewLLLLIIL.getHeight());
        return rect;
    }

    public C874210YBc(InterfaceC874230YBe interfaceC874230YBe) {
        this.j = interfaceC874230YBe;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJIJJLI(int i) {
        this.c = true;
        this.j.play();
    }
}
