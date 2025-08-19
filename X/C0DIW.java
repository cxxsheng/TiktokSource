package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils;
import com.bytedance.android.shopping.feed.repository.api.ReqFeedbackPanelDataViewType;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feedbackpanel.FeedbackPanelDialog;
import com.bytedance.android.shopping.widget.RemoteRoundImageView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0DIW, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIW extends RecyclerView.Adapter<C341030DIk> {
    public List<? extends ECUrlModel> a;
    public C0DE8 b;
    public ECUrlModel c;
    public C0DJM d;
    public Integer e;
    public Integer f;
    public final C340940DIb g = new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DIb
        {
            super(null, "bind_product_flow_card", 1);
        }

        @Override // X.AbstractViewOnClickListenerC324150CgU
        public final void LIZ(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            C0DJM c0djm = this.g.d;
            if (c0djm != null) {
                Object tag = v.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                ((Integer) tag).intValue();
                c0djm.LIZ(v);
            }
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<? extends ECUrlModel> list = this.a;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return 0 + size + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 2) {
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C340980DIf(companion.get(context).getView(R.layout.__res_0x7f0d0ca9, parent, false));
            }
            ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new C341040DIl(companion2.get(context2).getView(R.layout.__res_0x7f0d34f6, parent, false));
        }
        ShoppingAsyncInflater.Companion companion3 = ShoppingAsyncInflater.Companion;
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        View view = companion3.get(context3).getView(R.layout.__res_0x7f0d0df5, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.g);
        return new C0DIV(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final ECUrlModel eCUrlModel;
        List<String> urlList;
        ECUrlModel eCUrlModel2;
        List<String> urlList2;
        C341030DIk bannerHolder = (C341030DIk) viewHolder;
        Intrinsics.checkNotNullParameter(bannerHolder, "bannerHolder");
        if (bannerHolder instanceof C0DIV) {
            List<? extends ECUrlModel> list = this.a;
            if (list != null) {
                eCUrlModel = list.get(i);
            } else {
                eCUrlModel = null;
            }
            final C0DIV c0div = (C0DIV) bannerHolder;
            ECUrlModel eCUrlModel3 = this.c;
            Integer num = this.f;
            Integer num2 = this.e;
            final C0DE8 c0de8 = this.b;
            c0div.g.setVisibility(8);
            c0div.h.setVisibility(8);
            View view = c0div.e;
            if (view != null) {
                AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
                accessibilityDelegateCompatImpl.b = "商品大图";
                ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c0div.e, new View.OnLongClickListener() { // from class: X.0DDV
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C0DDV.class.getName());
                    return LIZ(this, view2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v10, types: [X.0DDa] */
                /* JADX WARN: Type inference failed for: r0v21, types: [X.0DDc] */
                /* JADX WARN: Type inference failed for: r1v9, types: [T, com.bytedance.android.shopping.feedbackpanel.FeedbackPanelDialog] */
                public static boolean LIZ(C0DDV c0ddv, View view2) {
                    String imgSearchSchema;
                    String firstUrl;
                    String strLIZJ;
                    Fragment fragment;
                    FragmentManager fragmentManager;
                    Promotion promotionLJFF;
                    PromotionProductStruct promotionInfo;
                    PromotionProductExtraStruct extraInfo;
                    String simpleName;
                    String firstUrl2 = null;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0ddv.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.MainCardImageBannerHolder$bind$2", "com_bytedance_android_shopping_inflow_view_MainCardImageBannerHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    final C0DIV c0div2 = c0div;
                    final C0DE8 c0de82 = c0de8;
                    final ECUrlModel eCUrlModel4 = eCUrlModel;
                    c0div2.getClass();
                    if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null) {
                        imgSearchSchema = extraInfo.getImgSearchSchema();
                    } else {
                        imgSearchSchema = null;
                    }
                    if (c0de82 != null && imgSearchSchema != null && imgSearchSchema.length() != 0) {
                        if (C0DCA.LJ() == 1) {
                            C0DDY c0ddy = FeedbackBoardDataUtils.LIZ;
                            FeedbackBoardDataUtils.LJFF(ReqFeedbackPanelDataViewType.VIDEO_INNER_FLOW.getType());
                            final C0DDY c0ddyLIZ = FeedbackBoardDataUtils.LIZ();
                            if (c0ddyLIZ != 0) {
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                final boolean zIsPlaying = C340300DFp.LIZIZ.isPlaying();
                                Context context = c0div2.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                final C0DDH c0ddh = new C0DDH(context);
                                if (eCUrlModel4 != null) {
                                    firstUrl2 = eCUrlModel4.getFirstUrl();
                                }
                                View itemView = c0div2.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                c0ddh.LIZ(c0de82, firstUrl2, itemView, new C0DDI() { // from class: X.0DDc
                                    @Override // X.C0DDI
                                    public final void onClick() {
                                        InterfaceC339660DDd interfaceC339660DDd = objectRef2.element;
                                        if (interfaceC339660DDd != null) {
                                            interfaceC339660DDd.panelDismiss();
                                        }
                                    }
                                });
                                C0DDZ c0ddzLIZ = c0ddyLIZ.LIZ();
                                if (c0ddzLIZ == null || (strLIZJ = c0ddzLIZ.LIZJ()) == null) {
                                    strLIZJ = "";
                                }
                                C0DDX c0ddx = new C0DDX(strLIZJ, (int) (ScreenUtils.getScreenHeight(c0div2.itemView.getContext()) * 0.51d), FeedbackBoardDataUtils.LIZIZ(c0ddyLIZ));
                                C0DUL c0dul = new C0DUL() { // from class: X.0DDf
                                    @Override // X.C0DUL
                                    public final void onResume() {
                                        C340300DFp.LIZIZ.pauseVideoPlaying(c0div2.itemView);
                                    }

                                    @Override // X.C0DUL
                                    public final void onPanelShow() {
                                        String firstUrl3;
                                        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                                        C0DE8 c0de83 = c0de82;
                                        ECUrlModel eCUrlModel5 = eCUrlModel4;
                                        Map<String, String> mapLIZ = null;
                                        if (eCUrlModel5 != null) {
                                            firstUrl3 = eCUrlModel5.getFirstUrl();
                                        } else {
                                            firstUrl3 = null;
                                        }
                                        C0DDZ c0ddzLIZ2 = c0ddyLIZ.LIZ();
                                        if (c0ddzLIZ2 != null) {
                                            mapLIZ = c0ddzLIZ2.LIZ();
                                        }
                                        feedProductEventTracker.getClass();
                                        FeedProductEventTracker.LJJI("inflow_price_feedback_panel_show", c0de83, firstUrl3, "c398849.d0", mapLIZ, null);
                                        C340300DFp.LIZIZ.pauseVideoPlaying(c0div2.itemView);
                                    }

                                    @Override // X.C0DUL
                                    public final void LIZJ(FrameLayout frameLayout) {
                                        frameLayout.addView(c0ddh);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // X.C0DUL
                                    public final void LIZIZ(ConstraintLayout constraintLayout) {
                                        if (constraintLayout != 0) {
                                            constraintLayout.setBackgroundResource(R.color.__res_0x7f060183);
                                            constraintLayout.setAlpha(0.0f);
                                        }
                                        objectRef.element = constraintLayout;
                                    }

                                    @Override // X.C0DUL
                                    public final void LJ(float f) {
                                        c0ddh.setAlpha(f);
                                        ConstraintLayout constraintLayout = objectRef.element;
                                        if (constraintLayout != null) {
                                            constraintLayout.setAlpha(f);
                                        }
                                    }

                                    @Override // X.C0DUL
                                    public final void LIZLLL(boolean z) {
                                        ProductFeedViewModel productFeedViewModel;
                                        if (zIsPlaying) {
                                            if (C0DCR.LIZ()) {
                                                if (!z && (productFeedViewModel = c0de82.LJIJ) != null && productFeedViewModel.w) {
                                                    C340300DFp c340300DFp = C340300DFp.LIZIZ;
                                                    c340300DFp.recoverAudio();
                                                    c340300DFp.recoverVideo();
                                                }
                                            } else if (z) {
                                                C340300DFp c340300DFp2 = C340300DFp.LIZIZ;
                                                c340300DFp2.recoverAudio();
                                                c340300DFp2.recoverVideo();
                                            }
                                        }
                                        objectRef.element = null;
                                        objectRef2.element = null;
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:22:0x004a A[PHI: r7
                                      0x004a: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:21:0x0048, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
                                    @Override // X.C0DUL
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void LIZ(java.lang.String r11) {
                                        /*
                                            r10 = this;
                                            java.lang.String r0 = "uniqueKey"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                                            X.0DDY r0 = com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LIZ
                                            X.0DDY r0 = r1
                                            X.0DDg r3 = com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LIZJ(r11, r0)
                                            r9 = 0
                                            if (r3 == 0) goto Lb0
                                            java.util.Map r1 = r3.LIZLLL()
                                        L14:
                                            X.0DDY r0 = r1
                                            X.0DDZ r0 = r0.LIZ()
                                            if (r0 == 0) goto Lad
                                            java.util.Map r0 = r0.LIZ()
                                        L20:
                                            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
                                            r8.<init>()
                                            if (r1 == 0) goto L2a
                                            r8.putAll(r1)
                                        L2a:
                                            if (r0 == 0) goto L2f
                                            r8.putAll(r0)
                                        L2f:
                                            com.bytedance.android.shopping.feed.event.FeedProductEventTracker r1 = com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LIZ
                                            java.lang.String r4 = "inflow_price_feedback_panel_click"
                                            X.0DE8 r5 = r2
                                            com.bytedance.android.ec.model.ECUrlModel r0 = r3
                                            if (r0 == 0) goto Lab
                                            java.lang.String r6 = r0.getFirstUrl()
                                        L3d:
                                            java.lang.String r2 = ""
                                            if (r3 == 0) goto L47
                                            java.lang.String r7 = r3.LIZ()
                                            if (r7 != 0) goto L4a
                                        L47:
                                            r7 = r2
                                            if (r3 == 0) goto L4e
                                        L4a:
                                            java.lang.String r9 = r3.LIZIZ()
                                        L4e:
                                            r1.getClass()
                                            com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJJI(r4, r5, r6, r7, r8, r9)
                                            X.0DDY r0 = r1
                                            java.lang.String r5 = com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LIZLLL(r11, r0)
                                            r4 = 0
                                            if (r5 == 0) goto L73
                                            int r0 = r5.length()
                                            if (r0 == 0) goto L73
                                            X.0DIV r0 = r6
                                            android.view.View r0 = r0.itemView
                                            android.content.Context r1 = r0.getContext()
                                            java.lang.String r0 = "getContext(...)"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                            X.C1742606lJ.LIZ(r1, r5, r4)
                                        L73:
                                            if (r3 == 0) goto L9f
                                            java.lang.String r0 = r3.LJFF()
                                            if (r0 == 0) goto L9f
                                            int r0 = r0.length()
                                            if (r0 == 0) goto L9f
                                            X.0DE8 r0 = r4
                                            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r0.LJFF()
                                            if (r0 == 0) goto L9c
                                            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.getPromotionInfo()
                                            if (r0 == 0) goto L9c
                                            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
                                            if (r0 == 0) goto L9c
                                            java.lang.String r0 = r0.getProductId()
                                            if (r0 == 0) goto L9c
                                            r2 = r0
                                        L9c:
                                            com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LJ(r3, r2)
                                        L9f:
                                            kotlin.jvm.internal.Ref$ObjectRef<X.0DDd> r0 = r5
                                            T r0 = r0.element
                                            X.0DDd r0 = (X.InterfaceC339660DDd) r0
                                            if (r0 == 0) goto Laa
                                            r0.panelDismiss()
                                        Laa:
                                            return
                                        Lab:
                                            r6 = r9
                                            goto L3d
                                        Lad:
                                            r0 = r9
                                            goto L20
                                        Lb0:
                                            r1 = r9
                                            goto L14
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C339680DDf.LIZ(java.lang.String):void");
                                    }
                                };
                                ?? feedbackPanelDialog = new FeedbackPanelDialog();
                                feedbackPanelDialog.bind(c0ddx, c0dul);
                                ProductFeedViewModel productFeedViewModel = c0de82.LJIJ;
                                if (productFeedViewModel != null && (fragment = productFeedViewModel.g) != null && (fragmentManager = fragment.getFragmentManager()) != null) {
                                    feedbackPanelDialog.panelShow(fragmentManager);
                                }
                                objectRef2.element = feedbackPanelDialog;
                            }
                            firstUrl2 = c0ddyLIZ;
                        } else {
                            c0div2.h.setVisibility(0);
                            C0DD9 c0dd9 = new C0DD9(c0div2.i, new C0DDB() { // from class: X.0DDa
                                @Override // X.C0DDB
                                public final void LIZ() {
                                    c0div2.h.setVisibility(8);
                                }
                            });
                            if (eCUrlModel4 != null) {
                                firstUrl = eCUrlModel4.getFirstUrl();
                            } else {
                                firstUrl = null;
                            }
                            c0dd9.LJ(c0de82, firstUrl);
                        }
                    }
                    boolean z = true;
                    if (C0DCA.LJ() != 1 ? imgSearchSchema == null || imgSearchSchema.length() == 0 : imgSearchSchema == null || imgSearchSchema.length() == 0 || firstUrl2 == null) {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            ECDraweeView eCDraweeView = c0div.a;
            C1886380z4z c1886380z4z = new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner");
            c1886380z4z.recordBizCategory("ec_goods_feed_enable_preconnect", Integer.valueOf(!ECSettingKeys.getEC_INFLOW_ENABLE_PRECONNECT().isEmpty() ? 1 : 0));
            ImageExtensionsKt.LJJIIZ(eCDraweeView, c1886380z4z);
            c0div.d.setVisibility(0);
            C0OL7 c0ol7 = new C0OL7(eCUrlModel, C0DGL.LIZ());
            c0ol7.LIZIZ(24, 2);
            c0ol7.LIZ(c0div.c);
            if (num2 != null) {
                int iIntValue = num2.intValue();
                c0div.b.getLayoutParams().width = iIntValue;
                c0div.b.getLayoutParams().height = iIntValue;
            }
            if (num != null) {
                int iIntValue2 = num.intValue();
                ViewGroup.LayoutParams layoutParams = c0div.e.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = iIntValue2;
                }
                c0div.e.requestLayout();
            }
            ECDraweeView eCDraweeView2 = c0div.a;
            C1886380z4z c1886380z4zLIZ = C0DGL.LIZ();
            List<String> urlList3 = null;
            if (eCUrlModel != null) {
                urlList = eCUrlModel.getUrlList();
            } else {
                urlList = null;
            }
            ImagePosition imagePosition = ImagePosition.GOODS_HEADER;
            ImageHelper.LIZIZ(eCDraweeView2, eCUrlModel, c1886380z4zLIZ, null, null, null, new C331150Crm((List) urlList, imagePosition.getValue(), (Function0) null, false, 28));
            if (i == 0) {
                if (eCUrlModel3 != null && (urlList2 = eCUrlModel3.getUrlList()) != null && (!urlList2.isEmpty())) {
                    c0div.f.setVisibility(0);
                    RemoteRoundImageView remoteRoundImageView = c0div.f;
                    C1886380z4z c1886380z4zLIZ2 = C0DGL.LIZ();
                    if (eCUrlModel != null) {
                        urlList3 = eCUrlModel.getUrlList();
                    }
                    ImageHelper.LIZIZ(remoteRoundImageView, eCUrlModel3, c1886380z4zLIZ2, null, null, null, new C331150Crm((List) urlList3, imagePosition.getValue(), (Function0) null, false, 28));
                } else {
                    c0div.f.setVisibility(8);
                }
                c0div.i2(c0de8);
            }
            List<? extends ECUrlModel> list2 = this.a;
            if (list2 != null && (eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list2, i + 1)) != null) {
                ImageHelper.LJIIIIZZ(eCUrlModel2, C0DGL.LIZ());
            }
        }
        bannerHolder.itemView.setTag(Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C341030DIk holder = (C341030DIk) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        boolean z = false;
        if (!payloads.isEmpty()) {
            for (Object obj : payloads) {
                if ((obj instanceof String) && Intrinsics.areEqual("updateGoodPriceStrip", obj) && (holder instanceof C0DIV) && i == 0) {
                    ((C0DIV) holder).i2(this.b);
                    z = true;
                }
            }
            if (z) {
                return;
            }
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
