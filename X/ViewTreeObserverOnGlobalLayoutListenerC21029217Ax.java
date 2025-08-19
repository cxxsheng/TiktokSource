package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.feedview.entrance.PkFeedEntrance;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC21029217Ax implements C0ZMN, ViewTreeObserver.OnGlobalLayoutListener {
    public final C21029117Aw a;
    public final boolean b;
    public IRoom c;
    public IRenderView d;
    public C0ZN8 e;
    public C17CX f;
    public ViewGroup g;
    public C1919800zwt h;
    public PkFeedEntrance i;

    public final ViewGroup LIZIZ() {
        ViewParent parent;
        IRenderView iRenderView = this.d;
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) parent;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroupLIZIZ = LIZIZ();
        if (viewGroupLIZIZ != null && (viewTreeObserver = viewGroupLIZIZ.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
        }
        int i = C100P.LIZ[this.i.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            LIZJ(this.f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0104, code lost:
    
        if (r0.get(0) == null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C17CX r7) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC21029217Ax.LIZJ(X.17CX):void");
    }

    public ViewTreeObserverOnGlobalLayoutListenerC21029217Ax(C21029117Aw frame, boolean z) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.a = frame;
        this.b = z;
        this.i = PkFeedEntrance.FullCard;
    }

    @Override // X.C0ZMN
    public final void LIZ(int i, int i2, int i3, int i4) {
        View selfView;
        IRenderView iRenderView = this.d;
        if (iRenderView != null && (selfView = iRenderView.getSelfView()) != null) {
            int left = selfView.getLeft();
            int top = selfView.getTop();
            int width = selfView.getWidth();
            int height = selfView.getHeight();
            C1919800zwt c1919800zwt = this.h;
            if (c1919800zwt != null && c1919800zwt.LIZ == left && c1919800zwt.LIZIZ == top && c1919800zwt.LIZJ == width && c1919800zwt.LIZLLL == height) {
                return;
            }
            LIZJ(this.f);
            this.h = new C1919800zwt(left, top, width, height);
        }
    }
}
