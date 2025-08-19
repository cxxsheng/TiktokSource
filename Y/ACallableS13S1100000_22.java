package Y;

import X.C0ZNB;
import X.C0ZNM;
import X.C1320800kMl;
import X.C1573505z8;
import X.C274730Aiy;
import X.C275710AkY;
import X.C903530ZPw;
import X.C924940a4H;
import X.C938520aQB;
import X.C950520ajX;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponentV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.live.soloktv.api.SoloKtvApi;
import com.ss.android.ugc.aweme.live.soloktv.model.SoloKtvAwemeModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.PublisherInfo;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ACallableS13S1100000_22 implements Callable {
    public final int $t;
    public Object l1;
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

    public static final Object call$0(ACallableS13S1100000_22 aCallableS13S1100000_22) {
        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(aCallableS13S1100000_22.s0);
        if (((Boolean) ((C0ZNM) aCallableS13S1100000_22.l1).LJIIIZ.getValue()).booleanValue()) {
            ((C0ZNM) aCallableS13S1100000_22.l1).LJIIIIZZ = rawSeiJsonObject;
            return Boolean.TRUE;
        }
        return Boolean.valueOf(((C0ZNM) aCallableS13S1100000_22.l1).LIZ(rawSeiJsonObject));
    }

    public static final Object call$4(ACallableS13S1100000_22 aCallableS13S1100000_22) throws NumberFormatException {
        long j;
        SoloKtvApi.LIZ.getClass();
        SoloKtvApi soloKtvApiLIZ = C950520ajX.LIZ();
        String str = aCallableS13S1100000_22.s0;
        if (str != null) {
            j = Long.parseLong(str);
        } else {
            j = 0;
        }
        return soloKtvApiLIZ.anchorGetItemList(j, ((SoloKtvAwemeModel) aCallableS13S1100000_22.l1).f * 18, 18L).get();
    }

    public static final Object call$2(ACallableS13S1100000_22 aCallableS13S1100000_22) {
        String aid;
        Long l;
        FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter = (FeedBottomArticleAnchorPresenter) aCallableS13S1100000_22.l1;
        String str = aCallableS13S1100000_22.s0;
        Aweme awemeLJJIJLIJ = feedBottomArticleAnchorPresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            feedBottomArticleAnchorPresenter.LJJLIIIJJIZ(awemeLJJIJLIJ, str, true);
        }
        FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter2 = (FeedBottomArticleAnchorPresenter) aCallableS13S1100000_22.l1;
        if (!TextUtils.isEmpty(feedBottomArticleAnchorPresenter2.D)) {
            String str2 = feedBottomArticleAnchorPresenter2.h;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = feedBottomArticleAnchorPresenter2.D;
            Aweme awemeLJJIJLIJ2 = feedBottomArticleAnchorPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme awemeLJJIJLIJ3 = feedBottomArticleAnchorPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                l = awemeLJJIJLIJ3.authorUserId;
            } else {
                l = null;
            }
            C1320800kMl.LIZJ(str2, str3, aid, String.valueOf(l), null, new ALambdaS917S0100000_33(feedBottomArticleAnchorPresenter2, 290));
        }
        return null;
    }

    public static final Object call$1(ACallableS13S1100000_22 aCallableS13S1100000_22) {
        JSONObject jSONObject;
        int iOptInt;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IPlayerLogger iPlayerLoggerLogger;
        ILivePlayerClient client2;
        C903530ZPw c903530ZPwContext;
        C1573505z8 c1573505z8;
        AbsLivePlayerView absLivePlayerView = ((C0ZNB) aCallableS13S1100000_22.l1).LIZ;
        if (absLivePlayerView == null || (client2 = absLivePlayerView.getClient()) == null || (c903530ZPwContext = client2.context()) == null || (c1573505z8 = c903530ZPwContext.LJII) == null || (jSONObject = c1573505z8.LIZ) == null) {
            jSONObject = new JSONObject(aCallableS13S1100000_22.s0);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("heart_beat").optJSONObject(MiPushMessage.KEY_CONTENT);
        if (jSONObjectOptJSONObject == null) {
            return Boolean.FALSE;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("anchor_stream_status");
        if (jSONObjectOptJSONObject2 != null) {
            iOptInt = jSONObjectOptJSONObject2.optInt("status", 0);
        } else {
            iOptInt = 0;
        }
        Integer value = ((C0ZNB) aCallableS13S1100000_22.l1).LIZIZ.getValue();
        if ((value == null || iOptInt != value.intValue()) && (client = ((C0ZNB) aCallableS13S1100000_22.l1).LIZ.getClient()) != null && (eventHub = client.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
            ILivePlayerClient client3 = ((C0ZNB) aCallableS13S1100000_22.l1).LIZ.getClient();
            if (client3 != null && (iPlayerLoggerLogger = client3.logger()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("change state, current = ");
                sb.append(((C0ZNB) aCallableS13S1100000_22.l1).LIZIZ.getValue());
                sb.append(", new = ");
                sb.append(iOptInt);
                iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, true);
            }
            ((C0ZNB) aCallableS13S1100000_22.l1).LIZIZ.postValue(Integer.valueOf(iOptInt));
        }
        return Boolean.TRUE;
    }

    public static final Object call$3(ACallableS13S1100000_22 aCallableS13S1100000_22) {
        String str;
        long jLongValue;
        User curUser;
        String uid;
        TenantPublishers tenantPublishers;
        List<PublisherInfo> list;
        long jLongValue2;
        String ownerUserIdString;
        Long longOrNull;
        Long longOrNull2;
        long jLongValue3;
        String ownerUserIdString2;
        CheckLiveStatusComponentV2 checkLiveStatusComponentV2 = (CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1;
        if (!checkLiveStatusComponentV2.n) {
            checkLiveStatusComponentV2.n = true;
            LiveFeedHelper liveFeedHelper = checkLiveStatusComponentV2.u;
            String scene = checkLiveStatusComponentV2.getEventType();
            C938520aQB listener = ((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).z;
            liveFeedHelper.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(listener, "listener");
            liveFeedHelper.LJI().l0(scene, listener);
            if (TextUtils.equals(((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).getEventType(), "homepage_tablive")) {
                LiveFeedHelper liveFeedHelper2 = ((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).u;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).getEventType());
                sb.append('_');
                String str2 = ((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).a.getFeedParamP().extra.get("feed_params_tab_label");
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                liveFeedHelper2.LIZ(StringBuilderCache.release(sb), ((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).A);
            } else {
                CheckLiveStatusComponentV2 checkLiveStatusComponentV22 = (CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1;
                checkLiveStatusComponentV22.u.LIZ(checkLiveStatusComponentV22.getEventType(), ((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).A);
            }
        }
        CheckLiveStatusComponentV2 checkLiveStatusComponentV23 = (CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1;
        String str3 = aCallableS13S1100000_22.s0;
        checkLiveStatusComponentV23.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<Aweme> it = checkLiveStatusComponentV23.s.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            str = "0";
            long roomId = 0;
            if (!it.hasNext()) {
                break;
            }
            Aweme next = it.next();
            User author = next.getAuthor();
            if (author != null) {
                String uid2 = author.getUid();
                if (uid2 == null) {
                    uid2 = "0";
                }
                String uid3 = author.getUid();
                if (uid3 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(uid3)) != null) {
                    jLongValue2 = longOrNull2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                C924940a4H c924940a4H = C924940a4H.LIZ;
                String eventType = checkLiveStatusComponentV23.getEventType();
                c924940a4H.getClass();
                int iLIZ = C924940a4H.LIZ(next, eventType);
                long localCreateTime = next.getLocalCreateTime();
                if (next.isLive()) {
                    IRoom liveRoom = next.getLiveRoom();
                    if (liveRoom != null) {
                        roomId = liveRoom.getRoomId();
                    }
                } else if (author.isLive()) {
                    roomId = author.roomId;
                }
                arrayList.add(new PublisherInfo(uid2, Long.valueOf(jLongValue2), Integer.valueOf(iLIZ), Long.valueOf(localCreateTime), Long.valueOf(roomId), new HashMap()));
                IRoom room = author.getRoom();
                if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "0";
                }
                if (!TextUtils.equals(ownerUserIdString, "0") && !TextUtils.equals(author.getUid(), ownerUserIdString) && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(ownerUserIdString)) != null) {
                    arrayList.add(new PublisherInfo(ownerUserIdString, Long.valueOf(longOrNull.longValue()), Integer.valueOf(iLIZ), Long.valueOf(localCreateTime), Long.valueOf(roomId), new HashMap()));
                }
            } else if (next.isLive()) {
                IRoom liveRoom2 = next.getLiveRoom();
                if (liveRoom2 != null && (ownerUserIdString2 = liveRoom2.getOwnerUserIdString()) != null) {
                    str = ownerUserIdString2;
                }
                Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                if (longOrNull3 != null) {
                    jLongValue3 = longOrNull3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                C924940a4H c924940a4H2 = C924940a4H.LIZ;
                String eventType2 = checkLiveStatusComponentV23.getEventType();
                c924940a4H2.getClass();
                int iLIZ2 = C924940a4H.LIZ(next, eventType2);
                long localCreateTime2 = next.getLocalCreateTime();
                IRoom liveRoom3 = next.getLiveRoom();
                if (liveRoom3 != null) {
                    roomId = liveRoom3.getRoomId();
                }
                arrayList.add(new PublisherInfo(str, Long.valueOf(jLongValue3), Integer.valueOf(iLIZ2), Long.valueOf(localCreateTime2), Long.valueOf(roomId), new HashMap()));
            }
        }
        if (Intrinsics.areEqual(checkLiveStatusComponentV23.getEventType(), "homepage_follow") && (tenantPublishers = checkLiveStatusComponentV23.f11028t) != null && (list = tenantPublishers.publisher_info_list) != null) {
            arrayList.addAll(list);
        }
        if (C275710AkY.LIZ.getValue().LIZIZ()) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (uid = curUser.getUid()) != null) {
                str = uid;
            }
            Long longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull4 != null) {
                jLongValue = longOrNull4.longValue();
            } else {
                jLongValue = 0;
            }
            arrayList.add(new PublisherInfo(str, Long.valueOf(jLongValue), 0, 0L, 0L, new HashMap()));
        }
        TenantPublishers tenantPublishers2 = new TenantPublishers(arrayList, str3, checkLiveStatusComponentV23.p, checkLiveStatusComponentV23.q, Long.valueOf(System.currentTimeMillis()));
        CheckLiveStatusComponentV2 checkLiveStatusComponentV24 = (CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1;
        LiveFeedHelper liveFeedHelper3 = checkLiveStatusComponentV24.u;
        String scene2 = checkLiveStatusComponentV24.getEventType();
        C274730Aiy callback = ((CheckLiveStatusComponentV2) aCallableS13S1100000_22.l1).B;
        liveFeedHelper3.getClass();
        Intrinsics.checkNotNullParameter(scene2, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!liveFeedHelper3.LJFF) {
            liveFeedHelper3.LJFF = true;
            liveFeedHelper3.LJIL();
        }
        liveFeedHelper3.LJI().LIZLLL(scene2, tenantPublishers2, callback);
        return Unit.INSTANCE;
    }

    public ACallableS13S1100000_22(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
