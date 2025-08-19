package Y;

import X.C0B2E;
import X.C0C3E;
import X.C0E5W;
import X.C1430760nE7;
import X.C278970Apo;
import X.C288390BBy;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes52.dex */
public class AFunctionS231S0000000_6 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS231S0000000_6(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS231S0000000_6 aFunctionS231S0000000_6, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    public static final Object apply$1(AFunctionS231S0000000_6 aFunctionS231S0000000_6, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    public static final Object apply$2(AFunctionS231S0000000_6 aFunctionS231S0000000_6, Object obj) {
        return ((C0C3E) obj).Ng();
    }

    public static final Object apply$4(AFunctionS231S0000000_6 aFunctionS231S0000000_6, Object obj) {
        return GsonProtectorUtils.toJson(C0E5W.LIZJ, (JsonElement) obj);
    }

    public static final Object apply$3(AFunctionS231S0000000_6 aFunctionS231S0000000_6, Object obj) {
        C288390BBy c288390BBy = (C288390BBy) obj;
        ArrayList arrayList = new ArrayList(c288390BBy.LIZIZ);
        if (!Lists.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) it.next();
                if (feedItem != null && feedItem.item == null) {
                    try {
                        feedItem.item = feedItem.getRoom();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.new34", "paro", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        if (!Lists.isEmpty(arrayList)) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                FeedItem feedItem2 = (FeedItem) it2.next();
                if (feedItem2 != null) {
                    int i = feedItem2.type;
                    boolean z = true;
                    if (i != 1 && i != 2 && i != -1) {
                        z = false;
                    }
                    if (z) {
                        C0B2E c0b2e = feedItem2.item;
                        if (c0b2e instanceof Room) {
                            Room room = (Room) c0b2e;
                            C278970Apo c278970Apo = C278970Apo.LIZIZ;
                            if (c278970Apo == null) {
                                c278970Apo = new C278970Apo();
                            }
                            if (C278970Apo.LIZIZ == null) {
                                C278970Apo.LIZIZ = c278970Apo;
                            }
                            c278970Apo.LIZ(feedItem2.type, room.getId());
                            room.adRawString = feedItem2.adRawString;
                            room.setLog_pb(feedItem2.logPb);
                            if (room.getOwner() != null) {
                                room.getOwner().setLogPb(feedItem2.logPb);
                            }
                            room.setRequestId(feedItem2.resId);
                            if (LiveConfigSettingKeys.LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils.getValue().booleanValue()) {
                                room.adRawString = feedItem2.adRawString;
                            }
                        }
                    }
                }
            }
        }
        return Pair.create(arrayList, c288390BBy.LIZJ);
    }
}
