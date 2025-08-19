package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS175S0000000_5;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS35S0110000_49;
import Y.AFunctionS71S0110000_49;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.livesdk.feed.ApiCallBack;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1EOB, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EOB implements InterfaceC19895912mA<FeedItem> {
    public final String a;
    public final FeedApi b;
    public String c;
    public String d = "feed_loadmore";
    public final InterfaceC2284591ENq e;
    public final C1EOM f;
    public final InterfaceC2284511ENi g;
    public final PublishSubject<String> h;
    public final PublishSubject<String> i;
    public final ApiCallBack j;
    public final PublishSubject<List<ImageModel>> k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public C1EN0 f4804m;

    @Override // X.InterfaceC19895912mA
    public final Observable bG0(boolean z, Long l) {
        Observable<C288390BBy<FeedItem, FeedExtra>> observableFeed;
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String strRelease = "";
        if (filter != null) {
            if (!filter.getMap().containsKey("enter_from_merge")) {
                str = "";
            } else {
                str = filter.getMap().get("enter_from_merge");
            }
            if (filter.getMap().containsKey("enter_method")) {
                strRelease = filter.getMap().get("enter_method");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(strRelease);
            strRelease = StringBuilderCache.release(sb);
        }
        HashMap map = new HashMap();
        C1EN0 c1en0 = this.f4804m;
        if (c1en0 != null) {
            if (c1en0.LIZ) {
                map.put("is_first_req", Boolean.TRUE);
            }
            int i = this.f4804m.LIZLLL;
            if (i > 0) {
                map.put("hometown_city_code", Integer.valueOf(i));
            }
        }
        if (z) {
            ((BaseFeedRepository) this.j).LIZIZ(ApiCallBack.ApiType.REFRESH);
            LiveFeedSettings.REFRESH_SHOW_SANDBOX_ROOM.getValue().booleanValue();
            C1EN0 c1en02 = this.f4804m;
            if (c1en02 != null && !TextUtils.isEmpty(c1en02.LIZIZ)) {
                observableFeed = this.b.feed(this.a, 0L, strRelease, map);
            } else {
                observableFeed = this.b.feed(this.a, 0L, this.c, strRelease, map);
            }
            this.h.onNext(this.c);
            C286260B3t.LIZJ = false;
            C286260B3t.LIZLLL = SystemClock.elapsedRealtime();
            C286260B3t.LIZ++;
        } else {
            ((BaseFeedRepository) this.j).LIZIZ(ApiCallBack.ApiType.LOAD_MORE);
            observableFeed = this.b.feed(this.a, l.longValue(), this.d, strRelease, map);
            this.h.onNext(this.d);
            this.i.onNext(this.d);
        }
        this.f4804m = null;
        return observableFeed.map(new AFunctionS71S0110000_49(this, z, 1)).doOnNext(new AConsumerS136S0100000_49(this, 108)).doOnNext(new AConsumerS175S0000000_5(4)).doOnNext(new AConsumerS136S0100000_49(this, 109)).doOnError(new AConsumerS35S0110000_49(this, z, 1));
    }

    public C1EOB(String str, FeedApi feedApi, InterfaceC2284591ENq interfaceC2284591ENq, InterfaceC2284511ENi interfaceC2284511ENi, PublishSubject publishSubject, ApiCallBack apiCallBack, PublishSubject publishSubject2, PublishSubject publishSubject3, String str2, C1EOI c1eoi, C1ENP c1enp, PublishSubject publishSubject4) {
        this.c = "enter_auto";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.l = compositeDisposable;
        this.a = str;
        this.b = feedApi;
        this.f = c1eoi;
        this.g = interfaceC2284511ENi;
        this.e = interfaceC2284591ENq;
        this.h = publishSubject2;
        this.j = apiCallBack;
        this.i = publishSubject3;
        this.c = str2;
        compositeDisposable.add(publishSubject.subscribe(new AConsumerS136S0100000_49(this, 107), new AConsumerS182S0000000_19(38)));
        this.k = publishSubject4;
    }
}
