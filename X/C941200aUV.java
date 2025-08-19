package X;

import Y.AConsumerS143S0300000_22;
import Y.AConsumerS184S0000000_22;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0aUV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941200aUV implements InterfaceC1012760cLv {
    public static final Long LJIIIIZZ = 0L;
    public static final C941230aUY LJIIIZ;
    public final Map<Long, Long> LIZ = new HashMap(20);
    public final Map<Long, Long> LIZIZ = new HashMap(20);
    public final LruCache<Long, Long> LIZJ = new LruCache<>(19);
    public final Map<Long, Long> LIZLLL = new HashMap(20);
    public final Map<Long, Long> LJ = new HashMap(20);
    public RunnableC941190aUU LJFF = null;
    public final ArrayDeque<RunnableC941190aUU> LJI = new ArrayDeque<>(10);
    public final LiveStateApi LJII;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aUY] */
    static {
        LiveHostOuterService.LJ().LJJJJLI();
        LJIIIZ = new AbstractC938810aQe<C941200aUV>() { // from class: X.0aUY
            @Override // X.AbstractC938810aQe
            public final C941200aUV LIZ() {
                return new C941200aUV();
            }
        };
    }

    public static long LJ() {
        try {
            return LiveHostOuterService.LJ().LJJJJLI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv58", "autlivsta1int6mil", "java/lang/Exception", ProfileManager.VERSION);
            return 60000L;
        }
    }

    public final void LJIIIZ() {
        RunnableC941190aUU runnableC941190aUU = this.LJFF;
        if (runnableC941190aUU != null && runnableC941190aUU.a) {
            return;
        }
        RunnableC941190aUU runnableC941190aUUPollLast = this.LJI.pollLast();
        this.LJFF = runnableC941190aUUPollLast;
        if (runnableC941190aUUPollLast == null) {
            return;
        }
        runnableC941190aUUPollLast.run();
    }

    public C941200aUV() {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        this.LJII = (LiveStateApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(LiveStateApi.class);
    }

    public final Long LJFF(Long l) {
        return (Long) ((HashMap) this.LJ).get(l);
    }

    @Override // X.InterfaceC1012760cLv
    public final void removeCache(long j) {
        ((HashMap) this.LIZ).remove(Long.valueOf(j));
        ((HashMap) this.LIZIZ).remove(Long.valueOf(j));
        this.LIZJ.remove(Long.valueOf(j));
    }

    @Override // X.InterfaceC1012760cLv
    public final void LIZIZ(List<Aweme> list) throws NumberFormatException {
        if (!(!LiveHostOuterService.LJ().LJJIZ()) && !CollectionUtils.isEmpty(list)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Aweme aweme : list) {
                if (aweme.getAuthor() != null && (aweme.isLive() || aweme.getAuthor().isLive())) {
                    LJI(jCurrentTimeMillis, aweme.getAuthor());
                }
                LIZLLL(jCurrentTimeMillis, aweme.getAuthor());
                if (aweme.isLive()) {
                    if (aweme.getLiveRoom() != null && aweme.getLiveRoom().getId() > LJIIIIZZ.longValue()) {
                        if (aweme.getLiveRoom() != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preview success roomid:");
                            sb.append(aweme.getLiveRoom().getId());
                            ALog.e("ttlive_nearby_aweme", StringBuilderCache.release(sb));
                        }
                    } else if (C912940Zkv.LIZJ() != null) {
                        C912940Zkv.LIZJ().monitorStatus("ttlive_nearby_invalid_aweme", 1, new JSONObject());
                    }
                } else if (aweme.getAuthor() != null && aweme.getAuthor().isLive()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("success roomid:");
                    sb2.append(aweme.getAuthor().roomId);
                    ALog.e("ttlive_nearby_aweme", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @Override // X.InterfaceC1012760cLv
    public final void LIZJ(List<FollowFeed> list) throws NumberFormatException {
        if (!(!LiveHostOuterService.LJ().LJJIZ()) && list != null && !CollectionUtils.isEmpty(list)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (FollowFeed followFeed : list) {
                if (followFeed != null) {
                    if (followFeed.getFeedType() == 65298) {
                        RoomFeedCellStruct roomStruct = followFeed.getRoomStruct();
                        if (roomStruct == null) {
                            if (C912940Zkv.LIZJ() != null) {
                                C912940Zkv.LIZJ().monitorStatus("ttlive_follow_invalid_aweme", 1, new JSONObject());
                            }
                        } else {
                            Room room = (Room) ModelXCastToKt.getFlexOriginInstance(roomStruct.getRoom());
                            if (room == null) {
                                if (C912940Zkv.LIZJ() != null) {
                                    C912940Zkv.LIZJ().monitorStatus("ttlive_follow_invalid_aweme", 1, new JSONObject());
                                }
                            } else {
                                if (room.getId() <= LJIIIIZZ.longValue()) {
                                    if (C912940Zkv.LIZJ() != null) {
                                        C912940Zkv.LIZJ().monitorStatus("ttlive_follow_invalid_aweme", 1, new JSONObject());
                                    }
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("preview success roomid:");
                                    sb.append(room.getId());
                                    ALog.e("ttlive_follow_aweme", StringBuilderCache.release(sb));
                                }
                                User userLIZJ = C269030AZm.LIZJ(room.getOwner());
                                if (userLIZJ != null) {
                                    userLIZJ.roomId = room.getId();
                                }
                                LJI(jCurrentTimeMillis, userLIZJ);
                                LIZLLL(jCurrentTimeMillis, userLIZJ);
                            }
                        }
                    } else {
                        Aweme aweme = followFeed.getAweme();
                        if (aweme != null) {
                            if (aweme.getAuthor() != null && aweme.getAuthor().isLive()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("success roomid:");
                                sb2.append(aweme.getAuthor().roomId);
                                ALog.e("ttlive_follow_aweme", StringBuilderCache.release(sb2));
                            }
                            LJI(jCurrentTimeMillis, aweme.getAuthor());
                            LIZLLL(jCurrentTimeMillis, aweme.getAuthor());
                        }
                    }
                }
            }
        }
    }

    public final void LJIIJ(long j, long j2) {
        ((HashMap) this.LJ).put(Long.valueOf(j), Long.valueOf(j2));
    }

    public final void LIZLLL(long j, User user) throws NumberFormatException {
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            Long lValueOf = Long.valueOf(user.getUid());
            ((HashMap) this.LJ).put(lValueOf, Long.valueOf(user.roomId));
            ((HashMap) this.LIZLLL).put(lValueOf, Long.valueOf(j));
        }
    }

    public final void LJI(long j, User user) throws NumberFormatException {
        if (!(!LiveHostOuterService.LJ().LJJIZ()) && user != null && !TextUtils.isEmpty(user.getUid())) {
            Long lValueOf = Long.valueOf(user.getUid());
            long j2 = user.roomId;
            if (j2 != 0) {
                ((HashMap) this.LIZ).put(lValueOf, Long.valueOf(j2));
                ((HashMap) this.LIZIZ).put(lValueOf, Long.valueOf(j));
                this.LIZJ.put(lValueOf, Long.valueOf(user.roomId));
            }
        }
    }

    public final void LJII(User user, Consumer consumer) {
        Set<Long> set;
        if (!(!LiveHostOuterService.LJ().LJJIZ()) && !TextUtils.isEmpty(user.getUid())) {
            Long lValueOf = Long.valueOf(user.getUid());
            RunnableC941190aUU runnableC941190aUU = this.LJFF;
            if (runnableC941190aUU != null && (set = runnableC941190aUU.d) != null && ((HashSet) set).contains(lValueOf)) {
                ((ArrayList) this.LJFF.e).add(consumer);
            } else {
                this.LJI.addFirst(new RunnableC941190aUU(this, lValueOf, Long.valueOf(user.roomId), consumer));
                LJIIIZ();
            }
        }
    }

    @Override // X.InterfaceC1012760cLv
    public final void LIZ(User user, final C1012750cLu c1012750cLu) throws NumberFormatException {
        final long j;
        Observable<LiveStateResponse> observableLiveStatesWithScene;
        long jLongValue = 0;
        try {
            j = Long.parseLong(user.getUid());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv58", "refsinus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            j = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((HashMap) this.LIZLLL).get(Long.valueOf(j));
        if (l != null) {
            jLongValue = l.longValue();
        }
        if (jCurrentTimeMillis - Long.valueOf(jLongValue).longValue() < LJ()) {
            try {
                c1012750cLu.accept((Long) ((HashMap) this.LJ).get(Long.valueOf(j)));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.fee9.liv58", "refsinus", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResult:");
                sb.append(Log.getStackTraceString(e2));
                CrashlyticsWrapper.log("LiveStateManager", StringBuilderCache.release(sb));
                return;
            }
        }
        if (CollectionUtils.isEmpty(null)) {
            String strSubstring = user.getUid() + Constants.ACCEPT_TIME_SEPARATOR_SP;
            if (strSubstring.endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
            if (TextUtils.isEmpty(null)) {
                observableLiveStatesWithScene = this.LJII.liveStates(strSubstring);
            } else {
                observableLiveStatesWithScene = this.LJII.liveStatesWithScene(null, strSubstring);
            }
            observableLiveStatesWithScene.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0aUW
                public final /* synthetic */ List d = null;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws NumberFormatException {
                    long j2;
                    C941200aUV c941200aUV = this.a;
                    Consumer consumer = c1012750cLu;
                    long j3 = j;
                    List<User> list = this.d;
                    LiveStateResponse liveStateResponse = (LiveStateResponse) obj;
                    c941200aUV.getClass();
                    if (liveStateResponse != null && consumer != null) {
                        Map map = liveStateResponse.b.LIZ;
                        if (map == null) {
                            map = new HashMap(0);
                        }
                        Long l2 = (Long) map.get(Long.valueOf(j3));
                        if (l2 == null) {
                            l2 = 0L;
                        }
                        if (l2.longValue() != 0) {
                            ((HashMap) c941200aUV.LIZ).put(Long.valueOf(j3), l2);
                            ((HashMap) c941200aUV.LIZIZ).put(Long.valueOf(j3), Long.valueOf(System.currentTimeMillis()));
                        }
                        ((HashMap) c941200aUV.LJ).put(Long.valueOf(j3), l2);
                        ((HashMap) c941200aUV.LIZLLL).put(Long.valueOf(j3), Long.valueOf(System.currentTimeMillis()));
                        if (!CollectionUtils.isEmpty(list)) {
                            for (User user2 : list) {
                                if (user2 != null) {
                                    try {
                                        j2 = Long.parseLong(user2.getUid());
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.fee9.liv58", "apretca", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                        j2 = 0;
                                    }
                                    Long l3 = (Long) map.get(Long.valueOf(j2));
                                    if (l3 == null) {
                                        l3 = 0L;
                                    }
                                    if (l3.longValue() != 0) {
                                        ((HashMap) c941200aUV.LIZ).put(Long.valueOf(j2), l3);
                                        ((HashMap) c941200aUV.LIZIZ).put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                    }
                                    ((HashMap) c941200aUV.LJ).put(Long.valueOf(j2), l3);
                                    ((HashMap) c941200aUV.LIZLLL).put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                }
                            }
                        }
                        consumer.accept(l2);
                    }
                }
            }, new AConsumerS184S0000000_22(10));
            return;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4, types: [long] */
    public final void LJIIIIZZ(List list, C634802Sx c634802Sx) throws NumberFormatException {
        long j;
        long jLongValue;
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        boolean z = false;
        while (true) {
            String str = "java/lang/Exception";
            if (!it.hasNext()) {
                break;
            }
            User user = (User) it.next();
            try {
                str = Long.parseLong(user.getUid());
                j = str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv58", "refmul1use3", str, ProfileManager.VERSION);
                j = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = (Long) ((HashMap) this.LIZLLL).get(Long.valueOf(j));
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            if (jCurrentTimeMillis - Long.valueOf(jLongValue).longValue() >= LJ()) {
                z = true;
            }
            sb.append(user.getUid());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            arrayList.add(Long.valueOf(j));
        }
        if (!z) {
            try {
                c634802Sx.accept(this.LJ);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.fee9.liv58", "refmul1use3", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResult:");
                sb2.append(Log.getStackTraceString(e2));
                CrashlyticsWrapper.log("LiveStateManager", StringBuilderCache.release(sb2));
                return;
            }
        }
        String string = sb.toString();
        if (string.endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            string = string.substring(0, string.length() - 1);
        }
        this.LJII.liveStatesWithScene("aweme_profile_recommend_head", string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS143S0300000_22(this, c634802Sx, arrayList, 3), new AConsumerS184S0000000_22(9));
    }
}
