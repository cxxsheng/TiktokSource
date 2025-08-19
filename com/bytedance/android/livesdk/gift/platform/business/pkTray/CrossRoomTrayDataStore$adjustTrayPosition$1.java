package com.bytedance.android.livesdk.gift.platform.business.pkTray;

import X.C1621630sBy;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes27.dex */
public final class CrossRoomTrayDataStore$adjustTrayPosition$1 extends Lambda implements Function1<InterfaceC21118017dn<CrossRoomTrayDataStore>, Unit> {
    public final /* synthetic */ boolean $guestLink;
    public final /* synthetic */ CrossRoomTrayDataStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossRoomTrayDataStore$adjustTrayPosition$1(CrossRoomTrayDataStore crossRoomTrayDataStore, boolean z) {
        super(1);
        this.this$0 = crossRoomTrayDataStore;
        this.$guestLink = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21118017dn<CrossRoomTrayDataStore> interfaceC21118017dn) {
        InterfaceC21118017dn<CrossRoomTrayDataStore> mutateExternal = interfaceC21118017dn;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.this$0.f6526m).keySet());
        if (objFirstOrNull != null) {
            if (this.$guestLink) {
                InterfaceC21118217dp<CrossRoomTrayDataStore, Map<String, Integer>> interfaceC21118217dpLJIIJJI = this.this$0.LJIIJJI();
                Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) mutateExternal.LIZIZ(this.this$0.LJIIJJI()));
                mutableMap.put(objFirstOrNull, Integer.valueOf(this.this$0.LJIIIZ() - (C1621630sBy.LJJI() / 4)));
                mutateExternal.LIZ(interfaceC21118217dpLJIIJJI, mutableMap);
            } else {
                InterfaceC21118217dp<CrossRoomTrayDataStore, Map<String, Integer>> interfaceC21118217dpLJIIJJI2 = this.this$0.LJIIJJI();
                Map mutableMap2 = MapsKt__MapsKt.toMutableMap((Map) mutateExternal.LIZIZ(this.this$0.LJIIJJI()));
                mutableMap2.put(objFirstOrNull, Integer.valueOf(this.this$0.LJIIIZ()));
                mutateExternal.LIZ(interfaceC21118217dpLJIIJJI2, mutableMap2);
            }
        }
        return Unit.INSTANCE;
    }
}
