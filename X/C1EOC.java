package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS175S0000000_5;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS35S0110000_49;
import Y.AFunctionS71S0110000_49;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.ApiCallBack;
import com.bytedance.android.livesdk.feed.LiveHistoryViewModel;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EOC, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EOC implements InterfaceC19895912mA<FeedItem> {
    public long a;
    public int b;
    public final String c;
    public final FeedApi d;
    public final String e;
    public String f;
    public String g;
    public final InterfaceC2284591ENq h;
    public final C1EOL i;
    public final InterfaceC2284511ENi j;
    public final PublishSubject<String> k;
    public final PublishSubject<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final FeedDataKey f4805m;
    public final ApiCallBack n;
    public final PublishSubject<List<ImageModel>> o;
    public final CompositeDisposable p;
    public final boolean q;

    @Override // X.InterfaceC19895912mA
    public final Observable bG0(boolean z, Long l) {
        Observable<C288390BBy<FeedItem, FeedExtra>> observableLIZ;
        C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        Integer numUT = null;
        long jOs = -1;
        if (z) {
            ((BaseFeedRepository) this.n).LIZIZ(ApiCallBack.ApiType.REFRESH);
            int i = !this.f.equals(this.e) ? 1 : 0;
            LiveFeedSettings.REFRESH_SHOW_SANDBOX_ROOM.getValue().booleanValue();
            String str = this.c;
            String str2 = this.f;
            String strLIZ = ((C1EOD) this.i).LIZ(false);
            C1EOG c1eog = ((C1EOD) this.i).LIZ.v;
            if (c1eog != null) {
                jOs = c1eog.os();
            }
            C1EOG c1eog2 = ((C1EOD) this.i).LIZ.v;
            if (c1eog2 != null) {
                numUT = c1eog2.uT();
            }
            observableLIZ = LIZ(str, 0L, str2, strLIZ, jOs, i, numUT);
            if (this.q && C0BIY.LIZ.getValue().LIZJ()) {
                observableLIZ = Observable.zip(observableLIZ, LiveHistoryViewModel.LIZ(), new BiFunction() { // from class: X.12i3
                    @Override // io.reactivex.functions.BiFunction
                    public final Object apply(Object obj, Object historyRes) {
                        List<T> list;
                        List<T> list2;
                        List<T> list3;
                        FeedItem feedItem;
                        FeedItem feedItem2;
                        FeedItem feedItem3;
                        C288390BBy recRes = (C288390BBy) obj;
                        Intrinsics.checkNotNullParameter(recRes, "recRes");
                        Intrinsics.checkNotNullParameter(historyRes, "historyRes");
                        List<T> list4 = recRes.LIZIZ;
                        if (list4 != 0 && list4.size() > 0 && (((list = recRes.LIZIZ) != 0 && (feedItem3 = (FeedItem) list.get(0)) != null && feedItem3.type == 1001) || (((list2 = recRes.LIZIZ) != 0 && (feedItem2 = (FeedItem) list2.get(0)) != null && feedItem2.type == 23) || ((list3 = recRes.LIZIZ) != 0 && (feedItem = (FeedItem) list3.get(0)) != null && feedItem.type == 6)))) {
                            recRes.LIZIZ.add(1, historyRes);
                            return recRes;
                        }
                        recRes.LIZIZ.add(0, historyRes);
                        return recRes;
                    }
                });
            }
            this.k.onNext(this.f);
        } else {
            ((BaseFeedRepository) this.n).LIZIZ(ApiCallBack.ApiType.LOAD_MORE);
            C1EOL c1eol = this.i;
            String strKq = this.c;
            C1EOG c1eog3 = ((C1EOD) c1eol).LIZ.v;
            if (c1eog3 != null) {
                strKq = c1eog3.kq(strKq);
            }
            C1EOL c1eol2 = this.i;
            String strKq2 = this.c;
            C1EOG c1eog4 = ((C1EOD) c1eol2).LIZ.v;
            if (c1eog4 != null) {
                strKq2 = c1eog4.kq(strKq2);
            }
            long jLongValue = l.longValue();
            String str3 = this.g;
            String strLIZ2 = ((C1EOD) this.i).LIZ(!TextUtils.equals(strKq, this.c));
            C1EOG c1eog5 = ((C1EOD) this.i).LIZ.v;
            if (c1eog5 != null) {
                jOs = c1eog5.os();
            }
            C1EOG c1eog6 = ((C1EOD) this.i).LIZ.v;
            if (c1eog6 != null) {
                numUT = c1eog6.uT();
            }
            observableLIZ = LIZ(strKq2, jLongValue, str3, strLIZ2, jOs, 2, numUT);
            this.k.onNext(this.g);
            this.l.onNext(this.g);
        }
        return observableLIZ.map(new AFunctionS71S0110000_49(this, z, 0)).doOnNext(new AConsumerS136S0100000_49(this, 92)).doOnNext(new AConsumerS175S0000000_5(3)).doOnNext(new AConsumerS136S0100000_49(this, 93)).doOnError(new AConsumerS35S0110000_49(this, z, 0));
    }

    public final Observable<C288390BBy<FeedItem, FeedExtra>> LIZ(String str, long j, String str2, String str3, long j2, int i, Integer num) {
        String strLIZ = str;
        long rawOffset = TimeZone.getDefault().getRawOffset() / 1000;
        HashMap map = new HashMap();
        map.put("action_type", str2);
        ((C1EOD) this.i).LIZ.getClass();
        ((C1EOD) this.i).LIZ.getClass();
        map.put("req_from", str2);
        long cameraId = 0;
        if (j2 > 0) {
            map.put("draw_room_tag_id", Long.valueOf(j2));
        }
        FeedDataKey feedDataKey = this.f4805m;
        if (feedDataKey != null && TextUtils.equals(feedDataKey.b, "drawer_chosen")) {
            map.put("offset", Long.valueOf(this.a));
            map.put("offset_type", Integer.valueOf(this.b));
            map.put("time_zone_offset", Long.valueOf(rawOffset));
        }
        if (num != null) {
            map.put("insert_room_reason", num);
        }
        map.put("viewed_history", C905203Yx.LIZ());
        map.put("viewed_room_details", C0B4Q.LIZ());
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1()) {
            VSCameraInfo vSCameraInfoLIZ = C1883807Jh.LIZ(roomContextVo1.getCameraId().getValue().longValue(), roomContextVo1.getRoom().getValue());
            if (vSCameraInfoLIZ != null) {
                cameraId = vSCameraInfoLIZ.getCameraId();
            }
            map.put("is_vs_config_drawer", 1);
            map.put("camera_id", Long.valueOf(cameraId));
            map.put("draw_room_id", Long.valueOf(roomContextVo1.getRoom().getValue().getId()));
            map.put("draw_room_owner_id", roomContextVo1.getRoom().getValue().getAnchorId());
            map.put("show_type", 3);
            map.put("need_map", 1);
            map.put("source_key", "vs_config_drawer_live_cover");
            strLIZ = C5796027r.LIZ(strLIZ, Arrays.asList("show_type", "need_map", "source_key"));
        }
        return this.d.drawerFeed(strLIZ, j, str3, map);
    }

    public C1EOC(String str, FeedApi feedApi, InterfaceC2284591ENq interfaceC2284591ENq, InterfaceC2284511ENi interfaceC2284511ENi, PublishSubject publishSubject, ApiCallBack apiCallBack, PublishSubject publishSubject2, PublishSubject publishSubject3, String str2, C1EOD c1eod, C1ENP c1enp, FeedDataKey feedDataKey, PublishSubject publishSubject4, Boolean bool) {
        this.e = "enter_auto";
        this.f = "enter_auto";
        this.g = "feed_loadmore";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.p = compositeDisposable;
        this.c = str;
        this.d = feedApi;
        this.i = c1eod;
        this.j = interfaceC2284511ENi;
        this.h = interfaceC2284591ENq;
        this.f4805m = feedDataKey;
        this.k = publishSubject2;
        this.n = apiCallBack;
        this.l = publishSubject3;
        this.f = str2;
        this.e = str2;
        this.q = bool.booleanValue();
        c1eod.LIZ.getClass();
        c1eod.LIZ.getClass();
        this.g = "feed_loadmore";
        compositeDisposable.add(publishSubject.subscribe(new AConsumerS136S0100000_49(this, 91), new AConsumerS182S0000000_19(12)));
        this.o = publishSubject4;
    }
}
