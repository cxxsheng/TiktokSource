package Y;

import X.C0XNL;
import X.C1221810hn6;
import X.C14SW;
import X.C16EO;
import X.C1972707hK;
import X.C2244231Clu;
import X.C2244291Cm0;
import X.C2244301Cm1;
import X.InterfaceC2244221Clt;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ACListenerS10S1300000_48 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS10S1300000_48 aCListenerS10S1300000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S1300000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S1300000_48.class.getName());
            LIZ$0(aCListenerS10S1300000_48, view);
        }
    }

    public static final void onClick$1(ACListenerS10S1300000_48 aCListenerS10S1300000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS10S1300000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S1300000_48.class.getName());
            LIZ$1(aCListenerS10S1300000_48, view);
        }
    }

    public static void LIZ$0(ACListenerS10S1300000_48 aCListenerS10S1300000_48, View view) {
        String requestId;
        String strLIZ = "";
        if (((User) aCListenerS10S1300000_48.l1).getUid() != null) {
            C2244291Cm0 c2244291Cm0 = (C2244291Cm0) aCListenerS10S1300000_48.l3;
            User user = (User) aCListenerS10S1300000_48.l1;
            C2244301Cm1 c2244301Cm1 = (C2244301Cm1) aCListenerS10S1300000_48.l2;
            if (c2244291Cm0.v == 0) {
                Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                strLIZ = atFriendLogPbManagerLIZ.LIZ(uid, "");
            } else {
                Lazy<AtFriendLogPbManager> lazy2 = AtFriendLogPbManager.LIZIZ;
                AtFriendLogPbManager atFriendLogPbManagerLIZ2 = C14SW.LIZ();
                String uid2 = user.getUid();
                if (uid2 != null) {
                    strLIZ = uid2;
                }
                strLIZ = atFriendLogPbManagerLIZ2.LIZ(strLIZ, c2244301Cm1.j);
            }
        }
        C2244301Cm1 c2244301Cm12 = (C2244301Cm1) aCListenerS10S1300000_48.l2;
        String keyword = c2244301Cm12.j;
        User user2 = (User) aCListenerS10S1300000_48.l1;
        InterfaceC2244221Clt interfaceC2244221Clt = c2244301Cm12.k;
        String simpleName = null;
        if (interfaceC2244221Clt != null) {
            requestId = interfaceC2244221Clt.getRequestId();
        } else {
            requestId = null;
        }
        String str = aCListenerS10S1300000_48.s0;
        int adapterPosition = ((C2244301Cm1) aCListenerS10S1300000_48.l2).getAdapterPosition() + 1;
        HashMap<String, String> mapLIZIZ = ((C2244291Cm0) aCListenerS10S1300000_48.l3).D.LIZIZ();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(user2, "user");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("search_keyword", keyword);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        eventMapBuilderNewBuilder.appendParam("impr_id", strLIZ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user2.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user2.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("search_id", str);
        eventMapBuilderNewBuilder.appendParam("impr_position", adapterPosition);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mapLIZIZ);
        TrackerAttributionWrapper.LJ("add_video_at", "com.ss.android.ugc.aweme.friends.adapter.PublishAtFriendMobHelper", "com.ss.android.ugc.aweme.friends.adapter.PublishAtFriendMobHelper", "mobAtFriendToVideo", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/HashMap;)V", ProfileManager.VERSION, C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()));
        SugMonitorBean sugMonitorBean = ((C2244301Cm1) aCListenerS10S1300000_48.l2).p;
        if (sugMonitorBean != null) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("words_source", "mention_sug");
            eventMapBuilderNewBuilder2.appendParam("search_position", "publish");
            eventMapBuilderNewBuilder2.appendParam("impr_id", sugMonitorBean.getImprId());
            eventMapBuilderNewBuilder2.appendParam("query_id", sugMonitorBean.getQueryId());
            eventMapBuilderNewBuilder2.appendParam("raw_query", sugMonitorBean.getRawQuery());
            eventMapBuilderNewBuilder2.appendParam("sug_session_id", sugMonitorBean.getSugSessionId());
            eventMapBuilderNewBuilder2.appendParam("group_id", sugMonitorBean.getGroupId());
            eventMapBuilderNewBuilder2.appendParam("words_content", sugMonitorBean.getWordContent());
            eventMapBuilderNewBuilder2.appendParam("words_position", sugMonitorBean.getWordPosition());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.friends.adapter.PublishAtFriendMobHelper", "com.ss.android.ugc.aweme.friends.adapter.PublishAtFriendMobHelper", "mobTrendingWordsClick", "(Lcom/ss/android/ugc/aweme/friends/model/SugMonitorBean;)V", ProfileManager.VERSION);
        }
        C2244291Cm0 c2244291Cm02 = (C2244291Cm0) aCListenerS10S1300000_48.l3;
        c2244291Cm02.getClass();
        c2244291Cm02.C = String.valueOf(System.currentTimeMillis());
        if (((C2244301Cm1) aCListenerS10S1300000_48.l2).i == 0) {
            C1221810hn6.LIZ(aCListenerS10S1300000_48.s0);
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("at_friend");
        mobClickObtain.setLabelName("friend_list");
        mobClickObtain.setValue(((User) aCListenerS10S1300000_48.l1).getUid());
        MobClickHelper.onEvent(mobClickObtain);
        EventBusWrapper.post(new C2244231Clu((User) aCListenerS10S1300000_48.l1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S1300000_48.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ada.AtFriendsSearchAdapter$AtViewHolder$bindCommon$1", "com_ss_android_ugc_aweme_friends_adapter_AtFriendsSearchAdapter$AtViewHolder$bindCommon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0143 A[PHI: r5
      0x0143: PHI (r5v5 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:88:0x0141, B:86:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS10S1300000_48 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS10S1300000_48.LIZ$1(Y.ACListenerS10S1300000_48, android.view.View):void");
    }

    public ACListenerS10S1300000_48(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
