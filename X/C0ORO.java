package X;

import X.C0ORO;
import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import android.view.View;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere.ECAtmosphereView;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ORO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ORO extends AbstractC623640ORj {
    public boolean c;
    public String d;
    public String e;
    public boolean f;

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null) {
            explainCardViewModel.j.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 14));
            explainCardViewModel.x.observe(model.getLifecycleOwner(), new AObjectS71S0200000_14(explainCardViewModel, this, 4));
            explainCardViewModel.y.observe(model.getLifecycleOwner(), new AObjectS71S0200000_14(explainCardViewModel, this, 5));
        }
        getQuery().view().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0ORS
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0ORO c0oro = this.a;
                c0oro.c = false;
                c0oro.e = null;
                c0oro.f = false;
            }
        });
    }

    public final void V(final ECUIPromotion eCUIPromotion) {
        ECHotAtmosphere hotAtmosphere;
        ECAtmosphere atmosphere;
        String strRoomId;
        String strLJJIIZI;
        C0OV6 c0ov6;
        ILiveRoomInfo iLiveRoomInfo;
        Integer intOrNull;
        ECUrlModel eCUrlModel;
        if (eCUIPromotion != null && (eCUrlModel = eCUIPromotion.topIcon) != null) {
            Query queryFind = getQuery().find(R.id.oja);
            queryFind.visible();
            GenericDraweeView genericDraweeView = (GenericDraweeView) queryFind.view();
            C1886380z4z.LJII.getClass();
            ImageHelper.LIZIZ(genericDraweeView, eCUrlModel, C612440NtP.LIZIZ("goods_card_top_up_view"), null, null, null, null);
            return;
        }
        getQuery().find(R.id.oja).gone();
        ECAtmosphereView eCAtmosphereView = (ECAtmosphereView) getQuery().find(R.id.n_h_res_0x7f0a5f85).view();
        if (!this.c) {
            eCAtmosphereView.setVisibility(8);
            return;
        }
        String promotionId = null;
        if (eCUIPromotion != null) {
            hotAtmosphere = eCUIPromotion.getHotAtmosphere();
            atmosphere = eCUIPromotion.getAtmosphere();
        } else {
            hotAtmosphere = null;
            atmosphere = null;
        }
        eCAtmosphereView.setListener(new C0ORW() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenterV2$getAtmosphereListener$1
            @Override // X.C0OKY
            public final void LIZJ() {
            }

            @Override // X.C0OKY
            public final void LIZLLL() {
            }

            @Override // X.C0ORW
            public final void LJ() {
                ILiveRoomInfo iLiveRoomInfo2;
                ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                if (eCUIPromotion2 != null) {
                    C0ORO c0oro = this;
                    ExplainCardViewModel explainCardViewModel = c0oro.b;
                    if (explainCardViewModel != null) {
                        iLiveRoomInfo2 = explainCardViewModel.d;
                    } else {
                        iLiveRoomInfo2 = null;
                    }
                    c0oro.U(eCUIPromotion2, iLiveRoomInfo2, false);
                }
            }

            @Override // X.C0ORW
            public final void LIZIZ(ECHotAtmosphereView hotAtmosphereView) {
                Intrinsics.checkNotNullParameter(hotAtmosphereView, "hotAtmosphereView");
                final ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                final C0ORO c0oro = this;
                hotAtmosphereView.setDegradeModeCallback(AFLambdaS311S0000000_14.get$arr$(191));
                hotAtmosphereView.setCallback(new IHotAtmosphereViewCallback() { // from class: X.0ORM
                    @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                    public final void onAtmosphereStartHide() {
                        IHotAtmosphereViewCallback.DefaultImpls.onAtmosphereStartHide(this);
                    }

                    @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                    public final void onAttachedToWindow() {
                        IHotAtmosphereViewCallback.DefaultImpls.onAttachedToWindow(this);
                    }

                    @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                    public final void onDetachedFromWindow() {
                        IHotAtmosphereViewCallback.DefaultImpls.onDetachedFromWindow(this);
                    }

                    @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                    public final void onFold() {
                        IHotAtmosphereViewCallback.DefaultImpls.onFold(this);
                    }

                    @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                    public final void LIZ(ECHotAtmosphere eCHotAtmosphere) {
                        ExplainCardViewModel explainCardViewModel;
                        ECUIPromotion eCUIPromotion3 = eCUIPromotion2;
                        if (eCUIPromotion3 != null && (explainCardViewModel = c0oro.b) != null) {
                            String promotionId2 = eCUIPromotion3.getPromotionId();
                            C0OUP c0oupDl1 = explainCardViewModel.dl1();
                            if (c0oupDl1 != null) {
                                c0oupDl1.LJII(eCHotAtmosphere, promotionId2);
                            }
                        }
                    }

                    @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                    public final void onSwitchType(ECHotAtmosphere eCHotAtmosphere) {
                        ILiveRoomInfo iLiveRoomInfo2;
                        ECUIPromotion eCUIPromotion3 = eCUIPromotion2;
                        if (eCUIPromotion3 != null) {
                            C0ORO c0oro2 = c0oro;
                            ExplainCardViewModel explainCardViewModel = c0oro2.b;
                            if (explainCardViewModel != null) {
                                iLiveRoomInfo2 = explainCardViewModel.d;
                            } else {
                                iLiveRoomInfo2 = null;
                            }
                            c0oro2.U(eCUIPromotion3, iLiveRoomInfo2, true);
                        }
                    }
                });
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
            @Override // X.C0ORW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(final com.bytedance.android.ec.model.response.ECAtmosphereItem r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "atmosphere"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = r1
                    if (r0 == 0) goto L5b
                    com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
                    X.0ORO r0 = r2
                    com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
                    android.view.View r0 = r0.view()
                    com.bytedance.android.btm.api.model.PageFinder r0 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
                    java.lang.String r4 = r1.getPageId(r0)
                    X.0ORO r0 = r2
                    com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r2 = r0.b
                    if (r2 == 0) goto L5b
                    com.bytedance.android.ec.model.promotion.ECUIPromotion r3 = r1
                    X.0OV6 r0 = r2.g
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.LJIL()
                    r1 = 1
                    if (r0 != r1) goto L5c
                L30:
                    java.lang.String r0 = "promotion"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    r2.Zk1(r4, r1)
                    X.0OML r0 = r2.f6869m
                    com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r2 = com.bytedance.android.ec.common.api.jump.model.BaseParamsKt.orEmpty(r0)
                    java.lang.Class<com.bytedance.android.ec.common.api.jump.model.PromotionParams> r0 = com.bytedance.android.ec.common.api.jump.model.PromotionParams.class
                    kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    com.bytedance.android.ec.common.api.jump.model.PromotionParams$Factory r0 = new com.bytedance.android.ec.common.api.jump.model.PromotionParams$Factory
                    r0.<init>(r3)
                    com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r0 = r2.buildParams(r1, r0)
                    com.bytedance.android.ec.common.api.jump.model.PromotionParams r0 = (com.bytedance.android.ec.common.api.jump.model.PromotionParams) r0
                    if (r0 == 0) goto L5b
                    X.0OKX r1 = new X.0OKX
                    r1.<init>()
                    java.lang.String r0 = "ECAtmosphereShowEvent"
                    X.C0OM5.LIZ(r0, r1)
                L5b:
                    return
                L5c:
                    r1 = 0
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenterV2$getAtmosphereListener$1.LIZ(com.bytedance.android.ec.model.response.ECAtmosphereItem):void");
            }
        });
        if (hotAtmosphere != null && eCUIPromotion.canShowHotAtmosphere()) {
            this.d = eCUIPromotion.getPromotionId();
            eCAtmosphereView.setVisibility(0);
            this.f = true;
            eCAtmosphereView.LIZIZ(hotAtmosphere);
            String str = hotAtmosphere.num;
            if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() <= 0) {
                ExplainCardViewModel explainCardViewModel = this.b;
                if (explainCardViewModel != null && (iLiveRoomInfo = explainCardViewModel.d) != null) {
                    strRoomId = iLiveRoomInfo.roomId();
                } else {
                    strRoomId = null;
                }
                ExplainCardViewModel explainCardViewModel2 = this.b;
                if (explainCardViewModel2 != null && (c0ov6 = explainCardViewModel2.g) != null) {
                    strLJJIIZI = c0ov6.LJJIIZI();
                } else {
                    strLJJIIZI = null;
                }
                C2345511Gks.LIZ(strRoomId, strLJJIIZI, Action.GOODS_CARD_HOT_ATMOSPHERE_DATA_ERR, null);
                return;
            }
            return;
        }
        if (atmosphere != null && eCUIPromotion.canShowOtherAtmosphere()) {
            this.d = eCUIPromotion.getPromotionId();
            eCAtmosphereView.setVisibility(0);
            this.f = true;
            eCAtmosphereView.LIZ(atmosphere);
            return;
        }
        String str2 = this.d;
        if (eCUIPromotion != null) {
            promotionId = eCUIPromotion.getPromotionId();
        }
        if (Intrinsics.areEqual(str2, promotionId) && eCUIPromotion != null && eCUIPromotion.isOnSale()) {
            if (!this.f || !eCUIPromotion.isOnSale()) {
                return;
            }
            eCAtmosphereView.setVisibility(0);
            return;
        }
        eCAtmosphereView.setVisibility(8);
    }

    public final void U(ECUIPromotion eCUIPromotion, ILiveRoomInfo iLiveRoomInfo, boolean z) {
        Map<String, ? extends Map<String, String>> mapInvoke;
        Function0<? extends Map<String, ? extends Map<String, String>>> function0;
        if (!Intrinsics.areEqual(eCUIPromotion.getPromotionId(), this.e) || z) {
            this.e = eCUIPromotion.getPromotionId();
            ExplainCardViewModel explainCardViewModel = this.b;
            C0OV6 c0ov6 = null;
            if (explainCardViewModel != null && (function0 = explainCardViewModel.i) != null) {
                mapInvoke = function0.invoke();
            } else {
                mapInvoke = null;
            }
            ExplainCardViewModel explainCardViewModel2 = this.b;
            if (explainCardViewModel2 != null) {
                c0ov6 = explainCardViewModel2.g;
            }
            C0OM5.LJFF(iLiveRoomInfo, eCUIPromotion, c0ov6, mapInvoke);
        }
    }
}
