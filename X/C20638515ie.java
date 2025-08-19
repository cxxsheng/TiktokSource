package X;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import dmt.viewpager.DmtViewPager;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.15ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20638515ie implements ViewPager.OnPageChangeListener {
    public final InterfaceC20637815iX a;
    public final C16ES b;
    public final DmtViewPager c;
    public final View d;
    public final Context e;
    public final CornerExtensionsView f;
    public final ImageView g;
    public final DuxImageView h;
    public final View i;
    public final ViewGroup j;
    public final View k;
    public final DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public int f4219m;
    public final ArgbEvaluator n;

    public final void LIZJ() {
        GradientDrawable gradientDrawable;
        InterfaceC20637115iQ interfaceC20637115iQ;
        Boolean boolValueOf;
        int iIntValue;
        GradientDrawable gradientDrawable2;
        InterfaceC20637115iQ interfaceC20637115iQ2;
        C1365220lWP c1365220lWP = (C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(this.b.a, this.c.getCurrentItem());
        AbstractC20638615if abstractC20638615ifLIZIZ = LIZIZ(c1365220lWP);
        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
        float f = 1.0f;
        Boolean boolValueOf2 = null;
        if (interfaceC2308771FIq.isEnable()) {
            LIZLLL(abstractC20638615ifLIZIZ.LIZLLL, abstractC20638615ifLIZIZ.LJ, C2308821FIv.LIZIZ(abstractC20638615ifLIZIZ.LIZ, false), interfaceC2308771FIq.LJIIIIZZ(abstractC20638615ifLIZIZ.LIZ, false, null));
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, this.c.getCurrentItem());
            if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ2 = (InterfaceC20637115iQ) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                interfaceC20637115iQ2.setTextAlpha(C2308821FIv.LIZIZ(abstractC20638615ifLIZIZ.LIZ, true));
                interfaceC20637115iQ2.setTextColor(interfaceC2308771FIq.LJIIIIZZ(abstractC20638615ifLIZIZ.LIZ, true, null));
            }
            Drawable background = this.k.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                gradientDrawable2.setColor(interfaceC2308771FIq.LIZ(abstractC20638615ifLIZIZ.LIZ));
            }
        } else {
            LIZLLL(abstractC20638615ifLIZIZ.LIZLLL, abstractC20638615ifLIZIZ.LJ, 0.6f, abstractC20638615ifLIZIZ.LIZJ);
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, this.c.getCurrentItem());
            if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ = (InterfaceC20637115iQ) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                interfaceC20637115iQ.setTextAlpha(1.0f);
            }
            Drawable background2 = this.k.getBackground();
            if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
                gradientDrawable.setColor(abstractC20638615ifLIZIZ.LIZJ);
            }
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setColorFilter(abstractC20638615ifLIZIZ.LIZJ);
        }
        DuxImageView duxImageView = this.l;
        if (duxImageView != null) {
            duxImageView.setColorFilter(abstractC20638615ifLIZIZ.LIZJ);
        }
        DuxImageView duxImageView2 = this.h;
        if (duxImageView2 != null) {
            duxImageView2.setColorFilter(abstractC20638615ifLIZIZ.LIZJ);
        }
        InterfaceC20637815iX interfaceC20637815iX = this.a;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.F0(abstractC20638615ifLIZIZ.LIZJ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, this.c.getCurrentItem());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() == 0) {
                TimonTransmit.android_view_View_post(this.j, new RunnableC20638915ii(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 0, 0.0f));
            } else {
                LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 0.0f, 0);
            }
        }
        View view = this.i;
        if (c1365220lWP != null) {
            boolValueOf = Boolean.valueOf(c1365220lWP.LJ);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            f = 0.0f;
        }
        view.setAlpha(f);
        View view2 = this.i;
        if (c1365220lWP != null) {
            boolValueOf2 = Boolean.valueOf(c1365220lWP.LJ);
        }
        view2.setClickable(Intrinsics.areEqual(boolValueOf2, bool));
        Keva keva = FamiliarLeftCornerManager.LIZ;
        Integer numLIZIZ = C20611815eL.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f081df5;
        }
        if (iIntValue != R.drawable.__res_0x7f081df6) {
            if (!abstractC20638615ifLIZIZ.LIZIZ) {
                ImageView imageView2 = this.g;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f081df6);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.g;
            if (imageView3 == null) {
                return;
            }
            imageView3.setImageResource(R.drawable.__res_0x7f081df5);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.f4219m = i;
        if (i == 0) {
            LIZJ();
        }
    }

    public final AbstractC20638615if LIZIZ(C1365220lWP c1365220lWP) {
        AbstractC20638615if abstractC20638615if;
        if (c1365220lWP == null || (abstractC20638615if = c1365220lWP.LIZJ) == null) {
            Context parentContext = this.e;
            Intrinsics.checkNotNullExpressionValue(parentContext, "parentContext");
            return new C20638715ig(parentContext);
        }
        return abstractC20638615if;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        AbstractC20638615if abstractC20638615ifLIZIZ = LIZIZ((C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(this.b.a, i));
        CornerExtensionsView cornerExtensionsView = this.f;
        if (cornerExtensionsView != null) {
            cornerExtensionsView.setNeedShadowMask(!abstractC20638615ifLIZIZ.LIZIZ);
        }
        if (this.f4219m == 0) {
            LIZJ();
        }
    }

    public final void LIZ(View view, float f, int i) {
        this.k.setTranslationX(view.getLeft() + ((view.getWidth() - this.k.getWidth()) / 2) + (i * f));
        if (this.k.getVisibility() != 0) {
            this.k.setVisibility(0);
        }
    }

    public C20638515ie(InterfaceC20637815iX interfaceC20637815iX, C16ES pagerAdapter, FlippableViewPager viewPager) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.a = interfaceC20637815iX;
        this.b = pagerAdapter;
        this.c = viewPager;
        View view = (interfaceC20637815iX == null || (view = interfaceC20637815iX.getLayout()) == null) ? new View(viewPager.getContext()) : view;
        this.d = view;
        this.e = view.getContext();
        CornerExtensionsView cornerExtensionsView = (CornerExtensionsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.on1);
        this.f = cornerExtensionsView;
        if (cornerExtensionsView != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cornerExtensionsView, R.id.e84);
        } else {
            imageView = null;
        }
        this.g = imageView;
        this.h = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h7h);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jw__res_0x7f0a4375);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ztr);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zus);
        this.l = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_7);
        this.n = new ArgbEvaluator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        InterfaceC20637115iQ interfaceC20637115iQ;
        GradientDrawable gradientDrawable;
        InterfaceC20637115iQ interfaceC20637115iQ2;
        Boolean boolValueOf;
        float f2;
        GradientDrawable gradientDrawable2;
        InterfaceC20637115iQ interfaceC20637115iQ3;
        InterfaceC20637115iQ interfaceC20637115iQ4;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i + 1, this.j.getChildCount() - 1);
        float fAbs = Math.abs(f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, iCoerceAtMost);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != 0) {
            C1365220lWP c1365220lWP = (C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(this.b.a, i);
            C1365220lWP c1365220lWP2 = (C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(this.b.a, iCoerceAtMost);
            AbstractC20638615if abstractC20638615ifLIZIZ = LIZIZ(c1365220lWP);
            AbstractC20638615if abstractC20638615ifLIZIZ2 = LIZIZ(c1365220lWP2);
            Object objEvaluate = this.n.evaluate(fAbs, Integer.valueOf(abstractC20638615ifLIZIZ.LIZJ), Integer.valueOf(abstractC20638615ifLIZIZ2.LIZJ));
            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objEvaluate).intValue();
            float f3 = abstractC20638615ifLIZIZ.LIZLLL;
            float f4 = abstractC20638615ifLIZIZ.LJ;
            float f5 = ((abstractC20638615ifLIZIZ2.LIZLLL - f3) * fAbs) + f3;
            float f6 = ((abstractC20638615ifLIZIZ2.LJ - f4) * fAbs) + f4;
            InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
            float f7 = 1.0f;
            Boolean boolValueOf2 = null;
            if (interfaceC2308771FIq.isEnable()) {
                InterfaceC2308771FIq interfaceC2308771FIq2 = interfaceC2308771FIq;
                LIZLLL(f5, f6, interfaceC2308771FIq2.LJIIJ(fAbs, abstractC20638615ifLIZIZ.LIZ, false, abstractC20638615ifLIZIZ2.LIZ, false), interfaceC2308771FIq2.LIZLLL(fAbs, abstractC20638615ifLIZIZ.LIZ, false, abstractC20638615ifLIZIZ2.LIZ, false));
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ4 = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    interfaceC20637115iQ4.setTextColor(interfaceC2308771FIq2.LIZLLL(fAbs, abstractC20638615ifLIZIZ.LIZ, true, abstractC20638615ifLIZIZ2.LIZ, false));
                    interfaceC20637115iQ4.setTextAlpha(interfaceC2308771FIq2.LJIIJ(fAbs, abstractC20638615ifLIZIZ.LIZ, true, abstractC20638615ifLIZIZ2.LIZ, false));
                }
                if (i != iCoerceAtMost && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ3 = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                    interfaceC20637115iQ3.setTextColor(interfaceC2308771FIq2.LIZLLL(fAbs, abstractC20638615ifLIZIZ.LIZ, false, abstractC20638615ifLIZIZ2.LIZ, true));
                    interfaceC2308771FIq2 = interfaceC2308771FIq2;
                    interfaceC20637115iQ3.setTextAlpha(interfaceC2308771FIq2.LJIIJ(fAbs, abstractC20638615ifLIZIZ.LIZ, false, abstractC20638615ifLIZIZ2.LIZ, true));
                }
                Drawable background = this.k.getBackground();
                if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                    gradientDrawable2.setColor(interfaceC2308771FIq2.LJIILIIL(fAbs, abstractC20638615ifLIZIZ.LIZ, abstractC20638615ifLIZIZ2.LIZ));
                }
            } else {
                LIZLLL(f5, f6, 0.6f, iIntValue);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC20637115iQ) {
                    interfaceC20637115iQ = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                } else {
                    interfaceC20637115iQ = null;
                }
                if (interfaceC20637115iQ != null) {
                    interfaceC20637115iQ.setTextAlpha(1.0f - (fAbs * 0.4f));
                }
                if (i != iCoerceAtMost && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ2 = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                    interfaceC20637115iQ2.setTextAlpha((fAbs * 0.4f) + 0.6f);
                }
                Drawable background2 = this.k.getBackground();
                if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
                    gradientDrawable.setColor(iIntValue);
                }
            }
            int iAbs = Math.abs((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft()) + ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getWidth() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth()) / 2));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() == 0) {
                TimonTransmit.android_view_View_post(this.j, new RunnableC20638915ii(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iAbs, f));
            } else {
                LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, f, iAbs);
            }
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setColorFilter(iIntValue);
            }
            DuxImageView duxImageView = this.h;
            if (duxImageView != null) {
                duxImageView.setColorFilter(iIntValue);
            }
            DuxImageView duxImageView2 = this.l;
            if (duxImageView2 != null) {
                duxImageView2.setColorFilter(iIntValue);
            }
            InterfaceC20637815iX interfaceC20637815iX = this.a;
            if (interfaceC20637815iX != null) {
                interfaceC20637815iX.F0(iIntValue);
            }
            View view = this.i;
            if (c1365220lWP != null) {
                boolValueOf = Boolean.valueOf(c1365220lWP.LJ);
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            if (c1365220lWP2 != null) {
                boolValueOf2 = Boolean.valueOf(c1365220lWP2.LJ);
            }
            if (!Intrinsics.areEqual(boolValueOf2, bool)) {
                f7 = 0.0f;
            }
            view.setAlpha(f2 + ((f7 - f2) * f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(float f, float f2, float f3, int i) {
        InterfaceC20637115iQ interfaceC20637115iQ;
        Iterator<Integer> it = RangesKt___RangesKt.until(0, this.b.getCount()).iterator();
        while (it.hasNext()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, ((IntIterator) it).nextInt());
            boolean z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC20637115iQ;
            if (z) {
                InterfaceC20637115iQ interfaceC20637115iQ2 = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (interfaceC20637115iQ2 != null) {
                    interfaceC20637115iQ2.setTextAlpha(f3);
                }
                if (z) {
                    InterfaceC20637115iQ interfaceC20637115iQ3 = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    if (interfaceC20637115iQ3 != null) {
                        interfaceC20637115iQ3.setTextColor(i);
                    }
                    if (z && (interfaceC20637115iQ = (InterfaceC20637115iQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        interfaceC20637115iQ.LIZ(f, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext(), R.color.__res_0x7f060192));
                    }
                }
            }
        }
    }
}
