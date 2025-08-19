package X;

import Y.ACListenerS63S0100000_26;
import Y.AObjectS141S0100000_1;
import Y.AObjectS164S0100000_26;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.ImMsgPost;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226010hts extends C818150VwQ {
    public final View a;
    public View b;
    public View c;
    public View d;
    public View e;
    public Aweme f;
    public final C1226070hty g;
    public FeedItemFragmentVM h;
    public final AObjectS164S0100000_26 i;
    public final AObjectS141S0100000_1 j;
    public final ViewOnLayoutChangeListenerC1223130hpE k;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        ImMsgPost imMsgPost;
        String aid;
        Fragment fragment;
        QLiveData<Boolean> qLiveData;
        super.unBindSafe();
        Aweme aweme = this.f;
        String eventType = null;
        if (aweme != null && (imMsgPost = aweme.imMsgPost) != null && Integer.valueOf(imMsgPost.uiInfo) != null) {
            IMModuleTag iMModuleTag = IMModuleTag.FORMAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unBindSafe, awemeId = ");
            Aweme aweme2 = this.f;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            this.a.removeOnLayoutChangeListener(this.k);
            FeedItemFragmentVM feedItemFragmentVM = this.h;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.removeObserver(this.j);
            }
            ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                fragment = videoItemParams.fragment;
                eventType = videoItemParams.getEventType();
            } else {
                fragment = null;
            }
            iCleanModeExecutorLJJIIJ.removeHolderCleanObserver(fragment, eventType, this.i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0hpE] */
    public C1226010hts(View mLeftAboveContainer) {
        Intrinsics.checkNotNullParameter(mLeftAboveContainer, "mLeftAboveContainer");
        this.a = mLeftAboveContainer;
        this.g = new C1226070hty(new C1226040htv(new int[]{-3222318, -3418930, 13358287}, new float[]{0.0f, 0.82f, 1.0f}), new C1226040htv(new int[]{12113595, -4794439}, new float[]{0.0f, 0.8f}));
        this.i = new AObjectS164S0100000_26(this, 94);
        this.j = new AObjectS141S0100000_1(this, 51);
        this.k = new View.OnLayoutChangeListener() { // from class: X.0hpE
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int height;
                C1226010hts c1226010hts = this.a;
                if (c1226010hts.f != null) {
                    View view2 = c1226010hts.b;
                    int height2 = 0;
                    if (view2 != null) {
                        height = view2.getHeight();
                    } else {
                        height = 0;
                    }
                    View view3 = c1226010hts.a;
                    if (view3 != null) {
                        height2 = view3.getHeight();
                    }
                    int iRoundToInt = height - height2;
                    float f = 124;
                    if (iRoundToInt < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    View view4 = c1226010hts.d;
                    if (view4 != null) {
                        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = iRoundToInt + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                    }
                }
            }
        };
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        boolean z;
        String aid;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        boolean z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Integer numValueOf;
        boolean z3;
        Fragment fragment;
        String eventType;
        QLiveData<Boolean> qLiveData;
        C1025120cfr c1025120cfr;
        ImMsgPost imMsgPost;
        ImMsgPost imMsgPost2;
        ImMsgPost imMsgPost3;
        Drawable background;
        super.onBindSafe(qModel);
        if (qModel != null && (videoItemParams = this.videoItemParams) != null && (aweme = videoItemParams.getAweme()) != null) {
            this.f = aweme;
            ImMsgPost imMsgPost4 = aweme.imMsgPost;
            int iIntValue = 1;
            if (imMsgPost4 != null) {
                if (imMsgPost4.actionType == 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || (imMsgPost4 != null && imMsgPost4.actionType == 4)) {
                    FeedItemFragmentVM feedItemFragmentVM = null;
                    if (imMsgPost4 != null && Integer.valueOf(imMsgPost4.uiInfo) != null) {
                        IMModuleTag iMModuleTag = IMModuleTag.FORMAT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onBindSafe, awemeId = ");
                        Aweme aweme2 = this.f;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        sb.append(aid);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        if (iAwemeServiceLJIJI != null) {
                            iAwemeServiceLJIJI.LLIIIZ(this.f);
                        }
                        View view = getView();
                        if (view != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_x_res_0x7f0a459a);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View view2 = getView();
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_w_res_0x7f0a4599);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        Integer numLJ = C0FXG.LJ(IMMsgPublishConfigSetting.LIZJ().LJI());
                        if (numLJ != null) {
                            int iIntValue2 = numLJ.intValue();
                            View view3 = this.c;
                            if (view3 != null && (background = view3.getBackground()) != null) {
                                if (!(background instanceof GradientDrawable)) {
                                    background = null;
                                }
                                GradientDrawable gradientDrawable = (GradientDrawable) background;
                                if (gradientDrawable != null) {
                                    gradientDrawable.setColor(iIntValue2);
                                }
                            }
                        }
                        View view4 = getView();
                        if (view4 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2df_res_0x7f0ab894);
                        } else {
                            textView = null;
                        }
                        Aweme aweme3 = this.f;
                        if (aweme3 != null && (imMsgPost3 = aweme3.imMsgPost) != null && imMsgPost3.actionType == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (textView != null) {
                                textView.setText(getView().getContext().getString(R.string.__res_0x7f113f99));
                            }
                        } else if (textView != null) {
                            textView.setText(getView().getContext().getString(R.string.__res_0x7f113f99));
                        }
                        View view5 = getView();
                        if (view5 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.b9m);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        }
                        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View view6 = getView();
                        if (view6 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0zi_res_0x7f0aaf7e);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                        }
                        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        Aweme aweme4 = this.f;
                        if (aweme4 != null && (imMsgPost2 = aweme4.imMsgPost) != null) {
                            numValueOf = Integer.valueOf(imMsgPost2.uiInfo);
                        } else {
                            numValueOf = null;
                        }
                        Aweme aweme5 = this.f;
                        if (aweme5 != null && (imMsgPost = aweme5.imMsgPost) != null && imMsgPost.actionType == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            View view7 = this.e;
                            if (view7 != null) {
                                view7.setVisibility(8);
                            }
                            View view8 = this.d;
                            if (view8 != null) {
                                view8.setVisibility(8);
                            }
                        } else {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            }
                            C1226020htt c1226020htt = (C1226020htt) ((Map) IMMsgPublishConfigSetting.LJ.getValue()).get(String.valueOf(iIntValue));
                            if (c1226020htt == null) {
                                c1226020htt = IMMsgPublishConfigSetting.LJFF;
                            }
                            if (numValueOf == null) {
                                View view9 = this.e;
                                if (view9 != null) {
                                    view9.setVisibility(8);
                                }
                                View view10 = this.d;
                                if (view10 != null) {
                                    view10.setVisibility(8);
                                }
                            } else {
                                View view11 = this.e;
                                if (view11 != null) {
                                    view11.setVisibility(0);
                                }
                                View view12 = this.d;
                                if (view12 != null) {
                                    view12.setVisibility(0);
                                }
                                T(this.d, c1226020htt.LIZ(), new ALambdaS857S0100000_26(this, 343));
                                T(this.e, c1226020htt.LIZIZ(), new ALambdaS857S0100000_26(this, 344));
                            }
                        }
                        View view13 = this.c;
                        if (view13 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, new ACListenerS63S0100000_26(this, 24));
                        }
                        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
                        VideoItemParams videoItemParams2 = this.videoItemParams;
                        if (videoItemParams2 != null) {
                            fragment = videoItemParams2.fragment;
                            eventType = videoItemParams2.getEventType();
                        } else {
                            fragment = null;
                            eventType = null;
                        }
                        iCleanModeExecutorLJJIIJ.observeHolderClean(fragment, eventType, this.i);
                        this.a.addOnLayoutChangeListener(this.k);
                        if (this.h == null) {
                            VideoItemParams videoItemParams3 = this.videoItemParams;
                            if (videoItemParams3 != null && (c1025120cfr = videoItemParams3.feedItemFragment) != null) {
                                feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
                            }
                            this.h = feedItemFragmentVM;
                        }
                        FeedItemFragmentVM feedItemFragmentVM2 = this.h;
                        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
                            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                            qLiveData.observe(feedItemFragment, this.j);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(android.view.View r5, X.C1226030htu r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
        /*
            r4 = this;
            r3 = 0
            if (r6 != 0) goto L24
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FORMAT
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setMaskViewBg, maskConfig is null, awemeId = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.f
            if (r0 == 0) goto L16
            java.lang.String r3 = r0.getAid()
        L16:
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            r7.invoke()
            return
        L24:
            java.util.List r1 = r6.LIZ()
            if (r1 == 0) goto L4d
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L39:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = X.C0FXG.LJ(r0)
            r2.add(r0)
            goto L39
        L4d:
            r2 = r3
            goto L59
        L4f:
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r2)
            if (r0 == 0) goto L4d
            int[] r2 = kotlin.collections.CollectionsKt.toIntArray(r0)
        L59:
            java.util.List r0 = r6.LIZIZ()
            if (r0 == 0) goto L78
            float[] r1 = kotlin.collections.CollectionsKt.toFloatArray(r0)
        L63:
            if (r2 == 0) goto L7a
            int r0 = r2.length
            if (r0 == 0) goto L7a
            if (r1 == 0) goto L7a
            int r0 = r1.length
            if (r0 == 0) goto L7a
            if (r5 == 0) goto L77
            X.0Wkj r0 = new X.0Wkj
            r0.<init>(r2, r1)
            r5.setBackground(r0)
        L77:
            return
        L78:
            r1 = r3
            goto L63
        L7a:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FORMAT
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setMaskViewBg, topColor or topLocations is null, awemeId = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.f
            if (r0 == 0) goto L8d
            java.lang.String r3 = r0.getAid()
        L8d:
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            r7.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1226010hts.T(android.view.View, X.0htu, kotlin.jvm.functions.Function0):void");
    }
}
