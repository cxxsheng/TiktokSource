package X;

import Y.ACListenerS4S1200000_7;
import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBannerItemStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326690Cka extends LinearLayout implements InterfaceC339800DDr {
    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C326690Cka(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3ProductBottomBannerListLayout", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3ProductBottomBannerListLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotionProductStruct) {
        List<PromotionProductBannerStruct> tags;
        boolean z;
        List<PromotionProductBannerStruct> tags2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Object objCreateFailure;
        int iIntValue;
        LinearLayout.LayoutParams layoutParams;
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo != null) {
            tags = privilegeInfo.getTags();
        } else {
            tags = null;
        }
        int i = 1;
        if (tags != null && !tags.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 8;
        if (z) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo2 != null && (tags2 = privilegeInfo2.getTags()) != null) {
            for (PromotionProductBannerStruct banner : tags2) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0BPN c0bpn = new C0BPN(context);
                Intrinsics.checkNotNullParameter(banner, "banner");
                c0bpn.a.setVisibility(i2);
                c0bpn.d.setPadding(0, 0, 0, 0);
                ECFrescoHelper.bindImage(c0bpn.a, banner.getBackgroundImg());
                SimpleDraweeView simpleDraweeView = c0bpn.a;
                ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
                ECUrlModel backgroundImg = banner.getBackgroundImg();
                if (backgroundImg != null) {
                    numValueOf = Integer.valueOf(backgroundImg.getHeight());
                } else {
                    numValueOf = null;
                }
                layoutParams2.height = C0BPN.LIZ(28, numValueOf);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams2);
                ECFrescoHelper.bindImage(c0bpn.b, banner.getIcon());
                SimpleDraweeView simpleDraweeView2 = c0bpn.b;
                ViewGroup.LayoutParams layoutParams3 = simpleDraweeView2.getLayoutParams();
                ECUrlModel icon = banner.getIcon();
                if (icon != null) {
                    numValueOf2 = Integer.valueOf(icon.getHeight());
                } else {
                    numValueOf2 = null;
                }
                layoutParams3.height = C0BPN.LIZ(12, numValueOf2);
                ECUrlModel icon2 = banner.getIcon();
                if (icon2 != null) {
                    numValueOf3 = Integer.valueOf(icon2.getWidth());
                } else {
                    numValueOf3 = null;
                }
                layoutParams3.width = C0BPN.LIZ(60, numValueOf3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, layoutParams3);
                String url = banner.getUrl();
                if (C337620D5h.LIZJ(url) && url != null) {
                    c0bpn.f.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bpn, new ACListenerS4S1200000_7(c0bpn, banner, url, 2));
                }
                if (banner.getBannerContentStrategy() == i) {
                    c0bpn.e.setVisibility(0);
                    List<PromotionBannerItemStruct> bannerItems = banner.getBannerItems();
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
                            ViewGroup viewGroup = c0bpn.e;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c0bpn.getContext()), R.layout.__res_0x7f0d33f7, c0bpn.e, false);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bn__res_0x7f0a0f1f);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            GenericDraweeView genericDraweeView = (GenericDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bn__res_0x7f0a0f21);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            textView.setText(promotionBannerItemStruct.getContent());
                            try {
                                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(promotionBannerItemStruct.getContentColor()));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.de.w.anc28", "gebanitv", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            Integer num = (Integer) objCreateFailure;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            textView.setTextColor(iIntValue);
                            ECUrlModel icon3 = promotionBannerItemStruct.getIcon();
                            if (icon3 != null) {
                                ViewGroup.LayoutParams layoutParams4 = genericDraweeView.getLayoutParams();
                                if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                                    layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(icon3.getWidth()));
                                    layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(icon3.getHeight()));
                                } else {
                                    layoutParams = null;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams);
                                genericDraweeView.setVisibility(0);
                                ECFrescoHelper.bindImage(genericDraweeView, promotionBannerItemStruct.getIcon());
                            }
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams5.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(promotionBannerItemStruct.getLeftMargin()));
                            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams5);
                        }
                    }
                } else {
                    c0bpn.c.setVisibility(0);
                    c0bpn.c.setText(banner.getContent());
                    TextView textView2 = c0bpn.c;
                    Paint.FontMetrics fontMetrics = textView2.getPaint().getFontMetrics();
                    textView2.setTranslationY((-(((fontMetrics.bottom - fontMetrics.descent) + fontMetrics.ascent) - fontMetrics.top)) / 2);
                    try {
                        Integer numValueOf4 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(banner.getTextColor()));
                        if (numValueOf4 != null) {
                            c0bpn.c.setTextColor(numValueOf4.intValue());
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.de.w.anc28", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(th2);
                    }
                }
                addView(c0bpn, new LinearLayout.LayoutParams(-1, -2));
                i = 1;
                i2 = 8;
            }
        }
    }
}
