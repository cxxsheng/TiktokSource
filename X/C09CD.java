package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09CD, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CD implements InterfaceC1685070tqI {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<Long> LIZLLL;
    public String LJ;

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayFinishEvent() {
        return LJFF();
    }

    public final Map<String, Object> LJFF() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ChanFeedVideoStruct chanFeedVideoStruct = this.LIZ.chanFeedVideo;
        if (chanFeedVideoStruct != null && (str = chanFeedVideoStruct.yummeBoostId) != null) {
            linkedHashMap.put("boost_task_id", str);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> commonParams() {
        Integer numValueOf;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(MLVideoCommonMobExtentionsKt.LJFF(this.LIZ, "homepage_mediumvideo"));
        linkedHashMap.put("enter_from", "homepage_mediumvideo");
        linkedHashMap.put("enter_method", "feed_auto");
        linkedHashMap.put("action_type", "auto");
        User author = this.LIZ.getAuthor();
        if (author != null) {
            numValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("relation_tag", String.valueOf(numValueOf));
        linkedHashMap.put("show_order", String.valueOf(this.LIZIZ));
        linkedHashMap.put("play_method", "big_card_auto");
        boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
        String str = ProfileManager.VERSION;
        if (!zIsAppBackground) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_background_mode", obj);
        if (!KeepBgPlayServiceImpl.LJFF().LIZJ()) {
            str = "0";
        }
        linkedHashMap.put("background_mode_on", str);
        return linkedHashMap;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayEvent() {
        long jLongValue;
        String string;
        PlayProgressStruct playProgressStruct;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJFF());
        if (ContinuePlayTimeMobExp.LIZ()) {
            Long lInvoke = this.LIZLLL.invoke();
            if (lInvoke != null) {
                jLongValue = lInvoke.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap.put("start_moment", String.valueOf(jLongValue));
            Aweme aweme = this.LIZ;
            if (aweme == null || (playProgressStruct = aweme.playProgress) == null || (string = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("server_progress_moment", string);
            if (ContinuePlayConditionOpt.LIZ()) {
                OptAllSceneStrategy optAllSceneStrategy = OptAllSceneStrategy.LIZ;
                Aweme aweme2 = this.LIZ;
                optAllSceneStrategy.getClass();
                if (OptAllSceneStrategy.LIZ(aweme2)) {
                    linkedHashMap.put("relay_strategy", String.valueOf(ContinuePlayConditionOptConfigExp.LIZ().LIZJ));
                    linkedHashMap.put("relay_local_record", String.valueOf(ContinuePlayDiskCacheExp.LIZIZ().LIZ()));
                }
            }
        }
        this.LJ = MLFilterTabManager.LIZIZ;
        return linkedHashMap;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayTimeEvent() {
        long jLongValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJFF());
        linkedHashMap.put("is_diff_id", Integer.valueOf(ObjectExtKt.toInt(!Intrinsics.areEqual(this.LIZJ.invoke(), this.LIZ.getAid()))));
        if (ContinuePlayTimeMobExp.LIZ()) {
            Long lInvoke = this.LIZLLL.invoke();
            if (lInvoke != null) {
                jLongValue = lInvoke.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap.put("end_moment", String.valueOf(jLongValue));
        }
        linkedHashMap.put("sub_tab_name", this.LJ);
        return linkedHashMap;
    }

    public C09CD(Aweme aweme, int i, Function0<String> getPlayingId, Function0<Long> getPlayPosition) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(getPlayingId, "getPlayingId");
        Intrinsics.checkNotNullParameter(getPlayPosition, "getPlayPosition");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = getPlayingId;
        this.LIZLLL = getPlayPosition;
        this.LJ = MLFilterTabManager.LIZIZ;
    }
}
