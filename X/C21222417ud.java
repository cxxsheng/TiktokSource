package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS323S0100000_32;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222417ud implements InterfaceC21225217v5, InterfaceC21225117v4, C07VH {
    public final InterfaceC21227017vN a;
    public final InterfaceC21225717vA b;
    public final InterfaceC1636450sZs c;
    public final InterfaceC21223717uq d;
    public final CompositeDisposable e;
    public final BehaviorSubject<List<IGiftPage>> f;
    public final List<InterfaceC21225617v9> g;
    public final Map<Integer, Integer> h;
    public Map<Long, ? extends IGift> i;
    public final Map<Long, ? extends IGift> j;

    @Override // X.C07VH
    public final void onStop() {
        this.e.clear();
        ((ArrayList) this.g).clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        if (((Boolean) C0Q6F.LIZIZ.getValue(null, C0Q6F.LIZ[0])).booleanValue()) {
            LIZ(2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DisposableKt.bind(this.f.flatMap(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(152), 89)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS323S0100000_32(linkedHashMap, 35), 591), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 326), 592)), this.e);
        this.i = linkedHashMap;
    }

    @Override // X.InterfaceC21225117v4
    public final IGift findGiftById(long j) {
        IGift iGift = this.i.get(Long.valueOf(j));
        if (iGift == null) {
            return this.j.get(Long.valueOf(j));
        }
        return iGift;
    }

    public final void LIZ(int i) {
        String secUid;
        InterfaceC21225717vA interfaceC21225717vA = this.b;
        String idStr = this.c.k6().getIdStr();
        IBaseUser owner = this.c.k6().getOwner();
        if (owner == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        DisposableKt.bind(interfaceC21225717vA.LIZ(i, idStr, secUid).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, i, 324), 589), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, i, 325), 590)), this.e);
    }

    @Override // X.InterfaceC21225217v5
    public final BehaviorObservableImpl oq0(int i, boolean z) {
        if (z) {
            LIZ(i);
        }
        this.d.LLI("yz-GiftListRoomRepository getGiftKmpList", this.i.toString(), null);
        return new BehaviorObservableImpl(this.f);
    }

    public C21222417ud(InterfaceC21227017vN giftListDao, InterfaceC21225717vA giftListRemoteDataSource, InterfaceC1636450sZs roomService, InterfaceC21223717uq logService) {
        Intrinsics.checkNotNullParameter(giftListDao, "giftListDao");
        Intrinsics.checkNotNullParameter(giftListRemoteDataSource, "giftListRemoteDataSource");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(logService, "logService");
        this.a = giftListDao;
        this.b = giftListRemoteDataSource;
        this.c = roomService;
        this.d = logService;
        this.e = new CompositeDisposable();
        BehaviorSubject<List<IGiftPage>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(List_jvmAndroidSharedKt.kmpListOf(new IGiftPage[0]));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.f = behaviorSubjectCreateDefault;
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
        this.i = MapsKt__MapsKt.emptyMap();
        this.j = MapsKt__MapsKt.emptyMap();
    }
}
