package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.userservice.bean.FollowDetailInfo;
import java.util.LinkedHashMap;

/* renamed from: X.10hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19359710hs extends C0G80<FollowStatus> {
    public C19358710hi a;
    public final /* synthetic */ C19359210hn b;

    public C19359710hs(C19359210hn c19359210hn) {
        this.b = c19359210hn;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        Object obj;
        if (objArr != null && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof C19358710hi)) {
            this.b.getClass();
            return true;
        }
        CrashlyticsWrapper.catchException(new IllegalArgumentException("Illegal arguments for follow request"));
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C19358710hi c19358710hi = (C19358710hi) objArr[0];
        this.a = c19358710hi;
        this.b.f = c19358710hi.LIZ;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC19358610hh(this, c19358710hi, new FollowDetailInfo(c19358710hi.LJIJJLI, c19358710hi.LJIL)), 0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(final android.os.Message r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19359710hs.handleMsg(android.os.Message):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJIIJJI(int i, Aweme aweme, String str, String str2, FollowStatus followStatus) {
        int followStatus2;
        if (str != null) {
            if (i == 1) {
                if (aweme != null && aweme.isAd()) {
                    int i2 = 0;
                    if (followStatus != null && followStatus.getFollowStatus() != 0) {
                        switch (str.hashCode()) {
                            case -906336856:
                                if (str.equals("search")) {
                                    FeedRawAdLogServiceImpl.LJLLI().LJJLIIIJILLIZJL(AppContextManager.INSTANCE.getApplicationContext(), aweme, followStatus, str2);
                                    break;
                                }
                                break;
                            case -485371922:
                                if (str.equals("homepage")) {
                                    FeedRawAdLogServiceImpl.LJLLI().LJLILLLLZI(AppContextManager.INSTANCE.getApplicationContext(), aweme, followStatus);
                                    break;
                                }
                                break;
                            case 3138974:
                                if (str.equals("feed")) {
                                    VSEpisodeStruct episodeStruct = aweme.getEpisodeStruct();
                                    Episode episode = null;
                                    if (episodeStruct != null && episodeStruct.episode != null && CommonAdDataBaseUtils.LJJJJL(aweme)) {
                                        VSEpisodeStruct episodeStruct2 = aweme.getEpisodeStruct();
                                        if (episodeStruct2 != null) {
                                            episode = episodeStruct2.episode;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        if (episode != null) {
                                            linkedHashMap.put("room_id", Long.valueOf(episode.roomId));
                                            linkedHashMap.put("vs_episode_id", Long.valueOf(episode.id));
                                            linkedHashMap.put("author_id", Long.valueOf(episode.ownerUserId));
                                        }
                                        if (followStatus != null && followStatus.isCheating()) {
                                            i2 = 1;
                                        }
                                        linkedHashMap.put("is_cheated_follow", Integer.valueOf(i2));
                                        if (followStatus != null) {
                                            followStatus2 = followStatus.getFollowStatus();
                                        } else {
                                            followStatus2 = 1;
                                        }
                                        linkedHashMap.put("follow_status", Integer.valueOf(followStatus2));
                                        FeedRawAdLogServiceImpl.LJLLI().onAdEvent(aweme, "draw_ad", "follow_success", null, linkedHashMap);
                                        break;
                                    } else {
                                        FeedRawAdLogServiceImpl.LJLLI().LJLJL(AppContextManager.INSTANCE.getApplicationContext(), aweme, followStatus, str2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }
            } else if (i != 1) {
                return;
            }
            if (CommonAdDataBaseUtils.LJJJLL(aweme)) {
                if (!str.equals("homepage")) {
                    if (str.equals("feed")) {
                        FeedRawAdLogServiceImpl.LJLLI().LJLIIIL(AppContextManager.INSTANCE.getApplicationContext(), aweme, followStatus);
                        return;
                    }
                    return;
                }
                FeedRawAdLogServiceImpl.LJLLI().LIZJ(AppContextManager.INSTANCE.getApplicationContext(), aweme, followStatus);
            }
        }
    }
}
