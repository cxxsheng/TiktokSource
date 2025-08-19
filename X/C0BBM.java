package X;

import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS11S1110000_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BBM {
    public final C0BBV LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public FeedExtra LJ;
    public boolean LJFF;
    public final CompositeDisposable LJI;

    public C0BBM(C0BBO callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = callBack;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
        sb.append("/webcast/feed/?content_type=0&channel_id=%d&hidden_banner=true");
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = 21;
        this.LIZLLL = "live_merge-live_cover";
        this.LJI = new CompositeDisposable();
    }

    public static void LIZ(FeedItem feedItem) {
        int i = feedItem.type;
        if (i == 1 || i == 2) {
            C0B2E c0b2e = feedItem.item;
            if (c0b2e instanceof Room) {
                Intrinsics.checkNotNull(c0b2e, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                Room room = (Room) c0b2e;
                room.setLog_pb(feedItem.logPb);
                User owner = room.getOwner();
                if (owner != null) {
                    owner.setLogPb(feedItem.logPb);
                }
                room.setRequestId(feedItem.resId);
                room.isFromRecommendCard = feedItem.isRecommendCard;
                room.liveReason = feedItem.liveReason;
            }
        }
    }

    public final void LIZIZ(String keyWord, boolean z) {
        long j;
        String str;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (!z) {
            this.LJ = null;
        }
        FeedExtra feedExtra = this.LJ;
        if ((feedExtra != null && !feedExtra.hasMore) || this.LJFF) {
            return;
        }
        if (feedExtra != null) {
            j = feedExtra.g;
            if (feedExtra.g != 0) {
                str = "live_search_loadmore";
            }
            String str2 = this.LIZLLL;
            String str3 = String.format(this.LIZIZ, Arrays.copyOf(new Object[]{Integer.valueOf(this.LIZJ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            Observable observableDoOnNext = ((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(str3, j, str, 0L, -1L, GeckoXAdapter.INVALID_BUCKET_ID, str2).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(186), 28)).doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 78), 295));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            this.LJFF = true;
            this.LJI.add(observableDoOnNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS11S1110000_6(this, z, keyWord, 1), 295), new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z, 19), 295)));
        }
        j = 0;
        str = "live_search_refresh";
        String str22 = this.LIZLLL;
        String str32 = String.format(this.LIZIZ, Arrays.copyOf(new Object[]{Integer.valueOf(this.LIZJ)}, 1));
        Intrinsics.checkNotNullExpressionValue(str32, "format(...)");
        Observable observableDoOnNext2 = ((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(str32, j, str, 0L, -1L, GeckoXAdapter.INVALID_BUCKET_ID, str22).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(186), 28)).doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 78), 295));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext2, "doOnNext(...)");
        this.LJFF = true;
        this.LJI.add(observableDoOnNext2.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS11S1110000_6(this, z, keyWord, 1), 295), new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z, 19), 295)));
    }
}
