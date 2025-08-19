package Y;

import X.C1081320e8V;
import X.C1289540jYL;
import X.C16EO;
import X.C16EP;
import X.C1972707hK;
import X.C21629419e5;
import X.C21629519e6;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ACallableS16S1200000_4 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS16S1200000_4 aCallableS16S1200000_4) {
        int iLIZ = C16EP.LIZ(aCallableS16S1200000_4.s0);
        ShareDependService.LIZ.getClass();
        return C1081320e8V.LIZ().LJJIL(((FeedDislikeBasePresenter) aCallableS16S1200000_4.l2).LJJJJLL(), iLIZ, 0, (Aweme) aCallableS16S1200000_4.l1);
    }

    public static final Object call$2(ACallableS16S1200000_4 aCallableS16S1200000_4) {
        String str = aCallableS16S1200000_4.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_group_id", ((Aweme) aCallableS16S1200000_4.l1).getAid());
        eventMapBuilderNewBuilder.appendParam("to_group_id", ((Aweme) aCallableS16S1200000_4.l2).getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", ((Aweme) aCallableS16S1200000_4.l1).getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("impr_id", ((Aweme) aCallableS16S1200000_4.l1).getRequestId());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(((Aweme) aCallableS16S1200000_4.l1).getRequestId()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedPanel", "com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedPanel$mobPageScroll$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS16S1200000_4 aCallableS16S1200000_4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", aCallableS16S1200000_4.s0);
        eventMapBuilderNewBuilder.appendParam("hashtag", ((HashtagStruct) aCallableS16S1200000_4.l1).getHashtagName());
        eventMapBuilderNewBuilder.appendParam("tag_id", ((HashtagStruct) aCallableS16S1200000_4.l1).getHashtagId());
        String aid = ((Aweme) aCallableS16S1200000_4.l2).getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView$mocChallengeTitleClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS16S1200000_4 aCallableS16S1200000_4) {
        String aid;
        Object obj;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", ((PlayerControllerVideoStatusEvent) aCallableS16S1200000_4.l1).LIZIZ);
        Aweme aweme = ((PlayerControllerVideoStatusEvent) aCallableS16S1200000_4.l1).LIZ;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        Aweme aweme2 = ((PlayerControllerVideoStatusEvent) aCallableS16S1200000_4.l1).LIZ;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        }
        pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(numValueOf));
        Boolean isFromUser = ((PlayerControllerVideoStatusEvent) aCallableS16S1200000_4.l1).getIsFromUser();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(isFromUser, bool);
        String str = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_from_user", obj);
        pairArr[4] = TuplesKt.to("btn_show_result", aCallableS16S1200000_4.s0);
        if (!Intrinsics.areEqual((Boolean) aCallableS16S1200000_4.l2, bool)) {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("panel_show_result", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("related_pause_by_click", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feed.detail_page_panel.pause.utils.DetailPagePauseUtils", "com.ss.android.ugc.aweme.feed.detail_page_panel.pause.utils.DetailPagePauseUtils$trackVideoPause$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS16S1200000_4 aCallableS16S1200000_4) {
        String str;
        String str2;
        C21629419e5 c21629419e5 = (C21629419e5) aCallableS16S1200000_4.l1;
        String str3 = aCallableS16S1200000_4.s0;
        FeedParam feedParam = (FeedParam) aCallableS16S1200000_4.l2;
        int i = c21629419e5.LIZ;
        if (i == 19) {
            str = "head";
            str2 = "click_head";
        } else if (i != 18) {
            str = "";
            str2 = "";
        } else {
            str = "name";
            str2 = "click_name";
        }
        C1289540jYL c1289540jYL = new C1289540jYL();
        try {
            c1289540jYL.LIZIZ("group_id", ((Aweme) c21629419e5.LIZIZ).getAid());
            c1289540jYL.LIZIZ("request_id", str3);
            if (C21629519e6.LJJIJ((Aweme) c21629419e5.LIZIZ)) {
                c1289540jYL.LIZIZ("is_photo", ProfileManager.VERSION);
            }
            c1289540jYL.LIZIZ("to_user_id", ((Aweme) c21629419e5.LIZIZ).getAuthorUid());
            c1289540jYL.LIZIZ("author_id", ((Aweme) c21629419e5.LIZIZ).getAuthorUid());
            if (!TextUtils.isEmpty(C16EO.LJJIFFI((Aweme) c21629419e5.LIZIZ))) {
                c1289540jYL.LIZIZ("poi_id", C16EO.LJJIFFI((Aweme) c21629419e5.LIZIZ));
            }
            if (C16EO.LJJJJJ(feedParam.getEventType())) {
                c1289540jYL.LIZIZ("poi_type", C16EO.LJJII((Aweme) c21629419e5.LIZIZ));
                c1289540jYL.LIZIZ("poi_channel", "");
                c1289540jYL.LIZIZ("city_info", C16EO.LJI());
                c1289540jYL.LIZIZ("distance_info", C16EO.LJIIIZ((Aweme) c21629419e5.LIZIZ));
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName(str);
            mobClickObtain.setLabelName(feedParam.getEventType());
            mobClickObtain.setValue(((Aweme) c21629419e5.LIZIZ).getAuthor().getUid());
            mobClickObtain.setJsonObject(c1289540jYL.LIZJ());
            MobClickHelper.onEvent(mobClickObtain);
            c1289540jYL.LIZIZ("enter_from", feedParam.getEventType());
            c1289540jYL.LIZIZ("enter_method", str2);
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("enter_detail");
            mobClickObtain2.setLabelName("personal_homepage");
            mobClickObtain2.setValue(((Aweme) c21629419e5.LIZIZ).getAuthor().getUid());
            mobClickObtain2.setJsonObject(c1289540jYL.LIZJ());
            MobClickHelper.onEvent(mobClickObtain2);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.bas68", "lam18enproeve2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public ACallableS16S1200000_4(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
