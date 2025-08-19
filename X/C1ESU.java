package X;

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ESU, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ESU extends BaseWordSelector implements InterfaceC1207880hQd {
    public final TextView LJIJJ;
    public final CopyOnWriteArrayList<InterfaceC1207960hQl> LJIJJLI;

    @Override // X.InterfaceC1207880hQd
    public final boolean LIZJ() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1207880hQd
    public final void LJFF() {
        LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final Layout LJIIL() {
        return this.LJIJJ.getLayout();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final CharSequence LJIILIIL() {
        CharSequence text = this.LJIJJ.getText();
        if (text == null) {
            return "";
        }
        return text;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        Iterator<InterfaceC1207960hQl> it = this.LJIJJLI.iterator();
        while (it.hasNext()) {
            it.next().LIZ(false, false, this.LJIJJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final void LJIILL() {
        Iterator<InterfaceC1207960hQl> it = this.LJIJJLI.iterator();
        while (it.hasNext()) {
            it.next().LIZ(true, false, this.LJIJJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final void LJIILLIIL() {
        Iterator<InterfaceC1207960hQl> it = this.LJIJJLI.iterator();
        while (it.hasNext()) {
            it.next().LIZ(false, true, this.LJIJJ);
        }
    }

    @Override // X.InterfaceC1207880hQd
    public final Pair<Integer, Integer> getSelectedPosition() {
        if (!this.LJIILJJIL) {
            return null;
        }
        return new Pair<>(Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL));
    }

    @Override // X.InterfaceC1207880hQd
    public final void LIZLLL(C1207890hQe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJJLI.add(listener);
    }

    @Override // X.InterfaceC1207880hQd
    public final void LJ(C1207900hQf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIILLIIL).remove(listener);
    }

    @Override // X.InterfaceC1207880hQd
    public final void LJII(C1207900hQf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIILLIIL).add(listener);
    }

    @Override // X.InterfaceC1207880hQd
    public final void LJIIIIZZ(InterfaceC1207960hQl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJJLI.remove(listener);
    }

    @Override // X.InterfaceC1207880hQd
    public final void LIZ(C1207910hQg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2285751ESc c2285751ESc = this.LJIIZILJ;
        c2285751ESc.getClass();
        ((ArrayList) c2285751ESc.LIZIZ).add(listener);
    }

    @Override // X.InterfaceC1207880hQd
    public final void LJIIIZ(C1207910hQg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2285751ESc c2285751ESc = this.LJIIZILJ;
        c2285751ESc.getClass();
        ((ArrayList) c2285751ESc.LIZIZ).remove(listener);
    }

    @Override // X.InterfaceC1207880hQd
    public final void LIZIZ(int i) {
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                this.LJIIZILJ.LIZ = false;
                return;
            }
            return;
        }
        C2285751ESc c2285751ESc = this.LJIIZILJ;
        if (!LJJ(LJIIL(), this.LJIIL) && !LJJ(LJIIL(), this.LJIILIIL)) {
            z = false;
        }
        if (!c2285751ESc.LIZ) {
            return;
        }
        c2285751ESc.LIZ = false;
        Iterator it = ((ArrayList) c2285751ESc.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2285771ESe) it.next()).LIZIZ(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ESU(TextView textView, C1919870zx0 c1919870zx0) {
        super(textView, c1919870zx0);
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LJIJJ = textView;
        this.LJIJJLI = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC1207880hQd
    public final void LJI(int i, int i2) {
        this.LJIIL = i;
        this.LJIILIIL = i2;
        LJIJJ();
        LJIJ();
        this.LJIILJJIL = true;
        Iterator<InterfaceC1207960hQl> it = this.LJIJJLI.iterator();
        while (it.hasNext()) {
            it.next().LIZ(true, false, this.LJIJJ);
        }
    }

    public final boolean LJJ(Layout layout, int i) {
        if (layout == null || this.LJ == null) {
            return false;
        }
        this.LJIJJ.getGlobalVisibleRect(this.LJII);
        int lineForOffset = layout.getLineForOffset(i);
        int iLIZJ = this.LJI[1] + C1211050hVk.LIZJ(this.LJIJJ) + layout.getLineTop(lineForOffset);
        int iLIZJ2 = this.LJI[1] + C1211050hVk.LIZJ(this.LJIJJ) + layout.getLineBottom(lineForOffset);
        Rect rect = this.LJII;
        if (iLIZJ < rect.top || iLIZJ2 > rect.bottom || this.LJI[1] == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final void LJIL(int i, int i2, boolean z) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIJJ, this.LJI);
        int[] iArr = this.LJI;
        int iLIZ = C1211050hVk.LIZ(this.LJIJJ, i - iArr[0], i2 - iArr[1]);
        if (iLIZ < 0) {
            return;
        }
        if (z) {
            this.LJIIL = iLIZ;
        } else {
            this.LJIILIIL = iLIZ;
        }
        if (this.LJIIL > this.LJIILIIL) {
            C1ES7 c1es7 = this.LJIIIIZZ;
            if (c1es7 != null) {
                boolean z2 = !c1es7.f;
                c1es7.f = z2;
                if (!c1es7.d) {
                    c1es7.e = z2;
                }
                c1es7.invalidate();
            }
            C1ES7 c1es72 = this.LJIIJ;
            if (c1es72 != null) {
                boolean z3 = !c1es72.f;
                c1es72.f = z3;
                if (!c1es72.d) {
                    c1es72.e = z3;
                }
                c1es72.invalidate();
            }
            int i3 = this.LJIIL;
            this.LJIIL = this.LJIILIIL;
            this.LJIILIIL = i3;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.textview.component.selector.BaseWordSelector
    public final void LJIIZILJ(Layout layout, int i, C1ES7 c1es7, boolean z) {
        int lineEnd;
        int i2;
        float primaryHorizontal;
        if (this.LJ != null && c1es7 != null) {
            this.LJIJJ.getGlobalVisibleRect(this.LJII);
            int lineForOffset = layout.getLineForOffset(i);
            try {
                primaryHorizontal = layout.getPrimaryHorizontal(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.TextSelector", "refreshSelectCursorView", "java/lang/Exception", ProfileManager.VERSION);
                if (z) {
                    lineEnd = layout.getLineStart(lineForOffset);
                } else {
                    lineEnd = layout.getLineEnd(lineForOffset);
                }
                try {
                    primaryHorizontal = layout.getPrimaryHorizontal(lineEnd);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.TextSelector", "refreshSelectCursorView", "java/lang/Exception", ProfileManager.VERSION);
                    i2 = 0;
                }
            }
            i2 = (int) primaryHorizontal;
            int iLIZIZ = this.LJI[0] + C1211050hVk.LIZIZ(this.LJIJJ) + i2;
            int iLIZJ = this.LJI[1] + C1211050hVk.LIZJ(this.LJIJJ) + layout.getLineTop(lineForOffset);
            int iLIZJ2 = this.LJI[1] + C1211050hVk.LIZJ(this.LJIJJ) + layout.getLineBottom(lineForOffset);
            int lineBottom = layout.getLineBottom(lineForOffset) - layout.getLineTop(lineForOffset);
            Rect rect = this.LJII;
            if (iLIZJ >= rect.top && iLIZJ2 <= rect.bottom && this.LJI[1] != 0) {
                c1es7.setOutArea(false);
            } else {
                c1es7.setOutArea(true);
            }
            View view = this.LJ;
            c1es7.j = lineBottom;
            int i3 = c1es7.n;
            int i4 = iLIZIZ - i3;
            int i5 = (iLIZJ + lineBottom) - i3;
            if (c1es7.e) {
                i4 = (iLIZIZ - (c1es7.g * 2)) - i3;
            }
            try {
                if (c1es7.a.isShowing()) {
                    c1es7.invalidate();
                    c1es7.a.update(i4, i5, -1, -1);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1es7.a, view, 0, i4, i5);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.SelectCursorView", "showOrUpdate", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
    }
}
