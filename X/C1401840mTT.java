package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.digg.MomentDiggLottieViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* renamed from: X.0mTT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401840mTT extends QViewModel {
    public static final /* synthetic */ int d = 0;
    public final InterfaceC1402090mTs a;
    public final MomentDiggLottieViewModel b;
    public final C983003m5<Boolean> c;

    public C1401840mTT() {
        this(null, null);
    }

    public final void Yk1(Aweme aweme) {
        String aid;
        long jYk1;
        long favoriteTime;
        MomentDiggLottieViewModel momentDiggLottieViewModel;
        BrowseListResponse browseListResponseTW0;
        if (aweme == null || !C21629519e6.LJJJJLL(aweme) || (aid = aweme.getAid()) == null) {
            return;
        }
        long createTime = aweme.getCreateTime();
        MomentDiggLottieViewModel momentDiggLottieViewModel2 = this.b;
        if (momentDiggLottieViewModel2 != null) {
            jYk1 = momentDiggLottieViewModel2.Yk1(aid);
        } else {
            jYk1 = 0;
        }
        InterfaceC1402090mTs interfaceC1402090mTs = this.a;
        if (interfaceC1402090mTs != null && (browseListResponseTW0 = interfaceC1402090mTs.tW0(aid)) != null) {
            favoriteTime = browseListResponseTW0.getFavoriteTime();
        } else {
            favoriteTime = jYk1;
        }
        if (favoriteTime >= jYk1 && (momentDiggLottieViewModel = this.b) != null) {
            momentDiggLottieViewModel.d.put(aid, Long.valueOf(favoriteTime));
            momentDiggLottieViewModel.c.put(aid, Long.valueOf(createTime));
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markDiggReadTime aid = ");
        sb.append(aid);
        log.d("MomentFeedViewModel", StringBuilderCache.release(sb));
        this.c.LIZ(Boolean.FALSE);
    }

    public C1401840mTT(InterfaceC1402090mTs interfaceC1402090mTs, MomentDiggLottieViewModel momentDiggLottieViewModel) {
        this.a = interfaceC1402090mTs;
        this.b = momentDiggLottieViewModel;
        this.c = new C983003m5<>();
    }
}
