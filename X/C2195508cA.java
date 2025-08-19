package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.08cA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2195508cA extends FeedBottomBasePresenter {
    public static final /* synthetic */ int C = 0;
    public Integer A;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1289t;
    public ViewGroup u;
    public LinearLayout v;
    public boolean x;
    public volatile boolean z;
    public boolean w = true;
    public String y = AnonymousClass1662.LIZIZ().LIZ();
    public final ViewOnClickListenerC2167708Um B = new View.OnClickListener() { // from class: X.08Um
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, ViewOnClickListenerC2167708Um.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(ViewOnClickListenerC2167708Um viewOnClickListenerC2167708Um, View view) {
            String simpleName = null;
            viewOnClickListenerC2167708Um.a.LJJLIIIJLJLI("click_comment_bar", null);
            viewOnClickListenerC2167708Um.a.LJJLIIIJLLLLLLLZ("click_to_comment_entrance", null);
            if (viewOnClickListenerC2167708Um.a.LJJJ()) {
                Context context = viewOnClickListenerC2167708Um.a.getQContext().context();
                Aweme awemeLJJIJLIJ = viewOnClickListenerC2167708Um.a.LJJIJLIJ();
                String eventType = viewOnClickListenerC2167708Um.a.LJJIZ().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                C2195508cA c2195508cA = viewOnClickListenerC2167708Um.a;
                AnonymousClass1618.LIZJ(context, awemeLJJIJLIJ, null, eventType, c2195508cA.x, true, c2195508cA.y);
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(viewOnClickListenerC2167708Um.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.p.FeedBottomPoiCommentPresenter$commentBarClickListener$1", "com_ss_android_ugc_aweme_feed_quick_uimodule_poi_FeedBottomPoiCommentPresenter$commentBarClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.ConstTextInverse;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void onClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
    }

    static {
        new Object() { // from class: X.08cB
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        this.y = AnonymousClass1662.LIZIZ().LIZ();
        LJJLIIIJLJLI("show_comment_bar", null);
        LJJLIIIJLLLLLLLZ("show_to_comment_entrance", null);
    }

    public final void LJJLIIJ() {
        String str;
        PoiBizStruct poiBizStruct;
        PoiStruct poiStruct;
        this.f1289t = true;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (poiStruct = awemeLJJIJLIJ.getPoiStruct()) != null) {
            str = poiStruct.poiId;
        } else {
            str = null;
        }
        EventBusWrapper.post(new C2195708cC(str));
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (poiBizStruct = awemeLJJIJLIJ2.getPoiBizStruct()) != null) {
            poiBizStruct.setPoiAwemeTagRateCardStruct(null);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.container);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8) {
            return;
        }
        final int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), 0.0f);
        this.s = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 152));
        }
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.03YB
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = height;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
                }
            });
        }
        ValueAnimator valueAnimator2 = this.s;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(300L);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(0.0f).setDuration(300L).start();
        ValueAnimator valueAnimator3 = this.s;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJI(int i) {
        this.w = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        this.w = true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void chooseCompleteEnd(C1494905mS event) {
        String str;
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZ;
        if (str2 != null) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (poiStruct = awemeLJJIJLIJ.getPoiStruct()) != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (!str2.equals(str)) {
                return;
            }
        }
        LJJLIIJ();
    }

    @Subscribe
    public final void onPoiCommentDialogClose(C1366305Gg event) {
        String groupId;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.w) {
            String str = event.LIZ;
            String str2 = null;
            if (str != null) {
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    groupId = awemeLJJIJLIJ.getGroupId();
                } else {
                    groupId = null;
                }
                if (str.equals(groupId)) {
                    LJJLIIIJLJLI("close_comment_bar", null);
                    LJJLIIJ();
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        PoiStruct poiStruct = awemeLJJIJLIJ2.getPoiStruct();
                        if (poiStruct != null) {
                            str2 = poiStruct.poiId;
                        }
                        C1036190cxi.LIZ(str2);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        List<PoiTagRateCardExpGroupStruct> expGroups;
        super.LJJJJJL(qModel);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (poiBizStruct = awemeLJJIJLIJ.getPoiBizStruct()) != null && (poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct()) != null && (expGroups = poiAwemeTagRateCardStruct.getExpGroups()) != null) {
            for (PoiTagRateCardExpGroupStruct poiTagRateCardExpGroupStruct : expGroups) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adjustViewByExperiment: expName = ");
                sb.append(poiTagRateCardExpGroupStruct.getExpName());
                sb.append(",expGroup = ");
                sb.append(poiTagRateCardExpGroupStruct.getExpGroup());
                ALog.i("FeedBottomPoiCommentPresenter", StringBuilderCache.release(sb));
                if (poiTagRateCardExpGroupStruct.getExpGroup() != 0 && Intrinsics.areEqual(poiTagRateCardExpGroupStruct.getExpName(), "life_rate_item_attitude_btn")) {
                    this.z = true;
                }
            }
        }
    }

    @Subscribe
    public final void onPoiBottomCommentHide(C2195708cC event) {
        PoiBizStruct poiBizStruct;
        String str;
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f1289t) {
            return;
        }
        String str2 = event.LIZ;
        if (str2 != null) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (poiStruct = awemeLJJIJLIJ.getPoiStruct()) != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (!str2.equals(str)) {
                return;
            }
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (poiBizStruct = awemeLJJIJLIJ2.getPoiBizStruct()) != null) {
            poiBizStruct.setPoiAwemeTagRateCardStruct(null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.container);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public final void LJJLIIIJLJLI(String str, Function1<? super EventMapBuilder, Unit> function1) {
        String str2;
        String str3;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String backendTypeCode = null;
        if (awemeLJJIJLIJ != null && (poiStruct2 = awemeLJJIJLIJ.getPoiStruct()) != null) {
            str2 = poiStruct2.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (poiStruct = awemeLJJIJLIJ2.getPoiStruct()) != null) {
            backendTypeCode = poiStruct.getBackendTypeCode();
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendTypeCode);
        if (this.x) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("has_reward", str3);
        eventMapBuilderNewBuilder.appendParam("attitude_grades_cnt", this.A);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LJJLIIIJLLLLLLLZ(String str, Function1<? super EventMapBuilder, Unit> function1) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        if (this.z) {
            str2 = "personal_homepage_bar";
        } else {
            str2 = "personal_homepage_button";
        }
        eventMapBuilderNewBuilder.appendParam("entrance_name", str2);
        eventMapBuilderNewBuilder.appendParam("source_type", 1);
        eventMapBuilderNewBuilder.appendParam("creation_id", this.y);
        eventMapBuilderNewBuilder.appendParam("attitude_grades_cnt", this.A);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.view.View r6, com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.LJJJIL(r6, r7)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJJIJLIJ()
            if (r0 != 0) goto L12
            return
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJJIJLIJ()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.poi.model.PoiBizStruct r0 = r0.getPoiBizStruct()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct r3 = r0.getPoiAwemeTagRateCardStruct()
            if (r3 == 0) goto L96
            java.util.List r0 = r3.getRateGrade()
            r2 = 0
            if (r0 == 0) goto L99
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L33:
            r5.A = r0
            java.lang.String r0 = r3.getCouponDesc()
            r4 = 0
            if (r0 == 0) goto L97
            int r1 = r0.length()
            r0 = 1
            if (r1 <= 0) goto L97
        L43:
            r5.x = r0
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r5.getQContext()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r0.getUiManager()
            java.lang.Class<com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiCommentModule> r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiCommentModule.class
            r1.setVisibility(r0, r4)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r5.getQuery()
            r1 = 2131363151(0x7f0a054f, float:1.8346103E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r1)
            r0.LJJIJLIJ(r4)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r5.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r1)
            android.view.View r0 = r0.LJJIJIL()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r5.u = r0
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r5.getQuery()
            r0 = 2131395243(0x7f0a82ab, float:1.8411193E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)
            android.view.View r1 = r0.LJJIJIL()
            boolean r0 = r1 instanceof android.widget.LinearLayout
            if (r0 == 0) goto L86
            r2 = r1
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
        L86:
            r5.v = r2
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r2 = r5.getQuery()
            kotlin.jvm.internal.ALambdaS529S0200000_4 r1 = new kotlin.jvm.internal.ALambdaS529S0200000_4
            r0 = 61
            r1.<init>(r5, r3, r0)
            r2.LJJ(r1)
        L96:
            return
        L97:
            r0 = 0
            goto L43
        L99:
            r0 = r2
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2195508cA.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
