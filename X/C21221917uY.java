package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfoBase;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import defpackage.t3;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21221917uY implements C07VH {
    public final InterfaceC21225217v5 a;
    public final InterfaceC1636450sZs b;
    public final InterfaceC21150317j0 c;
    public final InterfaceC21223717uq d;
    public final C1919790zws e;
    public final InterfaceC1641570si8 f;
    public final InterfaceC21225317v6 g;
    public final List<Long> h;
    public final Map<Integer, Integer> i;
    public final Map<Integer, Integer> j;
    public final BehaviorSubject<InterfaceC21219517uA> k;
    public final BehaviorObservableImpl l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, BehaviorSubject<C21224417ux>> f4450m;
    public List<? extends IProp> n;
    public final CompositeDisposable o;

    @Override // X.C07VH
    public final void onStop() {
        this.o.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.a.oq0(3, true).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 435), 774)), this.o);
        if (((Boolean) C17WC.LJIIJ.getValue(null, C17WC.LIZ[9])).booleanValue()) {
            DisposableKt.bind(this.g.Kh().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 436), 775)), this.o);
        }
    }

    public final boolean LIZ(IGift iGift) {
        if (!((ArrayList) this.h).contains(Long.valueOf(iGift.getId()))) {
            return true;
        }
        Iterator<T> it = iGift.getAssetIds().iterator();
        boolean z = true;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (!iGift.getOptionalAssetIds().contains(Long.valueOf(jLongValue)) && !this.f.V9(jLongValue)) {
                z = false;
            }
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final InterfaceC21219517uA LIZIZ(List<? extends IGiftPage> list) {
        int i;
        InterfaceC21220717uM interfaceC21220717uMLIZIZ;
        InterfaceC21223717uq interfaceC21223717uq = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(list);
        sb.append(' ');
        sb.append(list.size());
        interfaceC21223717uq.LLI("yz-GiftListShowDataStore mapToDialogInfo", StringBuilderCache.release(sb), null);
        InterfaceC21219517uA interfaceC21219517uA = (InterfaceC21219517uA) C21248617yr.LIZLLL(InterfaceC21219517uA.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((IGiftPage) obj).getDisplay()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((IGiftPage) next).getPageType() != 16) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            IGiftPage iGiftPage = (IGiftPage) next2;
            this.i.put(Integer.valueOf(iGiftPage.getPageType()), Integer.valueOf(i));
            this.j.put(Integer.valueOf(i), Integer.valueOf(iGiftPage.getPageType()));
            if (iGiftPage.getPageType() == 5) {
                interfaceC21220717uMLIZIZ = t3.LIZIZ(iGiftPage, this.n, this.c.getCoinCurrency(), new AObjectS332S0100000_43(this, 437));
            } else {
                interfaceC21220717uMLIZIZ = t3.LIZIZ(iGiftPage, null, this.c.getCoinCurrency(), new AObjectS332S0100000_43(this, 438));
            }
            arrayList3.add(interfaceC21220717uMLIZIZ);
            i = i2;
        }
        interfaceC21219517uA.setPageList(arrayList3);
        interfaceC21219517uA.setLogExtra(this.e.LIZLLL);
        return interfaceC21219517uA;
    }

    public C21221917uY(InterfaceC21225217v5 giftListRepository, InterfaceC1636450sZs coreRoomDataService, InterfaceC21150317j0 walletService, InterfaceC21223717uq logService, C1919790zws giftLocationInfo, InterfaceC1641570si8 assetService, InterfaceC21225317v6 propListRoomRepository) {
        IVSGiftPanel vSGiftPanel;
        IImageModel selectedImage;
        IImageModel backgroundTop;
        IImageModel backgroundBottom;
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(coreRoomDataService, "coreRoomDataService");
        Intrinsics.checkNotNullParameter(walletService, "walletService");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftLocationInfo, "giftLocationInfo");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(propListRoomRepository, "propListRoomRepository");
        this.a = giftListRepository;
        this.b = coreRoomDataService;
        this.c = walletService;
        this.d = logService;
        this.e = giftLocationInfo;
        this.f = assetService;
        this.g = propListRoomRepository;
        IImageModel topTitle = null;
        List list = (List) C17WC.LJFF.getValue(null, C17WC.LIZ[4]);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Number) it.next()).intValue()));
        }
        this.h = arrayList;
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        BehaviorSubject<InterfaceC21219517uA> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C21248617yr.LIZLLL(InterfaceC21219517uA.class));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.k = behaviorSubjectCreateDefault;
        IEpisodeExtraInfoBase episodeExtra = this.b.k6().getEpisodeExtra();
        if (episodeExtra != null) {
            vSGiftPanel = episodeExtra.getVSGiftPanel();
        } else {
            vSGiftPanel = null;
        }
        if (vSGiftPanel != null) {
            selectedImage = vSGiftPanel.getSelectedImage();
            backgroundTop = vSGiftPanel.getBackgroundTop();
            backgroundBottom = vSGiftPanel.getBackgroundBottom();
            topTitle = vSGiftPanel.getTopTitle();
        } else {
            selectedImage = null;
            backgroundTop = null;
            backgroundBottom = null;
        }
        BehaviorSubject behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(new C262680ABb(selectedImage, backgroundTop, backgroundBottom, topTitle));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(value)");
        this.l = new BehaviorObservableImpl(behaviorSubjectCreateDefault2);
        this.f4450m = new LinkedHashMap();
        this.o = new CompositeDisposable();
    }
}
