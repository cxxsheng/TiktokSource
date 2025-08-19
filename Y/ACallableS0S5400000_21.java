package Y;

import X.C0YR2;
import X.C0YWY;
import X.C8398039t;
import X.C861680XkR;
import X.C863290Xn2;
import X.C874000YAh;
import X.C876050YIe;
import X.InterfaceC1992507kW;
import android.view.View;
import bolts.Task;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ACallableS0S5400000_21 implements Callable {
    public final int $t;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS0S5400000_21 r14) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S5400000_21.call$0(Y.ACallableS0S5400000_21):java.lang.Object");
    }

    public static final Object call$1(ACallableS0S5400000_21 aCallableS0S5400000_21) {
        ShortAnswer shortAnswer;
        String str;
        int followStatus;
        String answerText;
        int i;
        int i2;
        Integer numValueOf;
        String str2;
        long currentPosition;
        String string;
        PlayProgressStruct playProgressStruct;
        IPlayerManager iPlayerManager;
        VideoAbstract videoAbstract;
        String contentText;
        User author;
        VideoAbstract videoAbstract2 = ((SearchMixVideoViewHolder) aCallableS0S5400000_21.l5).b.videoAbstract;
        String str3 = null;
        if (videoAbstract2 != null) {
            shortAnswer = videoAbstract2.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent((ItemMobParam) aCallableS0S5400000_21.l6);
        videoPlayMobEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(((Aweme) aCallableS0S5400000_21.l7).getAid());
        videoPlayMobEvent.LIZJ = aCallableS0S5400000_21.s0;
        videoPlayMobEvent.LJJLIIIJJIZ = aCallableS0S5400000_21.s1;
        videoPlayMobEvent.LJJJJJ((Aweme) aCallableS0S5400000_21.l7);
        videoPlayMobEvent.LJJLIIIJLLLLLLLZ = ((ItemMobParam) aCallableS0S5400000_21.l6).LJFF;
        videoPlayMobEvent.LJIJJLI = aCallableS0S5400000_21.s2;
        if (!((INearbyService) aCallableS0S5400000_21.l8).LLLLLILLIL().LIZ((Aweme) aCallableS0S5400000_21.l7)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        videoPlayMobEvent.LJJJJLI = str;
        videoPlayMobEvent.LJJJJJL = ((INearbyService) aCallableS0S5400000_21.l8).LLLLLILLIL().LIZLLL((Aweme) aCallableS0S5400000_21.l7, TokenCert.Companion.with("bpea-nearby_search_mix_video_vh_auto_video_play_get_mob_distance_from_cache"));
        videoPlayMobEvent.LJJJJL = ((INearbyService) aCallableS0S5400000_21.l8).getCurrentCityCode();
        videoPlayMobEvent.LJJIJIIJIL = ((ItemMobParam) aCallableS0S5400000_21.l6).LJJIFFI.invoke((Aweme) aCallableS0S5400000_21.l7);
        videoPlayMobEvent.LJJLJLI = aCallableS0S5400000_21.s3;
        int i3 = 0;
        videoPlayMobEvent.LJJLIIJ = 0;
        videoPlayMobEvent.appendExtraParams(C0YR2.LIZLLL((Aweme) aCallableS0S5400000_21.l7, "video_play", ((SearchMixVideoViewHolder) aCallableS0S5400000_21.l5).p1));
        Aweme aweme = (Aweme) aCallableS0S5400000_21.l7;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = 0;
        }
        String strValueOf = String.valueOf(followStatus);
        videoPlayMobEvent.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayMobEvent.LJ("relation_tag", strValueOf, c8398039t);
        videoPlayMobEvent.LJ("mix_pic_type", aCallableS0S5400000_21.s4, c8398039t);
        videoPlayMobEvent.LJ("is_aladdin", "0", c8398039t);
        videoPlayMobEvent.LJ("has_abstract", C863290Xn2.LIZ((Aweme) aCallableS0S5400000_21.l7), c8398039t);
        if (shortAnswer != null) {
            answerText = shortAnswer.getAnswerText();
        } else {
            answerText = null;
        }
        if (answerText != null && answerText.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        videoPlayMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        videoPlayMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
        if (shortAnswer != null) {
            i3 = 1;
        }
        videoPlayMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
        Aweme aweme2 = (Aweme) aCallableS0S5400000_21.l7;
        if (aweme2 != null && (videoAbstract = aweme2.videoAbstract) != null) {
            numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
        } else {
            numValueOf = null;
        }
        videoPlayMobEvent.LJ("has_part", String.valueOf(numValueOf), c8398039t);
        videoPlayMobEvent.LJ("chapter_type", C874000YAh.LIZ((Aweme) aCallableS0S5400000_21.l7), c8398039t);
        videoPlayMobEvent.LJ("has_summary", C874000YAh.LJII((Aweme) aCallableS0S5400000_21.l7), c8398039t);
        videoPlayMobEvent.LJ("has_fullsummary", C874000YAh.LJFF((Aweme) aCallableS0S5400000_21.l7), c8398039t);
        SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aCallableS0S5400000_21.l5;
        Aweme aweme3 = searchMixVideoViewHolder.b;
        View itemView = searchMixVideoViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        videoPlayMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
        Map<String, String> mapR2 = ((SearchMixVideoViewHolder) aCallableS0S5400000_21.l5).R2();
        if (mapR2 != null) {
            str3 = mapR2.get("search_params");
        }
        videoPlayMobEvent.getClass();
        videoPlayMobEvent.LJ("search_params", str3, c8398039t);
        if (((SearchMixVideoViewHolder) aCallableS0S5400000_21.l5).b.isAwemeFromXiGua()) {
            str2 = "xigua_unauth";
        } else {
            str2 = "douyin";
        }
        videoPlayMobEvent.LJ("video_source", str2, c8398039t);
        Aweme aweme4 = (Aweme) aCallableS0S5400000_21.l7;
        SearchMixVideoViewHolder searchMixVideoViewHolder2 = (SearchMixVideoViewHolder) aCallableS0S5400000_21.l5;
        if (aweme4.isAd() && C861680XkR.LIZ()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
            Intrinsics.checkNotNull(videoPlayMobEvent);
            C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayMobEvent, true);
        }
        if (ContinuePlayTimeMobExp.LIZ()) {
            C0YWY c0ywy = searchMixVideoViewHolder2.U4;
            if (c0ywy != null && (iPlayerManager = c0ywy.LJI) != null) {
                currentPosition = iPlayerManager.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            videoPlayMobEvent.LIZLLL("start_moment", String.valueOf(currentPosition));
            Aweme aweme5 = searchMixVideoViewHolder2.b;
            if (aweme5 == null || (playProgressStruct = aweme5.playProgress) == null || (string = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                string = "";
            }
            videoPlayMobEvent.LIZLLL("server_progress_moment", string);
        }
        videoPlayMobEvent.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS0S5400000_21(Object obj, Task<SuggestWordResponse> task, String str, String str2, Integer num, String str3, String str4, String str5, ItemMobParam itemMobParam, TrendingSource trendingSource) {
        this.$t = trendingSource;
        this.l5 = obj;
        this.s0 = task;
        this.s1 = str;
        this.l6 = str2;
        this.s2 = num;
        this.s3 = str3;
        this.s4 = str4;
        this.l7 = str5;
        this.l8 = itemMobParam;
    }
}
