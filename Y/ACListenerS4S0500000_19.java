package Y;

import X.C039F;
import X.C0W5K;
import X.C0W6I;
import X.C0XNL;
import X.C19VK;
import X.C1IUN;
import X.C792870Uwk;
import X.C809490ViS;
import X.C863280Xn1;
import X.InterfaceC1659530tB6;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommentVideoCaptionParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoJumpPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class ACListenerS4S0500000_19 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0500000_19 aCListenerS4S0500000_19, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0500000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0500000_19.class.getName());
            LIZ$0(aCListenerS4S0500000_19, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0500000_19 aCListenerS4S0500000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0500000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0500000_19.class.getName());
            LIZ$1(aCListenerS4S0500000_19, view);
        }
    }

    public static final void onClick$2(ACListenerS4S0500000_19 aCListenerS4S0500000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S0500000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0500000_19.class.getName());
            LIZ$2(aCListenerS4S0500000_19, view);
        }
    }

    public static void LIZ$2(ACListenerS4S0500000_19 aCListenerS4S0500000_19, View view) {
        String simpleName;
        PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(((Map) aCListenerS4S0500000_19.l0).values()));
        PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
        LinearLayout linearLayout = (LinearLayout) aCListenerS4S0500000_19.l1;
        pushSettingHelper.getClass();
        PushSettingHelper.LJIIJ(linearLayout, 1);
        C0W6I c0w6i = (C0W6I) aCListenerS4S0500000_19.l2;
        if (c0w6i != null) {
            c0w6i.sendRequest("inner_receive_push_range", Integer.valueOf(((PushSettingHelper.ReceiveType) aCListenerS4S0500000_19.l3).getValue()));
        }
        C0W5K c0w5k = (C0W5K) aCListenerS4S0500000_19.l4;
        if (c0w5k != null) {
            c0w5k.sendRequest(new Object[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0500000_19.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForShortcutInner$1", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingHelper$processItemForShortcutInner$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS4S0500000_19 aCListenerS4S0500000_19, View view) throws JSONException {
        String simpleName;
        FeedPlayerContext feedPlayerContext;
        NextLiveData<Boolean> nextLiveData;
        C809490ViS c809490ViS = (C809490ViS) ((FeedVideoJumpPresenter) aCListenerS4S0500000_19.l0).q.getValue();
        if (c809490ViS != null && (nextLiveData = c809490ViS.a) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((VideoItemParams) aCListenerS4S0500000_19.l1).mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.seek((Aweme) aCListenerS4S0500000_19.l2, ((Ref.FloatRef) aCListenerS4S0500000_19.l4).element);
        }
        C039F.LIZJ((Aweme) aCListenerS4S0500000_19.l2);
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), ((View) aCListenerS4S0500000_19.l3).getContext().getResources().getText(R.string.__res_0x7f111c78));
        Aweme awemeLJJIJLIJ = ((FeedVideoJumpPresenter) aCListenerS4S0500000_19.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_type", "related_video_clips");
            eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_search_anchor");
            JSONObject jSONObject = new JSONObject();
            String str = "";
            jSONObject.put("search_id", C1IUN.LIZJ.getSearchId(""));
            String aid = awemeLJJIJLIJ.getAid();
            if (aid != null) {
                str = aid;
            }
            jSONObject.put("search_result_id", str);
            jSONObject.put("is_fullscreen", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoJumpPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoJumpPresenter", "mobAnchorEntranceClick", "()V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0500000_19.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedVideoJumpPresenter$onAsyncBind$2", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedVideoJumpPresenter$onAsyncBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0500000_19 aCListenerS4S0500000_19, View view) {
        FeedPlayerContext feedPlayerContext;
        NextLiveData<Boolean> nextLiveData;
        C809490ViS c809490ViS = (C809490ViS) ((FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0).A.getValue();
        if (c809490ViS != null && (nextLiveData = c809490ViS.a) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((VideoItemParams) aCListenerS4S0500000_19.l1).mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            Aweme aweme = (Aweme) aCListenerS4S0500000_19.l2;
            feedPlayerContext.seek(aweme, ((Ref.FloatRef) aCListenerS4S0500000_19.l4).element);
            feedPlayerContext.LJJIL(aweme);
        }
        ((FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0).LJJJJLL("time_jump");
        C039F.LIZJ((Aweme) aCListenerS4S0500000_19.l2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) view.getResources().getText(R.string.__res_0x7f111c79));
        sb.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ(((Ref.IntRef) aCListenerS4S0500000_19.l3).element), false));
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb));
        if (C863280Xn1.LIZ) {
            C19VK.LIZLLL(0, ((FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0).getQContext().context(), ((FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0).LJJIJLIJ(), null, ((FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0).h, "click_search_abstract", null);
        } else {
            FeedVideoAbstractPresenter feedVideoAbstractPresenter = (FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0;
            feedVideoAbstractPresenter.z = true;
            feedVideoAbstractPresenter.LJJIL().bl1(new CommentVideoCaptionParams(feedVideoAbstractPresenter.LJJIJLIJ(), false), "video_comment_list");
        }
        ((FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0).LJJJJLL("spread");
        final FeedVideoAbstractPresenter feedVideoAbstractPresenter2 = (FeedVideoAbstractPresenter) aCListenerS4S0500000_19.l0;
        if (feedVideoAbstractPresenter2.x > 1) {
            feedVideoAbstractPresenter2.x = 1;
            TextView textView = feedVideoAbstractPresenter2.r;
            if (textView != null) {
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.08ui
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedVideoAbstractPresenter2.getQuery().LJIIJ(R.id._3jj_res_0x7f0abfdb).LJJIII(feedVideoAbstractPresenter2.f10050t);
                        FeedVideoAbstractPresenter feedVideoAbstractPresenter3 = feedVideoAbstractPresenter2;
                        TextView textView2 = feedVideoAbstractPresenter3.r;
                        if (textView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView2.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2310408uh(textView2, feedVideoAbstractPresenter3.x, feedVideoAbstractPresenter3));
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS4S0500000_19.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedVideoAbstractPresenter$onAsyncBind$3", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedVideoAbstractPresenter$onAsyncBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0500000_19(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
