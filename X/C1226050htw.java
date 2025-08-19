package X;

import Y.ACListenerS63S0100000_26;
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
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0htw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226050htw extends C818150VwQ {
    public final View a;
    public View b;
    public View c;
    public View d;
    public View e;
    public Aweme f;
    public final C1226070hty g;
    public FeedItemFragmentVM h;
    public final AObjectS164S0100000_26 i;
    public final AObjectS164S0100000_26 j;
    public final ViewOnLayoutChangeListenerC1226060htx k;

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
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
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

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0htx] */
    public C1226050htw(View leftAboveContainer) {
        Intrinsics.checkNotNullParameter(leftAboveContainer, "leftAboveContainer");
        this.a = leftAboveContainer;
        this.g = new C1226070hty(new C1226040htv(new int[]{-3222318, -3418930, 13358287}, new float[]{0.0f, 0.82f, 1.0f}), new C1226040htv(new int[]{12113595, -4794439}, new float[]{0.0f, 0.8f}));
        this.i = new AObjectS164S0100000_26(this, 95);
        this.j = new AObjectS164S0100000_26(this, 96);
        this.k = new View.OnLayoutChangeListener() { // from class: X.0htx
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int height;
                C1226050htw c1226050htw = this.a;
                if (c1226050htw.f != null) {
                    View view2 = c1226050htw.b;
                    int height2 = 0;
                    if (view2 != null) {
                        height = view2.getHeight();
                    } else {
                        height = 0;
                    }
                    View view3 = c1226050htw.a;
                    if (view3 != null) {
                        height2 = view3.getHeight();
                    }
                    int iRoundToInt = height - height2;
                    float f = 124;
                    if (iRoundToInt < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    View view4 = c1226050htw.d;
                    if (view4 != null) {
                        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt;
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                    }
                    View view5 = c1226050htw.c;
                    if (view5 != null) {
                        LayoutParamsExtKt.setLayoutMarginBottom(view5, iRoundToInt + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            }
        };
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String aid;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Integer numValueOf;
        int iIntValue;
        Fragment fragment;
        String eventType;
        QLiveData<Boolean> qLiveData;
        C1025120cfr c1025120cfr;
        ImMsgPost imMsgPost;
        TextView textView;
        Drawable background;
        super.onBindSafe(qModel);
        if (qModel != null && (videoItemParams = this.videoItemParams) != null && (aweme = videoItemParams.getAweme()) != null) {
            this.f = aweme;
            ImMsgPost imMsgPost2 = aweme.imMsgPost;
            FeedItemFragmentVM feedItemFragmentVM = null;
            if (imMsgPost2 != null && Integer.valueOf(imMsgPost2.uiInfo) != null) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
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
                if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2df_res_0x7f0ab894)) != null) {
                    String strLJII = IMMsgPublishConfigSetting.LIZJ().LJII();
                    if (strLJII == null) {
                        strLJII = "点击进群";
                    }
                    textView.setText(strLJII);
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
                Aweme aweme3 = this.f;
                if (aweme3 != null && (imMsgPost = aweme3.imMsgPost) != null) {
                    numValueOf = Integer.valueOf(imMsgPost.uiInfo);
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 1;
                }
                C1226020htt c1226020htt = (C1226020htt) ((Map) IMMsgPublishConfigSetting.LJ.getValue()).get(String.valueOf(iIntValue));
                if (c1226020htt == null) {
                    c1226020htt = IMMsgPublishConfigSetting.LJFF;
                }
                U(this.d, c1226020htt.LIZ(), new ALambdaS857S0100000_26(this, 345));
                U(this.e, c1226020htt.LIZIZ(), new ALambdaS857S0100000_26(this, 346));
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (!platformAbility.getPad().isPad() && !platformAbility.getPad().isFoldDevice()) {
                    View view7 = this.c;
                    if (view7 != null) {
                        view7.setBackgroundResource(R.drawable.im_common_feed_bg_group_entrance);
                    }
                    View view8 = this.d;
                    if (view8 != null) {
                        view8.setVisibility(0);
                    }
                    View view9 = this.e;
                    if (view9 != null) {
                        view9.setVisibility(0);
                    }
                } else {
                    View view10 = this.c;
                    if (view10 != null) {
                        view10.setBackgroundResource(R.drawable.im_common_feed_bg_group_entrance_pad);
                    }
                    View view11 = this.d;
                    if (view11 != null) {
                        view11.setVisibility(8);
                    }
                    View view12 = this.e;
                    if (view12 != null) {
                        view12.setVisibility(8);
                    }
                }
                View view13 = this.c;
                if (view13 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, new ACListenerS63S0100000_26(this, 25));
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

    public final void T(String str, boolean z) {
        Aweme aweme;
        ImMsgPost imMsgPost;
        String eventType;
        String eventType2;
        Aweme aweme2;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (imMsgPost = aweme.imMsgPost) != null) {
            long j = imMsgPost.conversationShortId;
            String str2 = imMsgPost.conversationType;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            VideoItemParams videoItemParams2 = this.videoItemParams;
            String aid = null;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            VideoItemParams videoItemParams3 = this.videoItemParams;
            if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("btn_name", "enter_group");
            eventMapBuilderNewBuilder.appendParam("group_category", 2);
            eventMapBuilderNewBuilder.appendParam("chat_type", str2);
            eventMapBuilderNewBuilder.appendParam("conversation_id", j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feed.group.presenter.FeedEnterGroupEntrancePresenter", "com.ss.android.ugc.aweme.im.feed.group.presenter.FeedEnterGroupEntrancePresenter", "mobEvent", "(Ljava/lang/String;Z)V", "0");
            if (!z) {
                return;
            }
            InterfaceC1836900xnB interfaceC1836900xnBLIZIZ = C1838840xqJ.LIZIZ.LIZIZ();
            VideoItemParams videoItemParams4 = this.videoItemParams;
            if (videoItemParams4 == null || (eventType2 = videoItemParams4.getEventType()) == null) {
                eventType2 = "";
            }
            interfaceC1836900xnBLIZIZ.LIZ(eventType2, "group_message_publish", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("conversation_id", String.valueOf(j)), TuplesKt.to("group_category", "2")));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(android.view.View r6, X.C1226030htu r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r5 = this;
            r4 = 0
            if (r7 != 0) goto L24
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MSG_PUBLISH
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setMaskViewBg, maskConfig is null, awemeId = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.f
            if (r0 == 0) goto L16
            java.lang.String r4 = r0.getAid()
        L16:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            r8.invoke()
            return
        L24:
            java.util.List r1 = r7.LIZ()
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
            r3 = r4
            goto L59
        L4f:
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r2)
            if (r0 == 0) goto L4d
            int[] r3 = kotlin.collections.CollectionsKt.toIntArray(r0)
        L59:
            java.util.List r0 = r7.LIZIZ()
            if (r0 == 0) goto L7c
            float[] r2 = kotlin.collections.CollectionsKt.toFloatArray(r0)
        L63:
            if (r3 == 0) goto L7e
            int r0 = r3.length
            if (r0 == 0) goto L7e
            if (r2 == 0) goto L7e
            int r0 = r2.length
            if (r0 == 0) goto L7e
            int r1 = r3.length
            int r0 = r2.length
            if (r1 != r0) goto L7e
            if (r6 == 0) goto L7b
            X.0Wkj r0 = new X.0Wkj
            r0.<init>(r3, r2)
            r6.setBackground(r0)
        L7b:
            return
        L7c:
            r2 = r4
            goto L63
        L7e:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MSG_PUBLISH
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setMaskViewBg, topColor or topLocations is null, awemeId = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.f
            if (r0 == 0) goto L91
            java.lang.String r4 = r0.getAid()
        L91:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            r8.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1226050htw.U(android.view.View, X.0htu, kotlin.jvm.functions.Function0):void");
    }
}
