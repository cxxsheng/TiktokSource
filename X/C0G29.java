package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRequestType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G29, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G29 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list, String words, String str, LogPbBean logPbBean) {
        int i;
        String imprId;
        String aid;
        Intrinsics.checkNotNullParameter(words, "words");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (true) {
                Long lValueOf = null;
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Aweme aweme = (Aweme) it.next();
                if (aweme.getNewLiveRoomData() != null && ((aid = aweme.getAid()) == null || aid.length() == 0)) {
                    LiveRoomStruct newLiveRoomData = aweme.getNewLiveRoomData();
                    if (newLiveRoomData != null) {
                        lValueOf = Long.valueOf(newLiveRoomData.id);
                    }
                    aweme.setAid(String.valueOf(lValueOf));
                }
                aweme.setHotSpot(words);
                aweme.setParentHotSpot(str);
                aweme.setSpotType(HotSpotRequestType.NORMAL_VIDEO_LIST.getValue());
                arrayList2.add(aweme);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme2 = (Aweme) next;
                Aweme awemeLJIIIZ = AwemeService.LJIJI().LJIIIZ(aweme2, words, str);
                if (awemeLJIIIZ != null) {
                    arrayList.add(awemeLJIIIZ);
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                aweme2.setRequestId(imprId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme2.getAid());
                sb.append("13");
                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), aweme2.getRequestId());
                i = i2;
            }
        }
        if (logPbBean != null && list != null) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C1972707hK.LIZ.LJII(logPbBean, ((Aweme) it3.next()).getRequestId());
            }
        }
        return arrayList;
    }
}
