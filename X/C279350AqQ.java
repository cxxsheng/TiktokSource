package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.live.rerank.LiveInnerReRankUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0AqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279350AqQ {
    public final List<Room> LIZ = new ArrayList();
    public final List<Bundle> LIZIZ = new ArrayList();
    public final List<FeedItem> LIZJ = new ArrayList();
    public FeedExtra LIZLLL;

    public final void LIZIZ(long j) {
        if (!LiveInnerReRankUtils.LIZIZ() || ((ArrayList) this.LIZ).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        int i = -1;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (j == ((Room) next).getId()) {
                i = i2;
            }
            i2 = i3;
        }
        if (i >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveInnerHideBucketCache hitHideBucketDuplicateRemove roomId ");
            sb.append(j);
            LiveInnerReRankUtils.LIZLLL(StringBuilderCache.release(sb));
            ArrayList arrayList = (ArrayList) this.LIZ;
            if (i < arrayList.size()) {
                arrayList.remove(i);
            }
            ArrayList arrayList2 = (ArrayList) this.LIZIZ;
            if (i < arrayList2.size()) {
                arrayList2.remove(i);
            }
            ArrayList arrayList3 = (ArrayList) this.LIZJ;
            if (i < arrayList3.size()) {
                arrayList3.remove(i);
            }
        }
    }

    public static List LIZ(C279350AqQ c279350AqQ) {
        Throwable thM1869exceptionOrNullimpl;
        KotlinNothingValueException kotlinNothingValueException;
        boolean z;
        c279350AqQ.getClass();
        if (LiveInnerReRankUtils.LIZIZ()) {
            try {
                ArrayList arrayList = (ArrayList) c279350AqQ.LIZ;
                if (arrayList.size() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Long.valueOf(((Room) it.next()).getId()));
                    }
                    ((ArrayList) c279350AqQ.LIZ).clear();
                    ((ArrayList) c279350AqQ.LIZIZ).clear();
                    ((ArrayList) c279350AqQ.LIZJ).clear();
                    LiveInnerReRankUtils.LIZLLL("LiveInnerHideBucketCache getHideRoomIdList idList " + arrayList2 + ' ');
                    return arrayList2;
                }
            } finally {
                if (thM1869exceptionOrNullimpl == null) {
                }
            }
        }
        return null;
    }
}
