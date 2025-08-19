package X;

import X.C1340180ks1;
import X.C1340210ks4;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.0ks1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340180ks1 extends FrameLayout {
    public final FrameLayout a;
    public final DmtTextView b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final SimpleDraweeView f;
    public final View g;
    public Function1<? super String, Unit> h;
    public final int i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f3230m;
    public String n;
    public String o;
    public NewFaceStickerBean p;
    public C1340210ks4 q;
    public final boolean r;
    public int s;

    public final Function1<String, Unit> getMDislikeSwapListener() {
        return this.h;
    }

    public final int getMHeight() {
        return this.s;
    }

    public final void LIZIZ() {
        NewFaceStickerBean newFaceStickerBean = this.p;
        if (newFaceStickerBean == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        Function1<? super String, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(newFaceStickerBean.id);
        }
        String str = newFaceStickerBean.id;
        int i = this.f3230m;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_req_id", RecommendFeedStickerCardManager.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        eventMapBuilderNewBuilder.appendParam("impr_position", i);
        eventMapBuilderNewBuilder.appendParam("card_position", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_prop_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "mobPropClose", "(Ljava/lang/String;I)V", "0");
    }

    public final void setMDislikeSwapListener(Function1<? super String, Unit> function1) {
        this.h = function1;
    }

    public final void setMHeight(int i) {
        this.s = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1340180ks1(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d10c8, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f8t);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f8q);
        this.a = frameLayout;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cp5);
        this.b = dmtTextView;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y21);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4p);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_l_res_0x7f0a7268);
        this.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nr4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
        this.r = LargeFontModeService.LIZ().isLargeFontMode();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2002));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2003));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0ks2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1340180ks1 c1340180ks1 = this.a;
                View view = c1340180ks1.g;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = (int) (c1340180ks1.getMHeight() * 1.9407895f);
                layoutParams.height = c1340180ks1.getMHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                SmartImageView smartImageView = this.a.c;
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                layoutParams2.width = (int) ((r6.getMHeight() / UIUtils.dip2Px(smartImageView.getContext(), 152.0f)) * UIUtils.dip2Px(smartImageView.getContext(), 72.0f));
                layoutParams2.height = (int) ((r6.getMHeight() / UIUtils.dip2Px(smartImageView.getContext(), 152.0f)) * UIUtils.dip2Px(smartImageView.getContext(), 72.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                C1340180ks1 c1340180ks12 = this.a;
                if (c1340180ks12.r) {
                    c1340180ks12.d.setTextSize(20.0f);
                    this.a.e.setTextSize(17.0f);
                    this.a.b.setTextSize(18.0f);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 2001));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L7b
            int r0 = r7.getAction()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r1 = 0
            r2 = 1
            if (r3 == 0) goto L7b
            int r0 = r3.intValue()
            if (r0 != r2) goto L25
            boolean r0 = r6.l
            if (r0 == 0) goto L7b
            r6.l = r1
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L9f
            boolean r5 = r0.booleanValue()
            goto L80
        L25:
            int r0 = r3.intValue()
            if (r0 != 0) goto L3e
            r6.l = r1
            float r0 = r7.getRawX()
            r6.j = r0
            float r0 = r7.getRawY()
            r6.k = r0
            boolean r2 = super.onTouchEvent(r7)
            goto L1a
        L3e:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L7b
            boolean r0 = r6.l
            if (r0 != 0) goto L6d
            float r1 = r7.getRawX()
            float r0 = r6.j
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.i
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L6d
            float r1 = r7.getRawY()
            float r0 = r6.k
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.i
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7b
        L6d:
            boolean r0 = r6.l
            if (r0 != 0) goto L78
            r0 = 3
            r7.setAction(r0)
            super.onTouchEvent(r7)
        L78:
            r6.l = r2
            goto L1a
        L7b:
            boolean r2 = super.onTouchEvent(r7)
            goto L1a
        L80:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L92
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L92
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9e
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L92
            return r5
        L92:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fa.st.v.FeedStickerSmallCardView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_familiar_sticker_view_FeedStickerSmallCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9e:
            return r5
        L9f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1340180ks1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(View view) {
        String strLIZIZ;
        boolean z;
        NewFaceStickerBean newFaceStickerBean = this.p;
        if (newFaceStickerBean != null) {
            final String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final int i = this.f3230m;
            if (!NoDoubleClickUtils.isDoubleClick(view)) {
                String str = newFaceStickerBean.id;
                if (str == null) {
                    str = "";
                }
                if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    asyncService.withDialog(context);
                    final String str2 = str;
                    asyncService.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.sticker.view.FeedStickerSmallCardView$enterPublish$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                            String strLIZIZ2;
                            IExternalService execute = iExternalService;
                            Intrinsics.checkNotNullParameter(execute, "$this$execute");
                            execute.recordWatchService().startRecord();
                            execute.monitorService().provideAVPerformance().start("av_video_record_init", "clickRecordBtn");
                            if (execute.publishService().checkIsAlreadyPublished(this.this$0.getContext())) {
                                final C1340180ks1 c1340180ks1 = this.this$0;
                                String str3 = string;
                                String str4 = str2;
                                long j = jCurrentTimeMillis;
                                int i2 = i;
                                c1340180ks1.getClass();
                                final RecordConfig.Builder builder = new RecordConfig.Builder();
                                builder.createType("use_sticker");
                                builder.sticker(str4);
                                builder.creationId(str3);
                                builder.prepareFilter(true);
                                builder.enterFrom("homepage_familiar");
                                builder.enterMethod("click_template");
                                builder.fromMain(true);
                                builder.startRecordTime(j);
                                builder.shootWay("prop_card");
                                builder.shootEntrance("prop_card");
                                builder.isDefaultProp(0);
                                builder.templateType("prop_card");
                                builder.propReqId(RecommendFeedStickerCardManager.LJIIIZ);
                                builder.propList(str4);
                                builder.propCardPosition(i2);
                                C1340210ks4 c1340210ks4 = c1340180ks1.q;
                                if (c1340210ks4 != null && (strLIZIZ2 = c1340210ks4.LIZIZ()) != null) {
                                    builder.rpCouponId(strLIZIZ2);
                                }
                                Context context2 = c1340180ks1.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                execute.asyncService(context2, "direct_shoot", new SimpleServiceLoadCallback() { // from class: X.0krI
                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onLoad(AsyncAVService service, long j2) {
                                        Intrinsics.checkNotNullParameter(service, "service");
                                        builder.decompressTime(j2);
                                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                                        C19889512l8.LIZ.getClass();
                                        C19889512l8.LIZ("start_record_async");
                                        Context context3 = c1340180ks1.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                        iRecordServiceRecordService.startRecord(context3, builder.build());
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            String str3 = newFaceStickerBean.id;
            int i2 = this.f3230m;
            C1340210ks4 c1340210ks4 = this.q;
            if (c1340210ks4 != null) {
                strLIZIZ = c1340210ks4.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            C1340170ks0.LIZIZ(i2, str3, string, !z);
            String str4 = newFaceStickerBean.id;
            int i3 = this.f3230m;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("prop_req_id", RecommendFeedStickerCardManager.LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("prop_id", str4);
            eventMapBuilderNewBuilder.appendParam("impr_position", i3);
            eventMapBuilderNewBuilder.appendParam("card_position", i3);
            eventMapBuilderNewBuilder.appendParam("prop_selected_from", "prop_card");
            eventMapBuilderNewBuilder.appendParam("shoot_way", "prop_card");
            eventMapBuilderNewBuilder.appendParam("creation_id", string);
            eventMapBuilderNewBuilder.appendParam("enter_from", "prop_card");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_prop_card");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "mobPropClick", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
            int i4 = this.f3230m;
            if (i4 > 1) {
                String str5 = newFaceStickerBean.id;
                String str6 = this.o;
                String str7 = this.n;
                int i5 = i4 - 1;
                String str8 = RecommendFeedStickerCardManager.LJIIIZ;
                String str9 = "prop_card";
                for (int i6 = 1; i6 < i5; i6++) {
                    str9 = str9 + ",prop_card";
                    str8 = str8 + ',' + RecommendFeedStickerCardManager.LJIIIZ;
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("prop_req_id", str8);
                eventMapBuilderNewBuilder2.appendParam("prop_selected_from", str9);
                eventMapBuilderNewBuilder2.appendParam("prop_id", str5);
                eventMapBuilderNewBuilder2.appendParam("enter_from", "prop_card");
                eventMapBuilderNewBuilder2.appendParam("prop_impr_position", str7);
                eventMapBuilderNewBuilder2.appendParam("prop_list", str6);
                eventMapBuilderNewBuilder2.appendParam("skip_cnt", i5);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_skip", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "mobPropSkip", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
            }
        }
    }
}
