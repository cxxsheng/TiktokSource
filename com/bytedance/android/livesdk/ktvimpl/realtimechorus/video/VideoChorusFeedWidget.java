package com.bytedance.android.livesdk.ktvimpl.realtimechorus.video;

import X.C07ED;
import X.C0C61;
import X.C0CDU;
import X.C0CER;
import X.C0PBI;
import X.C0PCZ;
import X.C0PTH;
import X.C1621630sBy;
import X.C183P;
import X.C183Q;
import X.C645130PCa;
import X.C645140PCb;
import X.C648300POf;
import X.C648310POg;
import X.C648340POj;
import X.C648350POk;
import X.C648400POp;
import X.C648420POr;
import X.InterfaceC1429805bx;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC314270CDm;
import X.InterfaceC669620Q8f;
import Y.AObserverS245S0100000_15;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class VideoChorusFeedWidget implements InterfaceC669620Q8f, C0CDU, InterfaceC1429805bx, InterfaceC314270CDm {
    public C648310POg a;
    public C648420POr b;
    public C0PTH c;
    public final CompositeDisposable d = new CompositeDisposable();
    public final LifecycleRegistry e = new LifecycleRegistry(this);
    public VideoChorusPlayerProxy f;

    @Override // X.C0CDU
    public final C0CER LLLLLJLJLL() {
        return null;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.e;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC669620Q8f
    public final void LJ() {
        ViewGroup viewGroup;
        this.e.setCurrentState(Lifecycle.State.STARTED);
        C648310POg c648310POg = this.a;
        if (c648310POg != null && (viewGroup = c648310POg.LJI) != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // X.InterfaceC669620Q8f
    public final void unload() {
        this.e.setCurrentState(Lifecycle.State.DESTROYED);
        C648420POr c648420POr = this.b;
        if (c648420POr != null) {
            c648420POr.LIZIZ();
        }
        this.d.clear();
        C0PTH c0pth = this.c;
        if (c0pth != null) {
            c0pth.LIZIZ();
        }
    }

    @Override // X.InterfaceC669620Q8f
    public final void LIZ() {
        ViewGroup viewGroup;
        String str;
        String str2;
        this.e.setCurrentState(Lifecycle.State.RESUMED);
        C648420POr c648420POr = this.b;
        if (c648420POr != null) {
            C648310POg c648310POg = this.a;
            String str3 = null;
            if (c648310POg != null) {
                str = c648310POg.LIZIZ;
                str3 = c648310POg.LIZJ;
                str2 = c648310POg.LJFF;
                if (str2 == null) {
                }
                c648420POr.LIZJ(str, str3, str2, true);
            } else {
                str = null;
            }
            str2 = "";
            c648420POr.LIZJ(str, str3, str2, true);
        }
        C648310POg c648310POg2 = this.a;
        if (c648310POg2 != null && (viewGroup = c648310POg2.LJI) != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // X.InterfaceC669620Q8f
    public final void LIZLLL() {
        final ViewGroup viewGroup;
        C648310POg c648310POg;
        final ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) {
            C648310POg c648310POg2 = this.a;
            ViewParent parent = null;
            if (c648310POg2 != null && (viewGroup3 = c648310POg2.LJI) != null) {
                parent = viewGroup3.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && (c648310POg = this.a) != null && (viewGroup2 = c648310POg.LJI) != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.03p0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(Math.min((int) ((viewGroup.getHeight() * 9.0f) / 16.0f), viewGroup.getWidth()), -2);
                        layoutParams.startToStart = 0;
                        layoutParams.endToEnd = 0;
                        layoutParams.topToTop = 0;
                        layoutParams.bottomToBottom = 0;
                        layoutParams.horizontalBias = 0.5f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                    }
                });
            }
        }
    }

    public final void LJFF(C645140PCb c645140PCb) {
        C0PTH c0pth;
        if (c645140PCb != null && ArraysKt___ArraysKt.contains(new Integer[]{3, 1, 2}, Integer.valueOf(c645140PCb.LIZ)) && (c0pth = this.c) != null) {
            String str = c645140PCb.LIZJ;
            long j = c645140PCb.LIZIZ;
            C645130PCa c645130PCa = c645140PCb.LIZLLL;
            c0pth.LJFF(new C648400POp(c645130PCa.LJ, str, c645130PCa.LIZLLL, j, c645130PCa.LIZ));
        }
    }

    @Override // X.InterfaceC669620Q8f
    public final void LIZIZ(C648310POg params) {
        InterfaceC1702406ep<C0PCZ> interfaceC1702406epZk1;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (PadConfigUtils.LIZJ() && (viewGroup = params.LJIIIIZZ) != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c4c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
        this.e.setCurrentState(Lifecycle.State.STARTED);
        Pair pairLIZ = C183P.LIZ(AFLambdaS312S0000000_15.get$arr$(195));
        C648350POk c648350POk = (C648350POk) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        InterfaceC1702306eo<Boolean> interfaceC1702306eoAl1 = c648350POk.al1();
        Boolean bool = Boolean.TRUE;
        interfaceC1702306eoAl1.LIZLLL(bool);
        ((InterfaceC1702506eq) c648350POk.c.LIZ(c648350POk, C648350POk.g[1])).LIZLLL(this);
        C183Q.LIZ("VideoChorusFeedDataContext", c648350POk);
        this.d.add(disposable);
        VideoChorusPlayerProxy videoChorusPlayerProxy = new VideoChorusPlayerProxy(params.LIZIZ, null);
        this.f = videoChorusPlayerProxy;
        C0PBI c0pbi = new C0PBI(videoChorusPlayerProxy, null);
        Pair pairLIZ2 = C183P.LIZ(VideoChorusFeedWidget$initKtvJsbDataContext$pair$1.INSTANCE);
        C648340POj c648340POj = (C648340POj) pairLIZ2.getFirst();
        c648340POj.Zk1().LIZLLL(bool);
        ((InterfaceC1702506eq) c648340POj.c.LIZ(c648340POj, C648340POj.e[1])).LIZLLL(c0pbi);
        C183Q.LIZ("KtvJsbFeedDataContext", c648340POj);
        this.d.add((Disposable) pairLIZ2.getSecond());
        C648350POk.f.getClass();
        C648350POk c648350POkLIZ = C648300POf.LIZ();
        if (c648350POkLIZ != null && (interfaceC1702406epZk1 = c648350POkLIZ.Zk1()) != null) {
            interfaceC1702406epZk1.LIZLLL(this.f);
        }
        this.a = params;
        C0PTH c0pth = new C0PTH(null, params.LJII, this, null);
        c0pth.LIZ(this);
        this.c = c0pth;
        this.b = new C648420POr();
        C648420POr c648420POr = this.b;
        if (c648420POr != null) {
            c648420POr.LIZ(params);
        }
        C648420POr c648420POr2 = this.b;
        if (c648420POr2 != null) {
            String str = params.LIZIZ;
            String str2 = params.LIZJ;
            String str3 = params.LJFF;
            if (str3 == null) {
                str3 = "";
            }
            c648420POr2.LIZJ(str, str2, str3, true);
        }
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null) {
            c0pczLIZIZ.LJIIIIZZ(this, new AObserverS245S0100000_15(this, 14));
        }
        C0PCZ c0pczLIZIZ2 = C648300POf.LIZIZ();
        if (c0pczLIZIZ2 != null) {
            c0pczLIZIZ2.LIZLLL(this, new AObserverS245S0100000_15(this, 15));
        }
        LIZLLL();
    }

    @Override // X.InterfaceC314270CDm
    public final void onSei(String str, C0C61 c0c61) {
        if (str != null && str.length() != 0) {
            UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS66S1000000_15(str, 11));
        }
    }

    @Override // X.C0CDU
    public final void LLFZ(boolean z, boolean z2, C07ED callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
