package Y;

import X.C0B2E;
import X.C1EOB;
import X.C1EOC;
import X.C1EOD;
import X.C1EOI;
import X.C1EOL;
import X.C1EOM;
import X.C286270B3u;
import X.C288390BBy;
import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.ApiCallBack;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AFunctionS71S0110000_49 implements Function {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object apply$1(AFunctionS71S0110000_49 aFunctionS71S0110000_49, Object obj) {
        ApiCallBack.ApiType apiType;
        int i;
        C1EOB c1eob = (C1EOB) aFunctionS71S0110000_49.l0;
        boolean z = aFunctionS71S0110000_49.z1;
        C288390BBy c288390BBy = (C288390BBy) obj;
        c1eob.getClass();
        ArrayList arrayList = new ArrayList(c288390BBy.LIZIZ);
        FeedExtra feedExtra = (FeedExtra) c288390BBy.LIZJ;
        if (!Lists.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) it.next();
                if (feedItem != null) {
                    if (feedExtra != null && ((i = feedItem.type) == 1 || i == 14 || i == 2)) {
                        if (feedItem.item == null) {
                            feedItem.item = feedItem.getRoom();
                        }
                        Room room = (Room) feedItem.item;
                        if (feedExtra.LIZ() != null) {
                            room.setLog_pb(feedExtra.LIZ().toString());
                            if (room.getOwner() != null) {
                                room.getOwner().setLogPb(feedExtra.LIZ().toString());
                            }
                        }
                        room.setRequestId(feedItem.resId);
                    }
                    int i2 = feedItem.type;
                    if (i2 == 1 || i2 == 14) {
                        C0B2E c0b2e = feedItem.item;
                        if (c0b2e instanceof Room) {
                            Room room2 = (Room) c0b2e;
                            room2.isFromRecommendCard = feedItem.isRecommendCard;
                            room2.liveReason = feedItem.liveReason;
                        }
                    }
                    if (feedExtra != null && feedItem.type == 3) {
                        C0B2E c0b2e2 = feedItem.item;
                        if (feedExtra.LIZ() != null) {
                            feedExtra.LIZ().toString();
                            c0b2e2.getClass();
                        }
                        c0b2e2.getClass();
                    }
                }
            }
        }
        C1EOM c1eom = c1eob.f;
        if (c1eom != null) {
            ((C1EOI) c1eom).LIZ.getClass();
        }
        c1eob.g.LIZ(c1eob.a, arrayList, feedExtra, z);
        if (z) {
            arrayList.size();
        } else {
            arrayList.size();
        }
        ApiCallBack apiCallBack = c1eob.j;
        if (z) {
            apiType = ApiCallBack.ApiType.REFRESH;
        } else {
            apiType = ApiCallBack.ApiType.LOAD_MORE;
        }
        ((BaseFeedRepository) apiCallBack).LIZJ(apiType);
        return Pair.create(arrayList, c288390BBy.LIZJ);
    }

    public static final Object apply$0(AFunctionS71S0110000_49 aFunctionS71S0110000_49, Object obj) {
        ApiCallBack.ApiType apiType;
        ApiCallBack.ApiType apiType2;
        int i;
        C1EOC c1eoc = (C1EOC) aFunctionS71S0110000_49.l0;
        boolean z = aFunctionS71S0110000_49.z1;
        C288390BBy c288390BBy = (C288390BBy) obj;
        c1eoc.getClass();
        ArrayList arrayList = new ArrayList(c288390BBy.LIZIZ);
        FeedExtra feedExtra = (FeedExtra) c288390BBy.LIZJ;
        c1eoc.a = feedExtra.f5560m;
        c1eoc.b = feedExtra.n;
        if (!Lists.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) it.next();
                if (feedItem != null) {
                    if (feedItem.getRoom() != null && ((i = feedItem.type) == 1 || i == 14 || i == 2 || i == 27)) {
                        if (feedItem.item == null) {
                            feedItem.item = feedItem.getRoom();
                        }
                        Room room = (Room) feedItem.item;
                        if (feedExtra.LIZ() != null) {
                            room.setLog_pb(feedExtra.LIZ().toString());
                            if (room.getOwner() != null) {
                                room.getOwner().setLogPb(feedExtra.LIZ().toString());
                            }
                        }
                        room.setRequestId(feedItem.resId);
                    }
                    int i2 = feedItem.type;
                    if (i2 == 1 || i2 == 14) {
                        C0B2E c0b2e = feedItem.item;
                        if (c0b2e instanceof Room) {
                            Room room2 = (Room) c0b2e;
                            room2.isFromRecommendCard = feedItem.isRecommendCard;
                            room2.liveReason = feedItem.liveReason;
                        }
                    }
                    if (feedItem.item != null && feedItem.type == 3 && feedExtra.LIZ() != null) {
                        feedExtra.LIZ().toString();
                    }
                }
            }
        }
        C1EOL c1eol = c1eoc.i;
        if (c1eol != null) {
            ((C1EOD) c1eol).LIZ.getClass();
        }
        c1eoc.j.LIZ(c1eoc.c, arrayList, feedExtra, z);
        if (z) {
            arrayList.size();
        } else {
            arrayList.size();
        }
        if (RoomContext.vo1() != null && RoomContext.vo1().Tn1()) {
            ApiCallBack apiCallBack = c1eoc.n;
            if (z) {
                apiType2 = ApiCallBack.ApiType.REFRESH;
            } else {
                apiType2 = ApiCallBack.ApiType.LOAD_MORE;
            }
            BaseFeedRepository baseFeedRepository = (BaseFeedRepository) apiCallBack;
            baseFeedRepository.getClass();
            if (apiType2 == ApiCallBack.ApiType.REFRESH) {
                baseFeedRepository.d.onNext(BaseFeedRepository.ApiDataStatus.SUCCESS);
                C286270B3u c286270B3u = baseFeedRepository.f;
                if (c286270B3u != null) {
                    String str = C286270B3u.LIZLLL;
                    BaseFeedMonitor.SubScene subScene = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_DRAWER_SJB;
                    if (!Intrinsics.areEqual("drawer_sjb", subScene.getSubScene())) {
                        subScene = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE;
                        Intrinsics.areEqual("drawer_sjb", subScene.getSubScene());
                    }
                    c286270B3u.LJIJI(str, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, subScene);
                    C286270B3u.LJIJJ(true, str, subScene, null);
                }
            } else if (apiType2 == ApiCallBack.ApiType.LOAD_MORE) {
                baseFeedRepository.e.onNext(BaseFeedRepository.ApiDataStatus.SUCCESS);
                C286270B3u c286270B3u2 = baseFeedRepository.f;
                if (c286270B3u2 != null) {
                    String str2 = C286270B3u.LJ;
                    BaseFeedMonitor.SubScene subScene2 = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_DRAWER_SJB;
                    if (!Intrinsics.areEqual("drawer_sjb", subScene2.getSubScene())) {
                        subScene2 = BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE;
                        Intrinsics.areEqual("drawer_sjb", subScene2.getSubScene());
                    }
                    c286270B3u2.LJIJI(str2, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, subScene2);
                    C286270B3u.LJIJJ(true, str2, subScene2, null);
                }
            }
        } else {
            ApiCallBack apiCallBack2 = c1eoc.n;
            if (z) {
                apiType = ApiCallBack.ApiType.REFRESH;
            } else {
                apiType = ApiCallBack.ApiType.LOAD_MORE;
            }
            ((BaseFeedRepository) apiCallBack2).LIZJ(apiType);
        }
        return Pair.create(arrayList, c288390BBy.LIZJ);
    }

    public AFunctionS71S0110000_49(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
