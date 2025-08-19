package X;

import Y.ACListenerS38S0300000_40;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXTagPresenter$bindListener$3;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.14Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20276414Fj extends C1225190hsY {
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public LabelCandidate f4147t;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJJZ() {
        /*
            r6 = this;
            r5 = 0
            com.ss.ugc.aweme.LabelCandidate r0 = r6.f4147t     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L34
            com.ss.ugc.aweme.StaticLabelInfo r0 = r0.staticLabel     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L34
            java.util.List<com.ss.ugc.aweme.LabelDataMap> r0 = r0.dataMap     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L34
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> L5f
        L11:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L5b
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L5f
            r0 = r2
            com.ss.ugc.aweme.LabelDataMap r0 = (com.ss.ugc.aweme.LabelDataMap) r0     // Catch: java.lang.Exception -> L5f
            java.lang.String r1 = r0.key     // Catch: java.lang.Exception -> L5f
            java.lang.String r0 = "default_data"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L11
        L28:
            com.ss.ugc.aweme.LabelDataMap r2 = (com.ss.ugc.aweme.LabelDataMap) r2     // Catch: java.lang.Exception -> L5f
            if (r2 == 0) goto L34
            com.ss.ugc.aweme.LabelData r0 = r2.data     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L34
            java.lang.String r2 = r0.extra     // Catch: java.lang.Exception -> L5f
            if (r2 != 0) goto L36
        L34:
            java.lang.String r2 = "{}"
        L36:
            com.google.gson.Gson r1 = X.C0WXH.LIZIZ()     // Catch: java.lang.Exception -> L5f
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L5f
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L5f
            java.lang.String r0 = "term"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L5e
            java.lang.Double r0 = kotlin.text.StringsKt.toDoubleOrNull(r0)     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L5e
            double r0 = r0.doubleValue()     // Catch: java.lang.Exception -> L5f
            goto L5d
        L5b:
            r2 = 0
            goto L28
        L5d:
            int r5 = (int) r0     // Catch: java.lang.Exception -> L5f
        L5e:
            return r5
        L5f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.det4.q.pre.DPPJXTagPresenter"
            java.lang.String r0 = "getTerm"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20276414Fj.LJJJZ():int");
    }

    public final void LJJL(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJJLL(eventMapBuilderNewBuilder, params);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXTagPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXTagPresenter", "mobTagClick", "(Lcom/ss/android/ugc/aweme/feed/detail_page_panel/model/DetailPagePanelParams;)V", "0");
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        QArchLiveData<Pair<Boolean, View>> qArchLiveData;
        DuxTextView duxTextView;
        super.LJJJJJL(qModel);
        String string = null;
        if ((qModel instanceof DetailPagePanelParams) && qModel != null) {
            DuxTextView duxTextView2 = (DuxTextView) LJJJJLI(R.id.mu__res_0x7f0a5681);
            this.s = duxTextView2;
            if (duxTextView2 != null) {
                duxTextView2.setText(C243700q8.LIZ());
            }
            LJJJJLI(R.id.mu7);
            View viewLJJJJLI = LJJJJLI(R.id.mu9);
            if (viewLJJJJLI != null) {
                float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * LargeFontModeService.LIZ().getFontMode().getFontScale();
                UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(fRoundToInt), MathKt__MathJVMKt.roundToInt(fRoundToInt), viewLJJJJLI);
            }
            View viewLJJJJLI2 = LJJJJLI(R.id.mu6);
            if (viewLJJJJLI2 != null) {
                float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * LargeFontModeService.LIZ().getFontMode().getFontScale();
                UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(fRoundToInt2), MathKt__MathJVMKt.roundToInt(fRoundToInt2), viewLJJJJLI2);
            }
            DetailPagePanelParams params = (DetailPagePanelParams) qModel;
            Intrinsics.checkNotNullParameter(params, "params");
            this.f4147t = params.getAweme().getFeedLabelCandidate();
            if (!C20276514Fk.LIZ(this.f4147t) && this.f4147t != null && (duxTextView = this.s) != null) {
                Context context = duxTextView.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f111a3f, String.valueOf(LJJJZ()));
                }
                duxTextView.setText(string);
            }
            View view = getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS38S0300000_40(view, params, this, 1));
            Fragment fragmentLJJJJLL = LJJJJLL();
            if (fragmentLJJJJLL != null) {
                fragmentLJJJJLL.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0K50
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                    }
                });
                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
                if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.q) != null) {
                    qArchLiveData.observe(fragmentLJJJJLL, new C03MQ((DPPJXTagPresenter$bindListener$3) new Function1<Pair<? extends Boolean, ? extends View>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXTagPresenter$bindListener$3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends View> pair) {
                            pair.getFirst().booleanValue();
                            return Unit.INSTANCE;
                        }
                    }));
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            LJJJLL(eventMapBuilderNewBuilder, params);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXTagPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXTagPresenter", "mobTagShow", "(Lcom/ss/android/ugc/aweme/feed/detail_page_panel/model/DetailPagePanelParams;)V", "0");
        }
    }

    public final EventMapBuilder LJJJLL(EventMapBuilder eventMapBuilder, DetailPagePanelParams detailPagePanelParams) {
        String string;
        CharSequence text;
        CharSequence text2;
        eventMapBuilder.appendParam("author_id", detailPagePanelParams.getAweme().getAuthorUid());
        DuxTextView duxTextView = this.s;
        String string2 = null;
        if (duxTextView != null && (text2 = duxTextView.getText()) != null) {
            string = text2.toString();
        } else {
            string = null;
        }
        eventMapBuilder.appendParam("sub_page_title", string);
        eventMapBuilder.appendParam("group_id", detailPagePanelParams.getAweme().getAid());
        eventMapBuilder.appendParam("enter_from", "recommend_page");
        DuxTextView duxTextView2 = this.s;
        if (duxTextView2 != null && (text = duxTextView2.getText()) != null) {
            string2 = text.toString();
        }
        eventMapBuilder.appendParam("label_title", string2);
        eventMapBuilder.appendParam("label_position", "above_recommend_title");
        eventMapBuilder.appendParam("label_name", detailPagePanelParams.getAweme().getFeedLabelCandidate().businessId);
        eventMapBuilder.appendParam("anchor_type", "above_recommend_title");
        if (C20276514Fk.LIZJ(detailPagePanelParams.getAweme().getFeedLabelCandidate())) {
            eventMapBuilder.appendParam("anchor_type", "featured_weekly_landing_page");
        }
        return eventMapBuilder;
    }
}
