package com.bytedance.android.live.openplatform.impl.miniappcommon.explaincard;

import X.C0XNL;
import X.C1470430oG6;
import X.C1470520oGF;
import X.C1471890oIS;
import X.C1558205wf;
import X.InterfaceC1473390oKs;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.utils.image.ImageTag;
import com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class MiniAppExplainCard extends RoundCornerFrameLayout implements InterfaceC1473390oKs<C1470520oGF> {
    public final View b;
    public final SimpleDraweeView c;
    public final View d;
    public final SimpleDraweeView e;
    public final SimpleDraweeView f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public final CardAvatarsLayout j;
    public final TextView k;
    public final NormalCardBtn l;

    /* renamed from: m, reason: collision with root package name */
    public C1470520oGF f6027m;
    public Function0<Unit> n;
    public Function0<Unit> o;
    public Function0<Unit> p;

    @Override // X.InterfaceC1473390oKs
    public View getExplainCardView() {
        return this;
    }

    @Override // X.InterfaceC1473390oKs
    public Function0<Unit> getOnBtnClickBlock() {
        return this.o;
    }

    @Override // X.InterfaceC1473390oKs
    public Function0<Unit> getOnClickBlock() {
        return this.n;
    }

    @Override // X.InterfaceC1473390oKs
    public Function0<Unit> getOnCloseBlock() {
        return this.p;
    }

    @Override // X.InterfaceC1473390oKs
    public void setOnBtnClickBlock(Function0<Unit> function0) {
        this.o = function0;
    }

    @Override // X.InterfaceC1473390oKs
    public void setOnClickBlock(Function0<Unit> function0) {
        this.n = function0;
    }

    @Override // X.InterfaceC1473390oKs
    public void setOnCloseBlock(Function0<Unit> function0) {
        this.p = function0;
    }

    private final void setBtn(String str) {
        NormalCardBtn normalCardBtn = this.l;
        if (normalCardBtn != null) {
            normalCardBtn.setInfo(str);
        }
    }

    private final void setTitle(String str) {
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private final void setTopIcon(String str) {
        SimpleDraweeView simpleDraweeView = this.c;
        if (simpleDraweeView != null) {
            KtExtensionKt.LIZIZ(simpleDraweeView, str, null, null, 126);
        }
    }

    @Override // X.InterfaceC1473390oKs
    public void setData(final C1470520oGF c1470520oGF) {
        if (c1470520oGF == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0oHc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(c1470520oGF);
            }
        });
    }

    private final void setCover(String str) {
        ImageLoader.LIZ.LIZ(this.e, str, new C1471890oIS(ImageTag.EXPLAIN_CARD_COVER, null, false, false, 30));
    }

    private final void setName(String str) {
        boolean z;
        TextView textView = this.g;
        if (textView != null) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            KtExtensionKt.LJ(textView, Boolean.valueOf(true ^ z));
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min26.exp17.MiniAppExplainCard", "com_bytedance_android_live_openplatform_impl_miniappcommon_explaincard_MiniAppExplainCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setIcon(ImageModel imageModel) {
        List<String> urls;
        boolean z;
        List<String> urls2;
        String str;
        List<String> urls3;
        String str2 = null;
        if (C1558205wf.LIZ.getValue().LIZ() == 1) {
            if (imageModel != null && (urls3 = imageModel.getUrls()) != null) {
                str2 = urls3.get(0);
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str2)) {
                SimpleDraweeView simpleDraweeView = this.f;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(0);
                }
                SimpleDraweeView simpleDraweeView2 = this.f;
                if (simpleDraweeView2 != null) {
                    simpleDraweeView2.setImageURI(str2);
                    return;
                }
                return;
            }
            SimpleDraweeView simpleDraweeView3 = this.f;
            if (simpleDraweeView3 == null) {
                return;
            }
            simpleDraweeView3.setVisibility(8);
            return;
        }
        SimpleDraweeView simpleDraweeView4 = this.f;
        if (simpleDraweeView4 != null) {
            if (imageModel != null && (urls2 = imageModel.getUrls()) != null && (str = urls2.get(0)) != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            KtExtensionKt.LJ(simpleDraweeView4, Boolean.valueOf(!z));
        }
        SimpleDraweeView simpleDraweeView5 = this.f;
        if (simpleDraweeView5 == null) {
            return;
        }
        if (imageModel != null && (urls = imageModel.getUrls()) != null) {
            str2 = urls.get(0);
        }
        Float fValueOf = Float.valueOf(UtilityKotlinExtentionsKt.LJIIIZ(2));
        if (str2 != null && str2.length() != 0) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView5.getResources());
            genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
            genericDraweeHierarchyBuilder.setActualImageFocusPoint(new PointF(0.0f, 0.0f));
            if (fValueOf != null) {
                genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadius(fValueOf.floatValue()));
            }
            simpleDraweeView5.setHierarchy(genericDraweeHierarchyBuilder.build());
            simpleDraweeView5.setImageURI(str2);
            return;
        }
        simpleDraweeView5.setImageResource(R.color.white);
    }

    public final void LIZ(C1470520oGF c1470520oGF) {
        ImageModel imageModel;
        String str;
        String str2;
        C1470520oGF c1470520oGF2 = this.f6027m;
        if (c1470520oGF2 == null) {
            setBtn(c1470520oGF.LJI);
            setCover(c1470520oGF.LIZLLL);
            setIcon(c1470520oGF.LJ);
            setName(c1470520oGF.LJFF);
            setTitle(c1470520oGF.LIZJ);
            setTopIcon(c1470520oGF.LJII);
        } else {
            if (!Intrinsics.areEqual(c1470520oGF.LIZLLL, c1470520oGF2.LIZLLL)) {
                setCover(c1470520oGF.LIZLLL);
            }
            ImageModel imageModel2 = c1470520oGF.LJ;
            C1470520oGF c1470520oGF3 = this.f6027m;
            String str3 = null;
            if (c1470520oGF3 != null) {
                imageModel = c1470520oGF3.LJ;
            } else {
                imageModel = null;
            }
            if (!Intrinsics.areEqual(imageModel2, imageModel)) {
                setIcon(c1470520oGF.LJ);
            }
            String str4 = c1470520oGF.LJFF;
            C1470520oGF c1470520oGF4 = this.f6027m;
            if (c1470520oGF4 != null) {
                str = c1470520oGF4.LJFF;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str4, str)) {
                setName(c1470520oGF.LJFF);
            }
            String str5 = c1470520oGF.LIZJ;
            C1470520oGF c1470520oGF5 = this.f6027m;
            if (c1470520oGF5 != null) {
                str2 = c1470520oGF5.LIZJ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str5, str2)) {
                setTitle(c1470520oGF.LIZJ);
            }
            String str6 = c1470520oGF.LJII;
            C1470520oGF c1470520oGF6 = this.f6027m;
            if (c1470520oGF6 != null) {
                str3 = c1470520oGF6.LJII;
            }
            if (!Intrinsics.areEqual(str6, str3)) {
                setTopIcon(c1470520oGF.LJII);
            }
        }
        this.f6027m = c1470520oGF;
        C1558205wf c1558205wf = C1558205wf.LIZ;
        if (c1558205wf.getValue().LIZ() == 1 && c1558205wf.getValue().LIZJ() == 1 && c1470520oGF.LIZIZ != 1) {
            TextView textView = this.h;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            View view = this.i;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        }
        View view2 = this.d;
        if (view2 != null) {
            KtExtensionKt.LIZJ(view2, new ALambdaS861S0100000_30(this, 626));
        }
        View view3 = this.b;
        if (view3 != null) {
            KtExtensionKt.LIZJ(view3, new ALambdaS861S0100000_30(this, 627));
        }
        NormalCardBtn normalCardBtn = this.l;
        if (normalCardBtn != null) {
            KtExtensionKt.LIZJ(normalCardBtn, new ALambdaS861S0100000_30(this, 628));
        }
    }

    @Override // X.InterfaceC1473390oKs
    public void setSupplementInfo(ExplainCardSupplementInfo explainCardSupplementInfo) {
        if (explainCardSupplementInfo == null) {
            View view = this.i;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            CardAvatarsLayout cardAvatarsLayout = this.j;
            if (cardAvatarsLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(cardAvatarsLayout);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setText("");
            }
            C1558205wf c1558205wf = C1558205wf.LIZ;
            if (c1558205wf.getValue().LIZ() == 1) {
                if (c1558205wf.getValue().LIZJ() == 1) {
                    TextView textView2 = this.h;
                    if (textView2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(textView2);
                        return;
                    }
                    return;
                }
                TextView textView3 = this.h;
                if (textView3 == null) {
                    return;
                }
                textView3.setMaxLines(2);
                return;
            }
            return;
        }
        C1558205wf c1558205wf2 = C1558205wf.LIZ;
        if (c1558205wf2.getValue().LIZ() == 0) {
            View view2 = this.i;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
            }
        } else if (c1558205wf2.getValue().LIZJ() == 1) {
            C1470520oGF c1470520oGF = this.f6027m;
            if (c1470520oGF != null && c1470520oGF.LIZIZ == 1) {
                TextView textView4 = this.h;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView4);
                }
                View view3 = this.i;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view3);
                }
            } else {
                TextView textView5 = this.h;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView5);
                }
                View view4 = this.i;
                if (view4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view4);
                    return;
                }
                return;
            }
        } else {
            TextView textView6 = this.h;
            if (textView6 != null) {
                textView6.setMaxLines(1);
            }
            View view5 = this.i;
            if (view5 != null) {
                UtilityKotlinExtentionsKt.LJIL(view5);
            }
        }
        List<? extends ImageModel> list = explainCardSupplementInfo.b;
        if (list != null && !list.isEmpty()) {
            CardAvatarsLayout cardAvatarsLayout2 = this.j;
            if (cardAvatarsLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIL(cardAvatarsLayout2);
            }
            CardAvatarsLayout cardAvatarsLayout3 = this.j;
            if (cardAvatarsLayout3 != null) {
                cardAvatarsLayout3.LIZ(explainCardSupplementInfo.b);
            }
        } else {
            CardAvatarsLayout cardAvatarsLayout4 = this.j;
            if (cardAvatarsLayout4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(cardAvatarsLayout4);
            }
        }
        TextView textView7 = this.k;
        if (textView7 != null) {
            textView7.setText(explainCardSupplementInfo.c);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppExplainCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppExplainCard(Context context, AttributeSet attributeSet, int i, View view) {
        int iLIZIZ;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040587});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (view != null) {
            addView(view);
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            if (z) {
                if (C1558205wf.LIZ.getValue().LIZJ() == 1) {
                    iLIZIZ = R.layout.__res_0x7f0d3f7b;
                } else {
                    iLIZIZ = R.layout.__res_0x7f0d3f7c;
                }
            } else {
                iLIZIZ = C1470430oG6.LIZIZ();
            }
            layoutInflaterFrom.inflate(iLIZIZ, this);
        }
        updateRadius(UtilityKotlinExtentionsKt.LJIIJ(5), UtilityKotlinExtentionsKt.LJIIJ(5), UtilityKotlinExtentionsKt.LJIIJ(5), UtilityKotlinExtentionsKt.LJIIJ(5));
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vay);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_close);
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._092_res_0x7f0ab122);
        this.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ak_res_0x7f0ab1d8);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1al_res_0x7f0ab1d9);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zi__res_0x7f0aa68e);
        this.j = (CardAvatarsLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.be5);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zja);
        this.l = (NormalCardBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._091_res_0x7f0ab121);
    }
}
