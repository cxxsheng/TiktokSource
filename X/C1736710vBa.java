package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736710vBa extends ExViewStub implements InterfaceC1725340utF<C1735980vAP> {
    public final LifecycleOwner a;
    public FrameLayout b;
    public C2310271FOk c;
    public C1736730vBc d;
    public InterfaceC569380MEr e;
    public final String f;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d17c3;
    }

    @Override // X.InterfaceC1725340utF
    public final String getTag() {
        return this.f;
    }

    @Override // X.InterfaceC1725340utF
    public final void stop() {
        InterfaceC21407218jL interfaceC21407218jL;
        C2310271FOk c2310271FOk = this.c;
        if (c2310271FOk != null && (interfaceC21407218jL = c2310271FOk.LIZJ) != null) {
            interfaceC21407218jL.stop();
        }
    }

    @Override // X.InterfaceC1725340utF
    public final boolean LIZIZ(InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source instanceof C1735980vAP;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.video_view);
        if (this.a != null) {
            Context context = parentView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.c = new C2310271FOk(context, this.a);
        }
        Context context2 = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.d = new C1736730vBc(context2);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        InterfaceC21407218jL interfaceC21407218jL;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        C1736730vBc c1736730vBc = this.d;
        if (c1736730vBc != null && (frameLayout = this.b) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c1736730vBc.c);
            c1736730vBc.b = frameLayout;
        }
        C2310271FOk c2310271FOk = this.c;
        if (c2310271FOk != null) {
            FrameLayout frameLayout2 = this.b;
            InterfaceC21407218jL interfaceC21407218jL2 = c2310271FOk.LIZJ;
            if (interfaceC21407218jL2 != null) {
                interfaceC21407218jL2.LIZJ(frameLayout2);
            }
        }
        C2310271FOk c2310271FOk2 = this.c;
        if (c2310271FOk2 != null && (interfaceC21407218jL = c2310271FOk2.LIZJ) != null) {
            interfaceC21407218jL.release();
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        FrameLayout frameLayout;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C2310271FOk c2310271FOk = this.c;
        if (c2310271FOk != null) {
            FrameLayout frameLayout2 = this.b;
            InterfaceC21407218jL interfaceC21407218jL = c2310271FOk.LIZJ;
            if (interfaceC21407218jL != null) {
                interfaceC21407218jL.LIZ(frameLayout2);
            }
        }
        C1736730vBc c1736730vBc = this.d;
        if (c1736730vBc != null && (frameLayout = this.b) != null) {
            LottieAnimationView lottieAnimationView = c1736730vBc.c;
            if (lottieAnimationView != null) {
                parent = lottieAnimationView.getParent();
            } else {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (!Intrinsics.areEqual(viewGroup, frameLayout)) {
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1736730vBc.c);
                }
                if (frameLayout.indexOfChild(c1736730vBc.c) == -1) {
                    frameLayout.addView(c1736730vBc.c);
                } else {
                    return;
                }
            }
            c1736730vBc.b = frameLayout;
        }
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public C1736710vBa(LifecycleOwner lifecycleOwner, ViewStub viewStub) {
        super(viewStub);
        this.a = lifecycleOwner;
        this.f = "DEmoji";
    }

    @Override // X.InterfaceC1725340utF
    public final void LIZ(InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        C1735980vAP t2 = (C1735980vAP) interfaceC1725230ut4;
        Intrinsics.checkNotNullParameter(t2, "t");
        tryInflate();
        C2310271FOk c2310271FOk = this.c;
        if (c2310271FOk != null) {
            FrameLayout frameLayout = this.b;
            InterfaceC21407218jL interfaceC21407218jL = c2310271FOk.LIZJ;
            if (interfaceC21407218jL != null) {
                interfaceC21407218jL.LIZ(frameLayout);
            }
        }
        C2310271FOk c2310271FOk2 = this.c;
        if (c2310271FOk2 != null) {
            c2310271FOk2.LIZIZ(this.b, t2.LIZ);
        }
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}
