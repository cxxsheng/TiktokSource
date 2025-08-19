package X;

import com.bytedance.android.livesdk.gift.model.IBaseGift;
import com.bytedance.android.livesdk.gift.model.IGiftBaseData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0slR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643620slR implements InterfaceC1643610slQ, C07VH {
    public final Map<Long, IBaseGift> a = new LinkedHashMap();
    public long b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643610slQ
    public final long LJJZ() {
        return this.b;
    }

    @Override // X.InterfaceC1643610slQ
    public final Map<Long, IBaseGift> LJLJI() {
        return this.a;
    }

    public C1643620slR() {
        long j;
        if (((C1640570sgW) C1646450sq0.LJJJLZIJ.getValue(null, C1646450sq0.LIZ[54])).LIZ()) {
            j = 1;
        } else {
            j = 0;
        }
        this.b = j;
    }

    @Override // X.InterfaceC1643610slQ
    public final void B1(IGiftBaseData iGiftBaseData) {
        this.b = iGiftBaseData.getVersion();
        Map<Long, IBaseGift> map = this.a;
        List<IBaseGift> baseGiftList = iGiftBaseData.getBaseGiftList();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(baseGiftList, 10)), 16));
        for (Object obj : baseGiftList) {
            linkedHashMap.put(Long.valueOf(((IBaseGift) obj).getId()), obj);
        }
        map.putAll(linkedHashMap);
    }
}
