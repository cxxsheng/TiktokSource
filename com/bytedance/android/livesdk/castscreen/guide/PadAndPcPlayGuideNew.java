package com.bytedance.android.livesdk.castscreen.guide;

import X.C07HB;
import X.C07HJ;
import X.C07HK;
import X.C1617230s4s;
import X.C1621630sBy;
import X.RunnableC1617240s4t;
import X.RunnableC1617250s4u;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class PadAndPcPlayGuideNew implements C07HJ {
    public final DataCenter LIZ;
    public final C07HB LIZIZ;
    public LinearLayout LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public final int LJIIL = UtilityKotlinExtentionsKt.LJIIJ(8);
    public final int LJIILIIL = UtilityKotlinExtentionsKt.LJIIJ(12);
    public final int LJIILJJIL = UtilityKotlinExtentionsKt.LJIIJ(21);
    public final CompositeDisposable LJIILL;
    public final Lazy LJIILLIIL;
    public boolean LJIIZILJ;
    public Function1<? super Boolean, Unit> LJIJ;

    @Override // X.C07HJ
    public final boolean canShowGuide() {
        return LivePadAndPcPlayUtil.LJII();
    }

    @Override // X.C07HJ
    public final void release() {
        this.LJIILL.clear();
    }

    public final boolean LIZLLL() {
        return ((Boolean) this.LJIILLIIL.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ() {
        LinearLayout linearLayout;
        Sequence<View> sequenceLJII;
        PropertyOwner propertyOwnerXz;
        if (!this.LJIIZILJ && (linearLayout = this.LIZJ) != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(linearLayout)) != null) {
            for (View view : sequenceLJII) {
                C07HB c07hb = this.LIZIZ;
                if (c07hb != null && (propertyOwnerXz = c07hb.xz()) != null && !((Boolean) propertyOwnerXz.c).booleanValue()) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                } else {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
            }
        }
    }

    public final void LIZIZ(View view) {
        int i;
        Drawable drawableMutate;
        int i2;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (LIZLLL()) {
                i2 = R.color.__res_0x7f061d51;
            } else {
                i2 = R.color.__res_0x7f061d69;
            }
            int iLJ = C1621630sBy.LJ(i2);
            if (textView != null) {
                textView.setTextColor(iLJ);
                return;
            }
            return;
        }
        if (view instanceof RoundCornerImageView) {
            boolean zLIZLLL = LIZLLL();
            if (view == null) {
                return;
            }
            if (zLIZLLL) {
                i = R.color.__res_0x7f061d63;
            } else {
                i = R.color.__res_0x7f061d64;
            }
            int iLJ2 = C1621630sBy.LJ(i);
            Drawable background = view.getBackground();
            if (background == null || (drawableMutate = background.mutate()) == null) {
                return;
            }
            drawableMutate.setColorFilter(iLJ2, PorterDuff.Mode.SRC_ATOP);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        Iterator<View> it = UtilityKotlinExtentionsKt.LJII((ViewGroup) view).iterator();
        while (it.hasNext()) {
            LIZIZ(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [io.reactivex.disposables.Disposable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [io.reactivex.disposables.Disposable, java.lang.Object] */
    @Override // X.C07HJ
    public final void LIZ(ViewGroup viewGroup) throws Throwable {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3e84, viewGroup, true);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                this.LIZJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pby);
                this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pb3);
                this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.itr);
                this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mho);
                this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_t);
                this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zkn);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1k5_res_0x7f0ab37e);
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a9c2));
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1kv_res_0x7f0ab374);
                if (textView2 != null) {
                    LivePadAndPcPlayUtil.LIZJ(textView2, LIZLLL());
                }
                View view = this.LJII;
                if (view != null) {
                    LivePadAndPcPlayUtil.LIZIZ(view, LIZLLL());
                }
                LIZIZ(this.LJIIJJI);
                this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pb2);
                this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.itq);
                this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mhj);
                this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zkm);
                LivePadAndPcPlayUtil.LIZ(this.LIZLLL, LIZLLL());
                LIZIZ(this.LJI);
                LinearLayout linearLayout = this.LIZJ;
                int i = C1617230s4s.LIZ;
                if (linearLayout == null) {
                    ?? Empty = Disposables.empty();
                    Intrinsics.checkNotNullExpressionValue(Empty, "empty(...)");
                    compositeDisposable = Empty;
                } else {
                    CompositeDisposable compositeDisposable3 = new CompositeDisposable();
                    TimonTransmit.android_view_View_post(linearLayout, new RunnableC1617250s4u(linearLayout, compositeDisposable3));
                    compositeDisposable = compositeDisposable3;
                }
                RxUtilKt.LIZIZ(compositeDisposable, this.LJIILL);
                LinearLayout linearLayout2 = this.LIZJ;
                if (linearLayout2 == null) {
                    ?? Empty2 = Disposables.empty();
                    Intrinsics.checkNotNullExpressionValue(Empty2, "empty(...)");
                    compositeDisposable2 = Empty2;
                } else {
                    CompositeDisposable compositeDisposable4 = new CompositeDisposable();
                    TimonTransmit.android_view_View_post(linearLayout2, new RunnableC1617240s4t(linearLayout2, compositeDisposable4));
                    compositeDisposable2 = compositeDisposable4;
                }
                RxUtilKt.LIZIZ(compositeDisposable2, this.LJIILL);
            }
            View view2 = this.LJ;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 99));
            }
            View view3 = this.LJIIIIZZ;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS41S0100000_3(this, 100));
            }
            C07HB c07hb = this.LIZIZ;
            if (c07hb != null) {
                RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.xz()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 162), 79)), this.LJIILL);
                RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.ld0()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 163), 79)), this.LJIILL);
            }
            LIZJ();
        }
    }

    public PadAndPcPlayGuideNew(DataCenter dataCenter, C07HB c07hb) {
        this.LIZ = dataCenter;
        this.LIZIZ = c07hb;
        AFLambdaS299S0000000_3.get$arr$(66);
        this.LJIILL = new CompositeDisposable();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 59));
        this.LJIJ = AFLambdaS355S0000000_3.get$arr$(82);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(View view, View view2, View view3) {
        boolean z;
        C07HK c07hk;
        C07HK c07hk2;
        int i;
        LinearLayout.LayoutParams layoutParams;
        int i2;
        if (view != 0) {
            if (view2 != null && view2.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            this.LJIIZILJ = z2;
            this.LJIJ.invoke(Boolean.valueOf(z2));
            LinearLayout linearLayout = this.LIZJ;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                    if (z2) {
                        i2 = 48;
                    } else {
                        i2 = 80;
                    }
                    layoutParams.gravity = i2;
                }
                int i3 = 0;
                for (View view4 : UtilityKotlinExtentionsKt.LJII(linearLayout)) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view5 = view4;
                    if (z2) {
                        if (Intrinsics.areEqual(view5, view)) {
                            UtilityKotlinExtentionsKt.LJIL(view5);
                            UIUtils.updateLayoutMargin(view5, -3, 0, -3, 0);
                            view5.setPadding(0, 0, 0, UtilityKotlinExtentionsKt.LJIIJ(36));
                        } else {
                            UtilityKotlinExtentionsKt.LJIJI(view5);
                        }
                    } else {
                        view5.setPadding(0, 0, 0, 0);
                        if (i3 != 0) {
                            int i5 = this.LJIILIIL;
                            if (i3 == linearLayout.getChildCount() - 1) {
                                i = this.LJIILJJIL;
                            } else {
                                i = -3;
                            }
                            UIUtils.updateLayoutMargin(view5, -3, i5, -3, i);
                        }
                    }
                    i3 = i4;
                }
            }
            if (z2) {
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                }
                if ((view instanceof C07HK) && (c07hk2 = (C07HK) view) != null) {
                    int i6 = this.LJIIL;
                    c07hk2.updateRadius(i6, 0, i6, 0);
                }
                if (view3 != null) {
                    view3.setRotation(180.0f);
                }
            } else {
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view2);
                }
                if ((view instanceof C07HK) && (c07hk = (C07HK) view) != null) {
                    int i7 = this.LJIIL;
                    c07hk.updateRadius(i7, i7, i7, i7);
                }
                if (view3 != null) {
                    view3.setRotation(0.0f);
                }
            }
            LIZJ();
        }
    }
}
