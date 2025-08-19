package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnAttachStateChangeListenerC866770Xse implements View.OnAttachStateChangeListener, InterfaceC872350Y3y<Aweme> {
    public final View a;
    public final InterfaceC866780Xsf b;
    public boolean c;

    @Override // X.InterfaceC872350Y3y
    public final void LJI(Aweme aweme) {
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.setAweme(data);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        C0Y9S c0y9s;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.b.getAweme();
        if (aweme != null) {
            String str = aweme.fp;
            if (aweme != null && aweme.isBrief && str != null) {
                C861320Xjr c861320XjrLIZ = C861310Xjq.LIZ(this.a.getContext());
                if (c861320XjrLIZ != null && (c0y9s = c861320XjrLIZ.a) != null) {
                    c0y9s.LIZJ(this.a, this, str);
                }
                this.c = true;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        C0Y9S c0y9s;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.c) {
            C861320Xjr c861320XjrLIZ = C861310Xjq.LIZ(this.a.getContext());
            if (c861320XjrLIZ != null && (c0y9s = c861320XjrLIZ.a) != null) {
                c0y9s.LIZIZ(this.a);
            }
            this.c = false;
        }
    }

    public ViewOnAttachStateChangeListenerC866770Xse(View itemView, InterfaceC866780Xsf awemeHandler) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(awemeHandler, "awemeHandler");
        this.a = itemView;
        this.b = awemeHandler;
    }
}
