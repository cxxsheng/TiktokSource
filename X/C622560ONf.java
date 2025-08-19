package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.rotation.DefaultRotationHandler;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.ec.model.response.ECSalePointCarouselData;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: X.0ONf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622560ONf extends LinearLayout implements C0OQD {
    public final InterfaceC622650ONo a;
    public LivePromotionCardArgs b;
    public C622580ONh c;
    public boolean d;
    public long e;
    public C0OIG f;
    public C0OK7 g;
    public C617660O4j h;
    public C617660O4j i;
    public C622570ONg j;
    public StringBuilder k;

    public String getType() {
        return "tag_and_sales_point";
    }

    public final InterfaceC622650ONo getAbility() {
        return this.a;
    }

    @Override // X.C0OQD
    public String getCurrentContentDescription() {
        StringBuilder sb = this.k;
        if (sb != null) {
            return String.valueOf(sb);
        }
        return "";
    }

    @Override // X.C0OQD
    public final void release() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        LivePromotionCardArgs livePromotionCardArgs = this.b;
        if (livePromotionCardArgs == null || (containerHandler = livePromotionCardArgs.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        C0OK7 c0ok7 = this.g;
        if (c0ok7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
            c0ok7 = null;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(c0ok7);
        C622570ONg c622570ONg = this.j;
        if (c622570ONg != null) {
            c622570ONg.cancel();
        }
        this.j = null;
    }

    public final void setArgument(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.b = argument;
    }

    public final void LIZIZ(ECCarouselData eCCarouselData) {
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2;
        if (eCCarouselData.getType() == 3) {
            InterfaceC622650ONo interfaceC622650ONo = this.a;
            if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2 = interfaceC622650ONo.LIZIZ()) != null) {
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2.LJIILJJIL(eCCarouselData.getEventParam());
                return;
            }
            return;
        }
        InterfaceC622650ONo interfaceC622650ONo2 = this.a;
        if (interfaceC622650ONo2 == null || (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo2.LIZIZ()) == null) {
            return;
        }
        livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJIIL(eCCarouselData.getEventParam());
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECTagAndSalePointWidget", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECTagAndSalePointWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C622560ONf(Context context, InterfaceC622650ONo interfaceC622650ONo) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C617660O4j c617660O4j = null;
        this.a = interfaceC622650ONo;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0OK7 c0ok7 = new C0OK7(context2, interfaceC622650ONo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0ok7, new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(16.0f))));
        ViewGroup.LayoutParams layoutParams = c0ok7.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f)), 0);
        c0ok7.setVisibility(8);
        this.g = c0ok7;
        addView(c0ok7);
        this.h = new C617660O4j(getContext());
        this.i = new C617660O4j(getContext());
        FrameLayout frameLayout = new FrameLayout(getContext());
        C617660O4j c617660O4j2 = this.h;
        if (c617660O4j2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
            c617660O4j2 = null;
        }
        frameLayout.addView(c617660O4j2);
        C617660O4j c617660O4j3 = this.i;
        if (c617660O4j3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("salePointLayout2");
        } else {
            c617660O4j = c617660O4j3;
        }
        frameLayout.addView(c617660O4j);
        addView(frameLayout);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [X.0ONg] */
    public final void LIZ(C622580ONh model, boolean z, long j, C0OIG style) {
        C622600ONj c622600ONjLIZ;
        final List<ECCarouselData> listLIZIZ;
        final boolean decision;
        ILivePromotionCardContainerHandler containerHandler;
        C622600ONj c622600ONjLIZ2;
        String str;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler2;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager2;
        ILivePromotionCardContainerHandler containerHandler3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(style, "style");
        this.c = model;
        this.d = z;
        this.e = j;
        this.f = style;
        this.k = new StringBuilder();
        C622580ONh c622580ONh = this.c;
        C617660O4j c617660O4j = null;
        if (c622580ONh != null) {
            if (c622580ONh.LIZJ() == null && c622580ONh.LIZIZ() == null) {
                C0OK7 c0ok7 = this.g;
                if (c0ok7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
                    c0ok7 = null;
                }
                c0ok7.setVisibility(8);
            } else {
                C0OK7 c0ok72 = this.g;
                if (c0ok72 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
                    c0ok72 = null;
                }
                c0ok72.setVisibility(0);
                C0OK7 c0ok73 = this.g;
                if (c0ok73 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
                    c0ok73 = null;
                }
                boolean z2 = this.d;
                long j2 = this.e;
                c0ok73.getClass();
                c0ok73.f = z2;
                c0ok73.g = j2;
                c0ok73.e = false;
                C622530ONc c622530ONcLIZJ = c622580ONh.LIZJ();
                if (c622530ONcLIZJ != null) {
                    UtilityKotlinExtentionsKt.LIZLLL(c622530ONcLIZJ.LIZJ(), c622530ONcLIZJ.LIZ(), new ALambdaS951S0100000_14(c0ok73, 15));
                    List<String> listLIZIZ2 = c622530ONcLIZJ.LIZIZ();
                    if (listLIZIZ2 != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2)) != null) {
                        ImageHelper.LJ(c0ok73.b, str, null, null, null, 120);
                    }
                    ExtensionsKt.visible(c0ok73.b);
                } else {
                    c0ok73.b.setVisibility(8);
                }
                c0ok73.j = null;
                C0OK9 c0ok9LIZIZ = c622580ONh.LIZIZ();
                c0ok73.d = c0ok9LIZIZ;
                if (c0ok9LIZIZ != null) {
                    c0ok73.LIZ(c0ok9LIZIZ);
                    ViewGroup.LayoutParams layoutParams = c0ok73.b.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f)), 0);
                } else {
                    c0ok73.c.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams2 = c0ok73.b.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, 0, 0, 0);
                }
            }
            C0OK7 c0ok74 = this.g;
            if (c0ok74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
                c0ok74 = null;
            }
            if (c0ok74.LIZJ(null)) {
                LivePromotionCardArgs livePromotionCardArgs = this.b;
                if (livePromotionCardArgs == null || (containerHandler3 = livePromotionCardArgs.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager2 = containerHandler3.tickManager()) == null) {
                    iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
                }
                C0OK7 c0ok75 = this.g;
                if (c0ok75 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
                    c0ok75 = null;
                }
                iPromotionCardTickManagerTickManager2.registerTickListener(c0ok75);
            } else {
                LivePromotionCardArgs livePromotionCardArgs2 = this.b;
                if (livePromotionCardArgs2 == null || (containerHandler2 = livePromotionCardArgs2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler2.tickManager()) == null) {
                    iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
                }
                C0OK7 c0ok76 = this.g;
                if (c0ok76 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagIVAndCountdownLayout");
                    c0ok76 = null;
                }
                iPromotionCardTickManagerTickManager.unRegisterTickListener(c0ok76);
            }
        }
        C617660O4j c617660O4j2 = this.h;
        if (c617660O4j2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
            c617660O4j2 = null;
        }
        c617660O4j2.setVisibility(8);
        C617660O4j c617660O4j3 = this.i;
        if (c617660O4j3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("salePointLayout2");
            c617660O4j3 = null;
        }
        c617660O4j3.setVisibility(8);
        C622580ONh c622580ONh2 = this.c;
        if (c622580ONh2 != null) {
            c622600ONjLIZ = c622580ONh2.LIZ();
        } else {
            c622600ONjLIZ = null;
        }
        C622580ONh c622580ONh3 = this.c;
        if (c622580ONh3 == null || (c622600ONjLIZ2 = c622580ONh3.LIZ()) == null || (listLIZIZ = c622600ONjLIZ2.LIZIZ()) == null || !(!listLIZIZ.isEmpty())) {
            listLIZIZ = null;
        }
        if (c622580ONh2 != null && c622600ONjLIZ != null && listLIZIZ != null) {
            ECSalePointCarouselData eCSalePointCarouselData = new ECSalePointCarouselData(c622600ONjLIZ.LIZ(), listLIZIZ, null);
            if (eCSalePointCarouselData.getCarouselTime() > 0 && listLIZIZ.size() != 1) {
                if (listLIZIZ.size() > 1) {
                    final long carouselTime = eCSalePointCarouselData.getCarouselTime();
                    C622570ONg c622570ONg = this.j;
                    if (c622570ONg != null) {
                        c622570ONg.cancel();
                    }
                    this.j = null;
                    LivePromotionCardArgs livePromotionCardArgs3 = this.b;
                    if (livePromotionCardArgs3 != null && (containerHandler = livePromotionCardArgs3.getContainerHandler()) != null) {
                        decision = containerHandler.getDecision(Decision.DEGRADE_SALE_POINT_LOOP);
                    } else {
                        decision = false;
                    }
                    this.j = new DefaultRotationHandler<ECCarouselData>(listLIZIZ, carouselTime, this, decision) { // from class: X.0ONg
                        public final /* synthetic */ C622560ONf LJIIJ;

                        @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
                        public final View getRotationLayout(int i) {
                            C617660O4j c617660O4j4;
                            String str2;
                            if (i == 0) {
                                c617660O4j4 = this.LJIIJ.h;
                                if (c617660O4j4 == null) {
                                    str2 = "salePointLayout1";
                                    Intrinsics.throwUninitializedPropertyAccessException(str2);
                                    return null;
                                }
                                return c617660O4j4;
                            }
                            c617660O4j4 = this.LJIIJ.i;
                            if (c617660O4j4 == null) {
                                str2 = "salePointLayout2";
                                Intrinsics.throwUninitializedPropertyAccessException(str2);
                                return null;
                            }
                            return c617660O4j4;
                        }

                        @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
                        public final void rotate(int i, Object obj) {
                            C617660O4j c617660O4j4;
                            String str2;
                            ECCarouselData data = (ECCarouselData) obj;
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (i == 0) {
                                c617660O4j4 = this.LJIIJ.h;
                                if (c617660O4j4 == null) {
                                    str2 = "salePointLayout1";
                                    Intrinsics.throwUninitializedPropertyAccessException(str2);
                                    c617660O4j4 = null;
                                }
                            } else {
                                c617660O4j4 = this.LJIIJ.i;
                                if (c617660O4j4 == null) {
                                    str2 = "salePointLayout2";
                                    Intrinsics.throwUninitializedPropertyAccessException(str2);
                                    c617660O4j4 = null;
                                }
                            }
                            StringBuilder sb = this.LJIIJ.k;
                            if (sb != null) {
                                StringsKt.clear(sb);
                            }
                            c617660O4j4.LIZ(data, this.LJIIJ.f);
                            StringBuilder sb2 = this.LJIIJ.k;
                            if (sb2 != null) {
                                StringsKt.append(sb2, data.getBefore(), data.getContent());
                            }
                            this.LJIIJ.LIZIZ(data);
                        }

                        {
                            this.LJIIJ = this;
                        }
                    };
                    C617660O4j c617660O4j4 = this.h;
                    if (c617660O4j4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
                    } else {
                        c617660O4j = c617660O4j4;
                    }
                    c617660O4j.setVisibility(0);
                    C622570ONg c622570ONg2 = this.j;
                    if (c622570ONg2 != null) {
                        c622570ONg2.start();
                        return;
                    }
                    return;
                }
                return;
            }
            ECCarouselData eCCarouselData = (ECCarouselData) CollectionsKt___CollectionsKt.first((List) listLIZIZ);
            C617660O4j c617660O4j5 = this.h;
            if (c617660O4j5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
                c617660O4j5 = null;
            }
            c617660O4j5.setVisibility(0);
            C617660O4j c617660O4j6 = this.h;
            if (c617660O4j6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
            } else {
                c617660O4j = c617660O4j6;
            }
            c617660O4j.LIZ(eCCarouselData, this.f);
            StringBuilder sb = this.k;
            if (sb != null) {
                StringsKt.append(sb, eCCarouselData.getBefore(), eCCarouselData.getContent());
            }
            LIZIZ((ECCarouselData) CollectionsKt___CollectionsKt.first((List) listLIZIZ));
        }
    }
}
