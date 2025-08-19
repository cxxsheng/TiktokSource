package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBannerItemStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.utils.BannerRenderHelper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0CkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326650CkW extends LinearLayout implements InterfaceC339800DDr {
    public final ECDraweeView a;
    public final TextView b;
    public String c;
    public final ImageView d;
    public final ViewGroup e;
    public final LinearLayout f;
    public boolean g;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.anc23", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3CommonBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C326650CkW(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d34f5, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.any);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        setGravity(16);
    }

    public static void LIZ(final C326650CkW c326650CkW, PromotionProductBannerStruct promotionProductBannerStruct, Function1 function1, boolean z, int i, boolean z2, int i2) {
        Object objCreateFailure;
        boolean z3;
        String str;
        Object objCreateFailure2;
        int iIntValue;
        LinearLayout.LayoutParams layoutParams;
        Object objCreateFailure3;
        int iIntValue2;
        Integer numValueOf;
        Integer numValueOf2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer bannerType;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i3 = i;
        boolean z4 = z;
        int i4 = 0;
        if ((i2 & 8) != 0) {
            z4 = false;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        if (!z4) {
            ViewGroup.LayoutParams layoutParams2 = c326650CkW.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.bottomMargin = i3;
            }
        }
        c326650CkW.setVisibility(0);
        if (ECAppInfoService.INSTANCE.fontLargeScale() && (bannerType = promotionProductBannerStruct.getBannerType()) != null && bannerType.intValue() == 31) {
            promotionProductBannerStruct.setIconLeftDistance(6);
            promotionProductBannerStruct.setIconRightDistance(3);
            promotionProductBannerStruct.setBoxTopPadding(3);
            promotionProductBannerStruct.setBoxBottomPadding(3);
            promotionProductBannerStruct.setBoxRightPadding(3);
        }
        ECUrlModel icon = promotionProductBannerStruct.getIcon();
        if (icon != null) {
            c326650CkW.a.setVisibility(0);
            ECDraweeView eCDraweeView = c326650CkW.a;
            ViewGroup.LayoutParams layoutParams3 = eCDraweeView.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(promotionProductBannerStruct.getIconLeftDistance()));
                marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(promotionProductBannerStruct.getIconRightDistance()));
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, marginLayoutParams);
            ECFrescoHelper.bindImage(c326650CkW.a, icon);
        }
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(promotionProductBannerStruct.getTextColor()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.de.w.anc23", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            DrawableCompat.setTint(c326650CkW.d.getDrawable(), num.intValue());
        }
        ECUrlModel backgroundImg = promotionProductBannerStruct.getBackgroundImg();
        if (backgroundImg != null) {
            ECFrescoHelper.loadBitmapSynchronized(backgroundImg, -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.0CfS
                @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                public final void accept(Object obj) {
                    final Bitmap bitmap = (Bitmap) obj;
                    final C326650CkW c326650CkW2 = this.LIZ;
                    TimonTransmit.android_view_View_post(c326650CkW2, new Runnable() { // from class: X.0CfR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c326650CkW2.f.setBackground(new BitmapDrawable(c326650CkW2.getResources(), bitmap));
                        }
                    });
                }
            });
        }
        c326650CkW.f.setPadding(C357840Dtj.LIZIZ(Integer.valueOf(promotionProductBannerStruct.getBoxLeftPadding())), C357840Dtj.LIZIZ(Integer.valueOf(promotionProductBannerStruct.getBoxTopPadding())), C357840Dtj.LIZIZ(Integer.valueOf(promotionProductBannerStruct.getBoxRightPadding())), C357840Dtj.LIZIZ(Integer.valueOf(promotionProductBannerStruct.getBoxBottomPadding())));
        if (z2) {
            C337470D4s.LJI(c326650CkW.f, true, 12.0f, 12.0f, 12.0f, 12.0f);
        }
        c326650CkW.c = promotionProductBannerStruct.getUrl();
        if (promotionProductBannerStruct.getBannerContentStrategy() == 1) {
            Integer bannerType2 = promotionProductBannerStruct.getBannerType();
            if (bannerType2 != null && bannerType2.intValue() == 31) {
                List<PromotionBannerItemStruct> bannerItems = promotionProductBannerStruct.getBannerItems();
                String strRelease = "";
                if (bannerItems != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : bannerItems) {
                        if (((PromotionBannerItemStruct) obj).getUse()) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        PromotionBannerItemStruct promotionBannerItemStruct = (PromotionBannerItemStruct) it.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(promotionBannerItemStruct.getContent());
                        strRelease = StringBuilderCache.release(sb);
                    }
                }
                SpannableString spannableString = new SpannableString(strRelease);
                List<PromotionBannerItemStruct> bannerItems2 = promotionProductBannerStruct.getBannerItems();
                if (bannerItems2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : bannerItems2) {
                        if (((PromotionBannerItemStruct) obj2).getUse()) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    int iIntValue3 = 0;
                    while (it2.hasNext()) {
                        PromotionBannerItemStruct promotionBannerItemStruct2 = (PromotionBannerItemStruct) it2.next();
                        try {
                            objCreateFailure3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(promotionBannerItemStruct2.getContentColor()));
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.de.w.anc23", "hmullin1banite", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = null;
                        }
                        Integer num2 = (Integer) objCreateFailure3;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = ViewCompat.MEASURED_STATE_MASK;
                        }
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iIntValue2);
                        String content = promotionBannerItemStruct2.getContent();
                        if (content != null) {
                            numValueOf = Integer.valueOf(content.length());
                        } else {
                            numValueOf = null;
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIntValue3, numValueOf.intValue() + iIntValue3, 33);
                        String content2 = promotionBannerItemStruct2.getContent();
                        if (content2 != null) {
                            numValueOf2 = Integer.valueOf(content2.length());
                        } else {
                            numValueOf2 = null;
                        }
                        Intrinsics.checkNotNull(numValueOf2);
                        iIntValue3 += numValueOf2.intValue();
                    }
                }
                c326650CkW.b.setText(spannableString);
                c326650CkW.b.setVisibility(0);
                TextView textView = c326650CkW.b;
                ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams3.leftMargin = C357840Dtj.LIZIZ(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams3);
                c326650CkW.b.setTextSize(2, 11.0f);
            } else {
                c326650CkW.e.setVisibility(0);
                List<PromotionBannerItemStruct> bannerItems3 = promotionProductBannerStruct.getBannerItems();
                if (bannerItems3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : bannerItems3) {
                        if (((PromotionBannerItemStruct) obj3).getUse()) {
                            arrayList3.add(obj3);
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        PromotionBannerItemStruct promotionBannerItemStruct3 = (PromotionBannerItemStruct) it3.next();
                        ViewGroup viewGroup = c326650CkW.e;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c326650CkW.getContext()), R.layout.__res_0x7f0d33f7, c326650CkW.e, false);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bn__res_0x7f0a0f1f);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        GenericDraweeView genericDraweeView = (GenericDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bn__res_0x7f0a0f21);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        textView2.setText(promotionBannerItemStruct3.getContent());
                        try {
                            objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(promotionBannerItemStruct3.getContentColor()));
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.a.sh.anc.de.w.anc23", "gebanitv", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        Integer num3 = (Integer) objCreateFailure2;
                        if (num3 != null) {
                            iIntValue = num3.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        textView2.setTextColor(iIntValue);
                        ECUrlModel icon2 = promotionBannerItemStruct3.getIcon();
                        if (icon2 != null) {
                            ViewGroup.LayoutParams layoutParams5 = genericDraweeView.getLayoutParams();
                            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams5) != null) {
                                layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(icon2.getWidth()));
                                layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(icon2.getHeight()));
                            } else {
                                layoutParams = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams);
                            genericDraweeView.setVisibility(0);
                            ECFrescoHelper.bindImage(genericDraweeView, promotionBannerItemStruct3.getIcon());
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams6.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(promotionBannerItemStruct3.getLeftMargin()));
                        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams6);
                    }
                }
            }
        } else {
            c326650CkW.b.setVisibility(0);
            c326650CkW.b.setText(promotionProductBannerStruct.getContent());
            BannerRenderHelper.LIZ(c326650CkW.b, promotionProductBannerStruct, z4);
        }
        Integer bannerType3 = promotionProductBannerStruct.getBannerType();
        if (bannerType3 != null && bannerType3.intValue() == 14 && !c326650CkW.g) {
            C0D4L c0d4l = C0D4L.LIZ;
            Context context = c326650CkW.getContext();
            c0d4l.getClass();
            C326660CkX c326660CkX = new C326660CkX();
            c326660CkX.a = "security_source";
            C335420Cyf.LIZJ(c326660CkX, context, null);
            c326650CkW.g = true;
        }
        if (z4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c326650CkW, null);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c326650CkW, new ACListenerS8S0300000_7(function1, c326650CkW, promotionProductBannerStruct, 4));
        }
        boolean zContains = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 31}).contains(promotionProductBannerStruct.getBannerType());
        if (!z4 && (str = c326650CkW.c) != null && (!StringsKt__StringsKt.isBlank(str)) && !zContains) {
            z3 = true;
        } else {
            z3 = false;
        }
        ImageView imageView = c326650CkW.d;
        if (!z3) {
            i4 = 8;
        }
        imageView.setVisibility(i4);
    }
}
