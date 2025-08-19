package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.ILynxSearchStackList;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.XSearchStackList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Edp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2290181Edp extends AbstractC2288941Ebp {
    public final XSearchStackList LIZJ;
    public ILynxSearchStackList.HorizontalStyle LIZLLL;
    public InterfaceC2290161Edn LJ;
    public int LJFF;
    public InterfaceC2290271Edy LJI;
    public InterfaceC2290241Edv LJII;
    public InterfaceC2290261Edx LJIIIIZZ;
    public boolean LJIIIZ;
    public InterfaceC2290251Edw LJIIJ;
    public final boolean LJIIJJI;
    public InterfaceC2290201Edr LJIIL;
    public C617840O5b LJIILIIL;
    public boolean LJIILJJIL;
    public View.OnAttachStateChangeListener LJIILL;
    public InterfaceC2290171Edo LJIILLIIL;

    public C2290181Edp(XSearchStackList xSearchStackList) {
        Intrinsics.checkNotNullParameter(xSearchStackList, "xSearchStackList");
        this.LIZJ = xSearchStackList;
        this.LJFF = -1;
        this.LJIIIZ = true;
        this.LJIIJJI = true;
    }

    public final void LIZ(boolean z) {
        this.LJIILJJIL = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachStateChangeListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("Xsearch-list-stack", StringBuilderCache.release(sb));
        if (z) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.LJIILL;
            if (onAttachStateChangeListener != null) {
                onAttachStateChangeListener.onViewAttachedToWindow(this.LIZJ.getView());
                return;
            }
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener2 = this.LJIILL;
        if (onAttachStateChangeListener2 == null) {
            return;
        }
        onAttachStateChangeListener2.onViewDetachedFromWindow(this.LIZJ.getView());
    }

    public final void LIZIZ(ILynxSearchStackList.ScrollAnchorInfo scrollAnchorInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollAnchorInfoChangeListener(");
        sb.append(scrollAnchorInfo);
        sb.append(')');
        C1181120gjT.LIZ("Xsearch-list-stack", StringBuilderCache.release(sb));
        InterfaceC2290171Edo interfaceC2290171Edo = this.LJIILLIIL;
        if (interfaceC2290171Edo != null) {
            interfaceC2290171Edo.LIZJ(scrollAnchorInfo);
        }
    }
}
