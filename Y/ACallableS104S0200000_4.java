package Y;

import X.C08D0;
import X.C09F7;
import X.C0LMC;
import X.C1067930dmu;
import X.C20201113uI;
import X.C21017085c;
import X.InterfaceC2195308c8;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.desc.DescPresenter;
import com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowAidCheckUIOptComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes45.dex */
public class ACallableS104S0200000_4 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object call$2(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        return BaseListFragmentPanel.lambda$updateAwesomeInfo$29((Aweme) aCallableS104S0200000_4.l0, (InterfaceC2195308c8) aCallableS104S0200000_4.l1);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_shortcut_click", (Map<String, String>) C21017085c.LIZ((FeedAvatarEntranceIdentify) aCallableS104S0200000_4.l0, (VideoItemParams) aCallableS104S0200000_4.l1), "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper", "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper$onEntranceClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_shortcut_setting_click", (Map<String, String>) C21017085c.LIZ((FeedAvatarEntranceIdentify) aCallableS104S0200000_4.l0, (VideoItemParams) aCallableS104S0200000_4.l1), "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper", "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper$onEntranceCloseClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_shortcut_setting_show", (Map<String, String>) C21017085c.LIZ((FeedAvatarEntranceIdentify) aCallableS104S0200000_4.l0, (VideoItemParams) aCallableS104S0200000_4.l1), "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper", "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper$onEntranceCloseShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_shortcut_show", (Map<String, String>) C21017085c.LIZ((FeedAvatarEntranceIdentify) aCallableS104S0200000_4.l0, (VideoItemParams) aCallableS104S0200000_4.l1), "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper", "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper$onEntranceShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("previous_page", "ai_chat_original_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide_left");
        eventMapBuilderNewBuilder.appendParam("log_pb", (LogPbBean) aCallableS104S0200000_4.l0);
        C09F7.LIZIZ(eventMapBuilderNewBuilder, (Fragment) aCallableS104S0200000_4.l1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("leave_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils$mobLeavePersonalDetail$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        C0LMC c0lmc = (C0LMC) aCallableS104S0200000_4.l0;
        Boolean bool = (Boolean) aCallableS104S0200000_4.l1;
        c0lmc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHalfChatRoomPauseResumeLive ");
        sb.append(bool);
        CrashlyticsWrapper.log(4, "DetailFragmentPanel", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            c0lmc.pauseCurrentPlayerWithListener();
            return null;
        }
        c0lmc.tryResumePlay();
        return null;
    }

    public static final Object call$0(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        String eventType;
        Aweme aweme;
        List<TextExtraStruct> list = (List) aCallableS104S0200000_4.l0;
        DescPresenter descPresenter = (DescPresenter) aCallableS104S0200000_4.l1;
        for (TextExtraStruct textExtraStruct : list) {
            String hashTagName = textExtraStruct.getHashTagName();
            if (hashTagName != null && hashTagName.length() != 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                SearchCardParams searchCardParams = descPresenter.h;
                String aid = null;
                if (searchCardParams != null) {
                    eventType = searchCardParams.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                eventMapBuilderNewBuilder.appendParam("hashtag", textExtraStruct.getHashTagName());
                eventMapBuilderNewBuilder.appendParam("tag_id", textExtraStruct.getCid());
                SearchCardParams searchCardParams2 = descPresenter.h;
                if (searchCardParams2 != null && (aweme = searchCardParams2.f8617m) != null) {
                    aid = aweme.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.module.desc.DescPresenter", "com.ss.android.ugc.aweme.base.module.desc.DescPresenter$mocChallengeTitleShowEvent$1", "call", "()V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        String hashTagName;
        String cid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((CommentVideoDescViewHolder) aCallableS104S0200000_4.l0).v);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", "comment_panel");
        TextExtraStruct textExtraStruct = (TextExtraStruct) aCallableS104S0200000_4.l1;
        String aid = null;
        if (textExtraStruct != null) {
            hashTagName = textExtraStruct.getHashTagName();
        } else {
            hashTagName = null;
        }
        eventMapBuilderNewBuilder.appendParam("hashtag", hashTagName);
        TextExtraStruct textExtraStruct2 = (TextExtraStruct) aCallableS104S0200000_4.l1;
        if (textExtraStruct2 != null) {
            cid = textExtraStruct2.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", cid);
        Aweme aweme = ((CommentVideoDescViewHolder) aCallableS104S0200000_4.l0).r;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("is_ugc_hashtag", ObjectExtKt.toInt(C1067930dmu.LIZ((TextExtraStruct) aCallableS104S0200000_4.l1)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder$mocChallengeTitleClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
    public static final Object call$3(ACallableS104S0200000_4 aCallableS104S0200000_4) {
        Object obj;
        Object objEmptyList;
        boolean z;
        FollowAidCheckUIOptComponent followAidCheckUIOptComponent = (FollowAidCheckUIOptComponent) aCallableS104S0200000_4.l0;
        Aweme aweme = (Aweme) aCallableS104S0200000_4.l1;
        followAidCheckUIOptComponent.getClass();
        try {
            String aid = aweme.getAid();
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C20201113uI(aid, 0, 0, 0, null, authorUid));
            SafetyControlManager.LIZ.getClass();
            ArrayList<C08D0> arrayListLIZIZ = SafetyControlManager.LJ("homepage_follow", listListOf).LIZIZ();
            if (arrayListLIZIZ != null) {
                objEmptyList = new ArrayList();
                Iterator<C08D0> it = arrayListLIZIZ.iterator();
                while (it.hasNext()) {
                    C08D0 next = it.next();
                    C08D0 c08d0 = next;
                    boolean z2 = false;
                    if (c08d0.LIZJ().length() <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && c08d0.LIZIZ()) {
                        z2 = true;
                    }
                    if (z2) {
                        objEmptyList.add(next);
                    }
                }
            } else {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objEmptyList);
            obj = objEmptyList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pio.com3.fol38", "chcacit", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        List listEmptyList = (List) obj2;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        FollowAidCheckUIOptComponent followAidCheckUIOptComponent2 = (FollowAidCheckUIOptComponent) aCallableS104S0200000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("校验结果：作品需召回：");
        sb.append(true ^ listEmptyList.isEmpty());
        StringBuilderCache.release(sb);
        followAidCheckUIOptComponent2.getClass();
        return listEmptyList;
    }

    public ACallableS104S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
