package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2ActivityLivePresenter;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC992160boh extends AbstractC986720bfv implements InterfaceC988090bi8, InterfaceC988140biD, ByteXGenericLifecycleObserver {
    public final InterfaceC997190bwo c;
    public Context d;
    public C988120biB e;
    public NearbyC2CardData f;
    public View g;
    public boolean h;
    public boolean i;
    public C980760bWJ j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2774m;

    public void LIZ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public void LIZJ(long j, NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public abstract void LJII(C988120biB c988120biB);

    public void LJIIJJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public void LJIILIIL(long j) {
    }

    public boolean LJIILJJIL() {
        return this instanceof C991920boJ;
    }

    public boolean LJIILLIIL(NearbyC2CardData nearbyC2CardData) {
        Intrinsics.checkNotNullParameter(nearbyC2CardData, "nearbyC2CardData");
        return false;
    }

    public boolean LJIIZILJ() {
        return this instanceof NearbyC2ActivityLivePresenter;
    }

    @Override // X.InterfaceC988090bi8
    public /* synthetic */ void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
    }

    @Override // X.InterfaceC988090bi8
    public void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
    }

    @Override // X.InterfaceC988090bi8
    public /* synthetic */ void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public void onViewAttachedToWindow() {
    }

    public final View LJIIJ() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemView");
        return null;
    }

    @Override // X.AbstractC986720bfv
    public final void LJI() {
        if (LJIIZILJ()) {
            this.c.q0().LJI.getLifecycle().removeObserver(this);
        }
        LJIJ();
    }

    public void LJIJ() {
        if (this.k) {
            this.k = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.l;
            long j2 = jCurrentTimeMillis - j;
            if (j > 0 && j2 > 0) {
                LJIILIIL(j2);
            }
        }
    }

    @Override // X.InterfaceC988140biD
    public void onViewDetachedFromWindow() {
        if (this.k) {
            this.k = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.l;
            long j2 = jCurrentTimeMillis - j;
            if (j > 0 && j2 > 0) {
                LJIILIIL(j2);
            }
        }
    }

    public AbstractC992160boh(InterfaceC997190bwo nearbyC2VideoContext) {
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
        this.c = nearbyC2VideoContext;
    }

    @Override // X.AbstractC986720bfv
    public final void LJFF(InterfaceC986780bg1 interfaceC986780bg1) {
        C2Model c2Model;
        Fragment fragment;
        C988120biB c988120biB;
        LifecycleOwner lifecycleOwner;
        if (!(interfaceC986780bg1 instanceof C988120biB)) {
            return;
        }
        this.d = LIZLLL().getContext();
        C988120biB c988120biB2 = (C988120biB) interfaceC986780bg1;
        this.e = c988120biB2;
        NearbyC2CardData nearbyC2CardData = null;
        C2Model c2Model2 = null;
        if (c988120biB2 != null) {
            c2Model = c988120biB2.c;
        } else {
            c2Model = null;
        }
        if (c2Model instanceof NearbyC2CardData) {
            if (c988120biB2 != null) {
                c2Model2 = c988120biB2.c;
            }
            Intrinsics.checkNotNull(c2Model2, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData");
            nearbyC2CardData = (NearbyC2CardData) c2Model2;
        }
        this.f = nearbyC2CardData;
        View viewLIZLLL = LIZLLL();
        Intrinsics.checkNotNullParameter(viewLIZLLL, "<set-?>");
        this.g = viewLIZLLL;
        if (!this.h) {
            LJIIJJI(LIZLLL());
            this.h = true;
        }
        if (!this.i) {
            C988120biB c988120biB3 = this.e;
            if (c988120biB3 != null && (fragment = c988120biB3.a) != null && fragment.getActivity() != null && (c988120biB = this.e) != null && (lifecycleOwner = c988120biB.b) != null) {
                LJIILL(fragment, lifecycleOwner);
            }
            this.i = true;
        }
        if (LJIIZILJ()) {
            this.c.q0().LJI.getLifecycle().addObserver(this);
        }
        if (!this.f2774m) {
            LJII(c988120biB2);
        }
    }

    public void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.j = (C980760bWJ) this.c.q0().LIZ.LIZJ(C980760bWJ.class);
    }

    public void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (LJIILJJIL() && !this.k && f > 0.0f) {
            this.k = true;
            this.l = System.currentTimeMillis();
        }
    }

    public void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (LJIILJJIL() && this.k && f <= 0.0f) {
            this.k = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.l;
            long j2 = jCurrentTimeMillis - j;
            if (j > 0 && j2 > 0) {
                LJIILIIL(j2);
            }
        }
    }

    public final void LJIJI(View view, NearbyVideoAttribute.NearbyTags nearbyTags) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        Integer numLIZIZ = C997880bxv.LIZIZ(nearbyTags);
        if (numLIZIZ != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = numLIZIZ.intValue();
        } else {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
            if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614bb);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614a3);
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(view.getContext().getResources().getDimension(R.dimen.__res_0x7f07089a));
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        view.setBackground(gradientDrawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[PHI: r1
      0x003b: PHI (r1v12 java.lang.String) = (r1v0 java.lang.String), (r1v13 java.lang.String) binds: [B:12:0x0039, B:10:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r1
      0x0045: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v12 java.lang.String), (r1v12 java.lang.String) binds: [B:12:0x0039, B:14:0x003f, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[PHI: r1 r2
      0x0048: PHI (r1v11 java.lang.String) = (r1v1 java.lang.String), (r1v12 java.lang.String) binds: [B:18:0x0046, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r2v6 java.lang.String) = (r2v0 java.lang.String), (r2v7 java.lang.String) binds: [B:18:0x0046, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e A[PHI: r1 r2
      0x004e: PHI (r1v10 java.lang.String) = (r1v1 java.lang.String), (r1v11 java.lang.String) binds: [B:18:0x0046, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x004e: PHI (r2v5 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:18:0x0046, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIZ(android.view.View r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC992160boh.LJIIIZ(android.view.View, java.lang.String):java.lang.String");
    }

    public static Function2 LJIIIIZZ(AbstractC992160boh abstractC992160boh, int i, boolean z, Integer num, int i2) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        abstractC992160boh.getClass();
        return C2TextStyleLoader.LIZJ(i, z, num, false);
    }
}
