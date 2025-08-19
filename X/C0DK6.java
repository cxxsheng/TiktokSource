package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DK6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DK6 extends C340860DHt {
    public static final /* synthetic */ int i = 0;
    public final ECDraweeView c;
    public final ECDraweeView d;
    public final TextView e;
    public final TextView f;
    public final ECDraweeView g;
    public final TextView h;

    @Override // X.C340860DHt, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.HeaderNodeViewStyle2", "com_bytedance_android_shopping_feed_resourcecard_view_HeaderNodeViewStyle2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DK6(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d31, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0o0_res_0x7f0aadc0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zda);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r0c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    @Override // X.C340860DHt
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        C0DKB c0dkbLJFF;
        C0DKB c0dkbLIZLLL;
        String strLIZLLL;
        C0DHV c0dhvLJIIIIZZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0DKA c0dkaLIZJ;
        C0DKA c0dkaLIZJ2;
        String strLIZLLL2;
        C0DKA c0dkaLIZJ3;
        ECUrlModel eCUrlModelLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iIntValue;
        int iIntValue2;
        C0DKA c0dkaLIZJ4;
        Integer numLJFF;
        C0DKA c0dkaLIZJ5;
        Integer numLJI;
        String strLIZLLL3;
        float fIntValue;
        String strLIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int iIntValue3;
        int iIntValue4;
        C0DKA c0dkaLIZJ6;
        Integer numLJII;
        C0DKA c0dkaLIZJ7;
        Integer numLJIIIIZZ;
        C0DKA c0dkaLIZJ8;
        C0DKA c0dkaLIZJ9;
        C0DKA c0dkaLIZJ10;
        Integer numLJ;
        C0DKA c0dkaLIZJ11;
        C0DKA c0dkaLIZJ12;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        super.LIZ(anchorInflowFeedItem);
        ECDraweeView eCDraweeView = this.c;
        TextView textView = this.h;
        C0DKC headerNode = getHeaderNode();
        if (headerNode != null) {
            c0dkbLJFF = headerNode.LJFF();
        } else {
            c0dkbLJFF = null;
        }
        String strLIZ2 = "#161823";
        LIZIZ(eCDraweeView, textView, c0dkbLJFF, new C0DKZ(12, 8), "#161823");
        ECDraweeView eCDraweeView2 = this.d;
        TextView textView2 = this.e;
        C0DKC headerNode2 = getHeaderNode();
        if (headerNode2 != null) {
            c0dkbLIZLLL = headerNode2.LIZLLL();
        } else {
            c0dkbLIZLLL = null;
        }
        LIZIZ(eCDraweeView2, textView2, c0dkbLIZLLL, new C0DKZ(0, 0), "#E6FFFFFF");
        setPadding(0, 0, 0, 0);
        C0DKC headerNode3 = getHeaderNode();
        if (headerNode3 != null && (c0dkaLIZJ12 = headerNode3.LIZJ()) != null) {
            strLIZLLL = c0dkaLIZJ12.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLIZLLL)) {
            TextView textView3 = this.f;
            textView3.setVisibility(0);
            C0DKC headerNode4 = getHeaderNode();
            if (headerNode4 != null && (c0dkaLIZJ11 = headerNode4.LIZJ()) != null) {
                strLIZLLL3 = c0dkaLIZJ11.LIZLLL();
            } else {
                strLIZLLL3 = null;
            }
            textView3.setText(strLIZLLL3);
            C0DKC headerNode5 = getHeaderNode();
            if (headerNode5 != null && (c0dkaLIZJ10 = headerNode5.LIZJ()) != null && (numLJ = c0dkaLIZJ10.LJ()) != null) {
                fIntValue = numLJ.intValue();
            } else {
                fIntValue = 13.0f;
            }
            textView3.setTextSize(1, fIntValue);
            C0DKC headerNode6 = getHeaderNode();
            if (headerNode6 != null && (c0dkaLIZJ9 = headerNode6.LIZJ()) != null) {
                strLIZ = c0dkaLIZJ9.LIZ();
            } else {
                strLIZ = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                C0DKC headerNode7 = getHeaderNode();
                if (headerNode7 != null && (c0dkaLIZJ8 = headerNode7.LIZJ()) != null) {
                    strLIZ2 = c0dkaLIZJ8.LIZ();
                } else {
                    strLIZ2 = null;
                }
            }
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZ2);
            if (numLIZIZ != null) {
                textView3.setTextColor(numLIZIZ.intValue());
            }
            TextView textView4 = this.f;
            ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                C0DKC headerNode8 = getHeaderNode();
                if (headerNode8 != null && (c0dkaLIZJ7 = headerNode8.LIZJ()) != null && (numLJIIIIZZ = c0dkaLIZJ7.LJIIIIZZ()) != null) {
                    iIntValue3 = numLJIIIIZZ.intValue();
                } else {
                    iIntValue3 = 12;
                }
                marginLayoutParams3.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue3));
                marginLayoutParams3.topMargin = 0;
                marginLayoutParams3.bottomMargin = 0;
                C0DKC headerNode9 = getHeaderNode();
                if (headerNode9 != null && (c0dkaLIZJ6 = headerNode9.LIZJ()) != null && (numLJII = c0dkaLIZJ6.LJII()) != null) {
                    iIntValue4 = numLJII.intValue();
                } else {
                    iIntValue4 = 0;
                }
                marginLayoutParams3.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, marginLayoutParams3);
            }
        } else {
            this.f.setVisibility(8);
        }
        C0DKC headerNode10 = getHeaderNode();
        if (headerNode10 != null && (c0dkaLIZJ3 = headerNode10.LIZJ()) != null && (eCUrlModelLIZIZ = c0dkaLIZJ3.LIZIZ()) != null) {
            ECDraweeView eCDraweeView3 = this.g;
            eCDraweeView3.setVisibility(0);
            ImageExtensionsKt.LJIILLIIL(eCDraweeView3, eCUrlModelLIZIZ, null, null, null, null, null, null, null, true, null, null, null, null);
            ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZIZ.getWidth()));
                layoutParams2.width = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZIZ.getHeight()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams2);
            }
            ECDraweeView eCDraweeView4 = this.g;
            ViewGroup.LayoutParams layoutParams3 = eCDraweeView4.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                C0DKC headerNode11 = getHeaderNode();
                if (headerNode11 != null && (c0dkaLIZJ5 = headerNode11.LIZJ()) != null && (numLJI = c0dkaLIZJ5.LJI()) != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 12;
                }
                marginLayoutParams2.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue));
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = 0;
                C0DKC headerNode12 = getHeaderNode();
                if (headerNode12 != null && (c0dkaLIZJ4 = headerNode12.LIZJ()) != null && (numLJFF = c0dkaLIZJ4.LJFF()) != null) {
                    iIntValue2 = numLJFF.intValue();
                } else {
                    iIntValue2 = 0;
                }
                marginLayoutParams2.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView4, marginLayoutParams2);
            }
        } else {
            this.g.setVisibility(8);
        }
        C0DKC headerNode13 = getHeaderNode();
        if (headerNode13 == null || (c0dkaLIZJ2 = headerNode13.LIZJ()) == null || (strLIZLLL2 = c0dkaLIZJ2.LIZLLL()) == null || strLIZLLL2.length() == 0) {
            C0DKC headerNode14 = getHeaderNode();
            if ((headerNode14 == null || (c0dkaLIZJ = headerNode14.LIZJ()) == null || c0dkaLIZJ.LIZIZ() == null) && (c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LJIIZILJ() == 7) {
                this.g.setImageResource(R.drawable.__res_0x7f081160);
                this.g.setVisibility(0);
                ECDraweeView eCDraweeView5 = this.g;
                ViewGroup.LayoutParams layoutParams4 = eCDraweeView5.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams.rightMargin = 12;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView5, marginLayoutParams);
                }
            }
        }
    }

    public static void LIZIZ(final ECDraweeView eCDraweeView, TextView textView, final C0DKB c0dkb, final C0DKZ c0dkz, String str) {
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue2;
        int iIntValue3;
        int height;
        if (c0dkb == null) {
            return;
        }
        if (c0dkb.LIZIZ() != null) {
            ECUrlModel eCUrlModelLIZIZ = c0dkb.LIZIZ();
            if (eCUrlModelLIZIZ == null || (height = eCUrlModelLIZIZ.getHeight()) <= 0) {
                height = 20;
            }
            ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(height));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            }
            TimonTransmit.android_view_View_post(eCDraweeView, new Runnable() { // from class: X.0DK9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    int iIntValue4;
                    int iIntValue5;
                    Integer numLJ;
                    Integer numLJFF;
                    ECDraweeView eCDraweeView2 = eCDraweeView;
                    C0DKB c0dkb2 = c0dkb;
                    C0DKZ c0dkz2 = c0dkz;
                    ViewGroup.LayoutParams layoutParams2 = eCDraweeView2.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams2.topMargin = 0;
                        marginLayoutParams2.bottomMargin = 0;
                        if (c0dkb2 != null && (numLJFF = c0dkb2.LJFF()) != null) {
                            iIntValue4 = numLJFF.intValue();
                        } else {
                            iIntValue4 = c0dkz2.LIZIZ;
                        }
                        marginLayoutParams2.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue4));
                        if (c0dkb2 != null && (numLJ = c0dkb2.LJ()) != null) {
                            iIntValue5 = numLJ.intValue();
                        } else {
                            iIntValue5 = c0dkz2.LIZ;
                        }
                        marginLayoutParams2.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue5));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, marginLayoutParams2);
                    }
                }
            });
            textView.setVisibility(8);
            eCDraweeView.setVisibility(0);
            ECFrescoHelper.bindImage(eCDraweeView, c0dkb.LIZIZ());
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            Integer numLJFF = c0dkb.LJFF();
            if (numLJFF != null) {
                iIntValue2 = numLJFF.intValue();
            } else {
                iIntValue2 = c0dkz.LIZIZ;
            }
            marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue2));
            Integer numLJ = c0dkb.LJ();
            if (numLJ != null) {
                iIntValue3 = numLJ.intValue();
            } else {
                iIntValue3 = c0dkz.LIZ;
            }
            marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        }
        textView.setText(c0dkb.LIZJ());
        Integer numLIZLLL = c0dkb.LIZLLL();
        if (numLIZLLL != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 14;
        }
        textView.setTextSize(iIntValue);
        if (StringUtilsKt.isNonNullOrEmpty(c0dkb.LIZ())) {
            str = c0dkb.LIZ();
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        textView.setVisibility(0);
        eCDraweeView.setVisibility(8);
    }
}
