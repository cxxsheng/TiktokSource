package X;

import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC995980bur implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LynxViewModel a;
    public final /* synthetic */ LynxComponentView b;
    public final /* synthetic */ boolean c;

    public RunnableC995980bur(LynxViewModel lynxViewModel, LynxComponentView lynxComponentView, boolean z) {
        this.a = lynxViewModel;
        this.b = lynxComponentView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseComponentView.Type type;
        BaseComponentView.Type type2;
        C0UPP heightInfo;
        if (!Intrinsics.areEqual(this.a, this.b.getTempModel())) {
            return;
        }
        if (this.c) {
            C0UPP heightInfo2 = this.b.getHeightInfo();
            if (heightInfo2 != null) {
                type2 = heightInfo2.LIZIZ;
            } else {
                type2 = null;
            }
            if (type2 == BaseComponentView.Type.CACHE && (heightInfo = this.b.getHeightInfo()) != null && heightInfo.LIZJ == this.b.getHeight() && this.b.getHeight() != this.b.getContentHeight()) {
                LynxComponentView lynxComponentView = this.b;
                TimonTransmit.android_view_View_post(lynxComponentView, new RunnableC995980bur(lynxComponentView.getTempModel(), lynxComponentView, false));
                return;
            }
        }
        LynxComponentView lynxComponentView2 = this.b;
        lynxComponentView2.H = true;
        if (lynxComponentView2.LJIIJJI()) {
            C0UPP heightInfo3 = lynxComponentView2.getHeightInfo();
            if (heightInfo3 != null) {
                type = heightInfo3.LIZIZ;
            } else {
                type = null;
            }
            if (type == BaseComponentView.Type.CACHE) {
                if (lynxComponentView2.s != null) {
                    lynxComponentView2.s = null;
                    if (lynxComponentView2.getContentHeight() != lynxComponentView2.getMeasuredHeight()) {
                        TimonTransmit.android_view_View_post(lynxComponentView2, new RunnableC996160bv9(lynxComponentView2));
                    }
                }
                lynxComponentView2.requestLayout();
            }
        }
        final LynxComponentView lynxComponentView3 = this.b;
        if (lynxComponentView3.E) {
            lynxComponentView3.F = true;
            final LynxViewModel lynxViewModel = this.a;
            TimonTransmit.android_view_View_post(lynxComponentView3, new Runnable() { // from class: X.0bvC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (Intrinsics.areEqual(lynxViewModel, lynxComponentView3.getTempModel())) {
                        LynxComponentView lynxComponentView4 = lynxComponentView3;
                        if (lynxComponentView4.F) {
                            lynxComponentView4.LJJJI();
                        }
                    }
                }
            });
            this.b.E = false;
        }
    }
}
