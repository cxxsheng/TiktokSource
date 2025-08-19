package X;

import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionInfo;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OT8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OT8 {
    public final Function3<List<String>, Boolean, UpdateLocalViewType, Unit> LIZ;
    public final InterfaceC623250OPw LIZIZ;

    public C0OT8(InterfaceC2345491Gkq localDataSource, Function3 notifyDataChangedCallback) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(notifyDataChangedCallback, "notifyDataChangedCallback");
        this.LIZ = notifyDataChangedCallback;
        this.LIZIZ = localDataSource.LIZ();
    }

    public final void LIZ(LiveMarketingMessage message, boolean z) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(message, "message");
        ECV2AuctionInfo eCV2AuctionInfo = message.d;
        if (eCV2AuctionInfo != null) {
            if (z) {
                this.LIZIZ.LIZ(eCV2AuctionInfo);
            } else {
                this.LIZIZ.LJFF(eCV2AuctionInfo);
            }
            List<Long> list = message.j;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                }
            } else {
                arrayList = null;
            }
            this.LIZ.invoke(arrayList, Boolean.TRUE, UpdateLocalViewType.UPDATE_ALL);
        }
    }
}
