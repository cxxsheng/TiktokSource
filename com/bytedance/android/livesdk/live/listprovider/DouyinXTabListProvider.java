package com.bytedance.android.livesdk.live.listprovider;

import X.AbstractC272200Aet;
import X.C1130604Np;
import X.C277830Any;
import X.C277870Ao2;
import X.C279530Aqi;
import X.C279560Aql;
import X.C279780Ar7;
import X.C279790Ar8;
import X.InterfaceC272870Afy;
import X.InterfaceC277890Ao4;
import X.InterfaceC279550Aqk;
import Y.AObjectS146S0100000_6;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.GameCPData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class DouyinXTabListProvider extends AbstractC272200Aet implements InterfaceC277890Ao4, InterfaceC272870Afy {
    public final Bundle c;
    public final LifecycleOwner d;
    public final String e;
    public int f;
    public final ArrayList<Room> g;
    public final ArrayList<Bundle> h;
    public boolean i;
    public final long j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public int f6807m;
    public final boolean n;
    public final Lazy o;
    public ArrayList<Room> p;
    public C279790Ar8 q;
    public int r;

    @Override // X.InterfaceC277890Ao4
    public final void LIZIZ(C277870Ao2 c277870Ao2) {
    }

    @Override // X.InterfaceC277890Ao4
    public final /* synthetic */ void LIZJ(int i) {
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJIIIIZZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.AbstractC272200Aet
    public final String LJJIJL() {
        return "DouyinXTabListProvider";
    }

    @Override // X.InterfaceC277890Ao4
    public final String getCurUrl() {
        return "";
    }

    @Override // X.InterfaceC277890Ao4
    public final String getRequestFrom() {
        return "";
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        return this.g;
    }

    @Override // X.InterfaceC272870Afy
    public final int LJ() {
        return Math.max(this.r, 0);
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        return this.h.size();
    }

    @Override // X.InterfaceC272870Afy
    public final int LJII() {
        ArrayList<Room> arrayList = this.p;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // X.InterfaceC277890Ao4
    public final boolean LJIILIIL() {
        if (LJJJIL().getContentCategory() != 2) {
            return true;
        }
        return false;
    }

    public final InterfaceC279550Aqk LJJJIL() {
        return (InterfaceC279550Aqk) this.o.getValue();
    }

    @Override // X.AbstractC272200Aet
    public final void release() {
        super.release();
        LJJJIL().LJIIIIZZ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    @Override // X.InterfaceC272870Afy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            r10 = this;
            X.0Ar8 r2 = r10.q
            r1 = 1
            r6 = 0
            r3 = 0
            if (r2 == 0) goto L6f
            X.0Aqj r0 = r2.c
            long r7 = r0.LIZIZ()
            int r5 = r2.cl1()
            int r5 = r5 - r1
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.live.Room> r4 = r10.p
            r1 = 0
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 == 0) goto L50
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
        L1e:
            X.0Aqk r0 = r10.LJJJIL()
            r0.setLandscape(r6)
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.live.Room> r1 = r10.p
            if (r1 == 0) goto Lb9
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L38:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r2.next()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.add(r0)
            goto L38
        L50:
            if (r4 == 0) goto L6f
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L6f
            if (r5 < 0) goto L6f
            int r0 = r4.size()
            if (r5 >= r0) goto L6f
            java.lang.Object r0 = r4.get(r5)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r0 = r0.getRoomId()
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            goto L1e
        L6f:
            r9 = r3
            goto L1e
        L71:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r4.iterator()
        L7a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r6 = r7.next()
            r0 = r6
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            if (r9 == 0) goto L95
            long r1 = r9.longValue()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L7a
        L95:
            r8.add(r6)
            goto L7a
        L99:
            java.util.Iterator r4 = r8.iterator()
        L9d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r4.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            r0 = 246(0xf6, float:3.45E-43)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r0 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r0 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r0
            r10.LJJJI(r1, r0)
            goto L9d
        Lb9:
            X.0Aqk r0 = r10.LJJJIL()
            r0.onRestoreItem()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "quitLand size: "
            r1.append(r0)
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r10.g
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = " internal: "
            r1.append(r0)
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r10.p
            if (r0 == 0) goto Lf5
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Le3:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.LJJJJ(r0)
            r10.p = r3
            r10.q = r3
            r0 = -1
            r10.r = r0
            return
        Lf5:
            r0 = r3
            goto Le3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider.LJIILLIIL():void");
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJFF(int i) {
        LJJIJ(i);
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJ(int i) {
        this.i = true;
        LJJJIL().triggerLoadMore(i);
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
        LJJJI(j, new ALambdaS35S0100100_6(this, j, 100));
    }

    public final void LJJJJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XTab: ");
        sb.append(str);
        C279780Ar7.LIZJ(StringBuilderCache.release(sb), "LiveLandScapeSlideExtUtil");
    }

    @Override // X.InterfaceC272870Afy
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLand index: ");
        sb.append(i);
        sb.append(" isRunning: ");
        sb.append(this.i);
        LJJJJ(StringBuilderCache.release(sb));
        LJJIJ(i);
    }

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        String string;
        XTabRoomCacheService.INSTANCE.getClass();
        if (XTabRoomCacheService.LJIIJJI && bundle != null && (string = bundle.getString("live.intent.extra.EXTRA_ROOM_UNIQUE_KEY")) != null && !StringsKt__StringsKt.isBlank(string)) {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                Bundle bundle2 = this.h.get(i);
                if (Intrinsics.areEqual(bundle2.getString("live.intent.extra.EXTRA_ROOM_UNIQUE_KEY"), string) && bundle2 != null) {
                    return i;
                }
            }
        }
        long j = -1;
        if (bundle != null) {
            j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        }
        int size2 = this.h.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Bundle bundle3 = this.h.get(i2);
            if (bundle3.getLong("live.intent.extra.ROOM_ID", 0L) == j && bundle3 != null) {
                return i2;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC272740Afl
    public final Bundle LJIIJJI(int i) {
        String string;
        Long promoteInstanceId;
        if (i < this.h.size() && i < this.g.size() && i >= 0) {
            Bundle bundle = this.h.get(i);
            Intrinsics.checkNotNullExpressionValue(bundle, "get(...)");
            Bundle bundle2 = bundle;
            Room room = this.g.get(i);
            Intrinsics.checkNotNullExpressionValue(room, "get(...)");
            Room room2 = room;
            bundle2.putString("is_similar", room2.getContentCategory());
            if (!Intrinsics.areEqual(room2.getContentCategory(), ProfileManager.VERSION) && C277830Any.LJFF()) {
                bundle2.putString("live.intent.extra.LIVE_FOLLOW_RECOMMEND_UNREAD_EXTRA", "homepage_tablive_live_cell");
            }
            bundle2.putString("live.intent.extra.sub_tab_unique_label", this.e);
            if (C1130604Np.LIZ.getValue().booleanValue()) {
                GameCPData gameCPData = room2.gameCPData;
                if (gameCPData == null || (promoteInstanceId = gameCPData.getPromoteInstanceId()) == null || (string = promoteInstanceId.toString()) == null) {
                    string = "";
                }
                bundle2.putString("promote_instance_id", string);
            }
            return bundle2;
        }
        return new Bundle();
    }

    @Override // X.InterfaceC277890Ao4
    public final void LJI(int i, long j) {
        this.f = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomShow roomId:");
        sb.append(j);
        sb.append(", currentIndex: ");
        sb.append(this.f);
        ALogger.i("DouyinXTabListProvider", StringBuilderCache.release(sb));
    }

    public final void LJJJI(long j, Function1<? super Integer, Unit> function1) {
        if (!CollectionUtils.isEmpty(this.g) && !CollectionUtils.isEmpty(this.h)) {
            if (!this.i && this.g.size() == 1) {
                return;
            }
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                if (this.g.get(i).getId() == j) {
                    if (this.h.size() > i) {
                        this.h.remove(i);
                    }
                    if (this.g.size() > i) {
                        this.g.remove(i);
                    }
                    LJJJIL().removeRoom(j);
                    function1.invoke(Integer.valueOf(i));
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC272870Afy
    public final void LIZLLL(int i, C279790Ar8 context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder("initLand: ");
        sb.append(i);
        sb.append(" list: ");
        ArrayList<Room> arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<Room> it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Room next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Room room = next;
            StringBuilder sb2 = StringBuilderCache.get();
            if (i2 == i) {
                str = "*";
            } else {
                str = "";
            }
            sb2.append(str);
            sb2.append(room.getRoomId() % 10000);
            arrayList2.add(StringBuilderCache.release(sb2));
            i2 = i3;
        }
        sb.append(arrayList2);
        LJJJJ(sb.toString());
        this.q = context;
        this.p = new ArrayList<>();
        this.r = i;
        ArrayList<Room> arrayList3 = this.g;
        ArrayList arrayList4 = new ArrayList();
        Iterator<Room> it2 = arrayList3.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            Room next2 = it2.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i4 > i) {
                arrayList4.add(next2);
            }
            i4 = i5;
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(Long.valueOf(((Room) it3.next()).getRoomId()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList5);
        LJJJJ("initLand store list: " + set.size());
        InterfaceC279550Aqk interfaceC279550AqkLJJJIL = LJJJIL();
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator it4 = set.iterator();
        while (it4.hasNext()) {
            arrayList6.add(String.valueOf(((Number) it4.next()).longValue()));
        }
        interfaceC279550AqkLJJJIL.onStoreItem(CollectionsKt___CollectionsKt.toSet(arrayList6));
        Iterator it5 = set.iterator();
        while (it5.hasNext()) {
            LJJJI(((Number) it5.next()).longValue(), AFLambdaS358S0000000_6.get$arr$(246));
        }
        LJJJIL().setLandscape(true);
        LIZ(i);
    }

    public DouyinXTabListProvider(Bundle roomArgs, List<? extends Room> initialRoomList, LifecycleOwner lifeCycleOwner, String tabUniqueLabel, int i) {
        Intrinsics.checkNotNullParameter(roomArgs, "roomArgs");
        Intrinsics.checkNotNullParameter(initialRoomList, "initialRoomList");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(tabUniqueLabel, "tabUniqueLabel");
        this.c = roomArgs;
        this.d = lifeCycleOwner;
        this.e = tabUniqueLabel;
        this.f = i;
        ArrayList<Room> arrayList = new ArrayList<>();
        this.g = arrayList;
        this.h = new ArrayList<>();
        this.j = roomArgs.getLong("live.intent.extra.ROOM_ID");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(263));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(264));
        this.n = XTabRoomCacheService.LJIILLIIL(tabUniqueLabel);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 220));
        arrayList.addAll(initialRoomList);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.g.get(i2).getId() == this.j) {
                this.h.add(this.c);
            } else {
                this.h.add(ArgumentsBuilder.LIZJ(this.g.get(i2)));
            }
        }
        if (((C279530Aqi) this.k.getValue()).LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Memory opt: limit maxCacheCount = ");
            sb.append(((C279530Aqi) this.k.getValue()).LIZIZ());
            ALogger.i("DouyinXTabListProvider", StringBuilderCache.release(sb));
        }
        LJJJIL().LJIIIIZZ(true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init roomId:");
        sb2.append(this.j);
        sb2.append(", currentIndex: ");
        sb2.append(this.f);
        sb2.append(", cacheCountV2:");
        sb2.append(((C279560Aql) this.l.getValue()).LIZIZ());
        ALogger.i("DouyinXTabListProvider", StringBuilderCache.release(sb2));
        LJJJIL().getDataUpdate().observe(this.d, new AObjectS146S0100000_6(this, 103));
        this.r = -1;
    }
}
