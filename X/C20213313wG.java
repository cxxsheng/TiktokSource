package X;

import Y.AObserverS270S0100000_40;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.NativeButtonTags;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20213313wG extends BaseAdFeedComponent {
    public View A;
    public final ViewGroup B;
    public TagFlowLayout C;
    public final int D;
    public List<NativeButtonTags> E;
    public C1573050qvc F;
    public final ViewOnLayoutChangeListenerC20213413wH G;
    public final AObserverS270S0100000_40 H;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_BUTTON_MESSAGE_TAG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.B);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C20288214Jx> c1673830tYA;
        super.LJJJJL();
        View view = this.A;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.G);
        }
        C1573050qvc c1573050qvc = this.F;
        if (c1573050qvc != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.removeObserver(this.H);
        }
        ViewGroup viewGroup = this.B;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.B;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        C1573050qvc c1573050qvc;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TagFlowLayout tagFlowLayout;
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<C20288214Jx> c1673830tYA;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        List<NativeButtonTags> buttonTags = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1573050qvc = (C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class);
        } else {
            c1573050qvc = null;
        }
        this.F = c1573050qvc;
        if (c1573050qvc != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.observe(fragment, this.H, false);
        }
        View rootView = this.a.getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ryf)) != null) {
            this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.G);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a.getContext());
            if (layoutInflaterFrom != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d01ac, this.B, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
            }
            ViewGroup viewGroup = this.B;
            if (viewGroup != null) {
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                tagFlowLayout = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qs5);
            } else {
                tagFlowLayout = null;
            }
            this.C = tagFlowLayout;
            Aweme aweme = this.a.getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                buttonTags = awemeRawAdLIZIZ.getButtonTags();
            }
            this.E = buttonTags;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.13wH] */
    public C20213313wG(final C146D provider) {
        ViewGroup viewGroup;
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        View rootView = provider.getRootView();
        if (rootView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x8);
        } else {
            viewGroup = null;
        }
        this.B = viewGroup;
        this.D = (int) C085A.LIZIZ(12);
        this.G = new View.OnLayoutChangeListener() { // from class: X.13wH
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(final View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Handler handlerLJIIIIZZ = provider.LJIIIIZZ(0, null);
                final C20213313wG c20213313wG = this;
                handlerLJIIIIZZ.post(new Runnable() { // from class: X.13wI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c20213313wG.LJJLIIIJJIZ(view);
                    }
                });
            }
        };
        this.H = new AObserverS270S0100000_40(this, 22);
    }

    public final void LJJLIIIJJIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf;
        if (view != null && view.getWidth() > 0) {
            ViewGroup viewGroup = this.B;
            if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                if (view != null) {
                    numValueOf = Integer.valueOf(view.getWidth());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                layoutParams.width = numValueOf.intValue() + this.D;
            }
            ViewGroup viewGroup2 = this.B;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
        }
    }
}
