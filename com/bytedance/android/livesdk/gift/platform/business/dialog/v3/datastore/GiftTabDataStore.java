package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1643680slX;
import X.C1646760sqV;
import X.C1649250suW;
import X.C1650320swF;
import X.C1651720syV;
import X.C1651730syW;
import X.C1651750syY;
import X.C21117317dg;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.TabChangeSource;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.google.gson.annotations.SerializedName;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes27.dex */
public final class GiftTabDataStore extends BaseMVIDataStore<GiftTabDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final GiftListPanelRepository e;
    public final PropListService f;
    public final C1649250suW g;
    public final GiftDefaultLocationInfoDataStore h;
    public final GiftListRepository i;
    public final BehaviorSubject<C1651730syW> j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC21118217dp f6482m;
    public final BehaviorSubject<C1650320swF> n;
    public Map<String, String> o;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC21118217dp<GiftTabDataStore, C1650320swF> LJIIJJI() {
        return (InterfaceC21118217dp) this.k.getValue(this, p[0]);
    }

    public final List<C1651720syV> LJIIIZ() {
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.e.Wh1(this.g.i).LIZ), new ALambdaS916S0100000_32(this, 304)));
    }

    public final void LJIILL() {
        if (!C1646760sqV.LJ()) {
            return;
        }
        BehaviorSubject<C1651730syW> behaviorSubject = this.j;
        C1651730syW c1651730syW = new C1651730syW();
        c1651730syW.LIZJ(LJIIIZ());
        c1651730syW.LIZIZ(LJIIIIZZ());
        behaviorSubject.onNext(c1651730syW);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTabDataStore.class, "currentTab", "getCurrentTab()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTabDataStore.class, "orderRule", "getOrderRule()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTabDataStore.class, "_currentTab", "get_currentTab()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/model/TabDataModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final C1650320swF LJIIJ() {
        List<C1651720syV> listLIZ;
        LocateGiftInfo locateGiftInfo = this.h.a;
        C1651730syW value = this.j.getValue();
        int i = -1;
        if (value != null && (listLIZ = value.LIZ()) != null) {
            Iterator<C1651720syV> it = listLIZ.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().LIZ() == locateGiftInfo.getTargetPageType()) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        return new C1650320swF(i, locateGiftInfo.getTargetPageType(), TabChangeSource.Default);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, X.0syY] */
    public final C1651750syY LJIIIIZZ() {
        GiftSearchConfig giftSearchConfig;
        boolean zBooleanValue;
        List<String> urls;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        GiftListRepository giftListRepository = this.i;
        if (giftListRepository != null) {
            C1643680slX c1643680slX = giftListRepository.f6545m;
            String str = null;
            if (c1643680slX != null && (giftSearchConfig = c1643680slX.LIZLLL) != null) {
                ?? r4 = new Object() { // from class: X.0syY

                    @SerializedName("icon")
                    public String LIZ;

                    @SerializedName("schema")
                    public String LIZIZ;

                    @SerializedName("close_gift_panel")
                    public boolean LIZJ;

                    @SerializedName("is_normal_search")
                    public boolean LIZLLL;

                    public final void LIZ(boolean z) {
                        this.LIZJ = z;
                    }

                    public final void LIZIZ(String str2) {
                        this.LIZ = str2;
                    }

                    public final void LIZJ(boolean z) {
                        this.LIZLLL = z;
                    }

                    public final void LIZLLL(String str2) {
                        this.LIZIZ = str2;
                    }
                };
                IImageModel icon = giftSearchConfig.getIcon();
                boolean zBooleanValue2 = false;
                if (icon != null && (urls = icon.getUrls()) != null && Boolean.valueOf(!urls.isEmpty()).booleanValue()) {
                    str = urls.get(0);
                }
                r4.LIZIZ(str);
                r4.LIZLLL(giftSearchConfig.getSchema());
                Boolean closeGiftPanel = giftSearchConfig.getCloseGiftPanel();
                if (closeGiftPanel != null) {
                    zBooleanValue = closeGiftPanel.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                r4.LIZ(zBooleanValue);
                Boolean boolIsNormalSearch = giftSearchConfig.isNormalSearch();
                if (boolIsNormalSearch != null) {
                    zBooleanValue2 = boolIsNormalSearch.booleanValue();
                }
                r4.LIZJ(zBooleanValue2);
                objectRef.element = r4;
            }
        }
        return (C1651750syY) objectRef.element;
    }

    public final void LJIILIIL(final int i, final int i2) {
        if (!C1646760sqV.LJ()) {
            return;
        }
        this.n.onNext(new C1650320swF(i, i2, TabChangeSource.Slide));
        LIZLLL("updateCurrentTab", new Function1<InterfaceC21118017dn<GiftTabDataStore>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore$slideTab$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21118017dn<GiftTabDataStore> interfaceC21118017dn) {
                InterfaceC21118017dn<GiftTabDataStore> mutateExternal = interfaceC21118017dn;
                Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
                mutateExternal.LIZ(this.this$0.LJIIJJI(), new C1650320swF(i, i2, TabChangeSource.Slide));
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIILJJIL(C1650320swF newTab, Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(newTab, "newTab");
        if (!C1646760sqV.LJ()) {
            return;
        }
        C1650320swF value = this.n.getValue();
        if (value != null && newTab.LIZIZ == value.LIZIZ) {
            LIZLLL("updateOrder", new ALambdaS132S0101000_32(this, i, 6));
        } else {
            this.n.onNext(newTab);
            LIZLLL("updateCurrentTab", new ALambdaS505S0200000_32(this, newTab, 107));
        }
        this.o = map;
    }

    public GiftTabDataStore(GiftListPanelRepository giftPanelListRepository, PropListService propListService, C1649250suW receiverService, GiftDefaultLocationInfoDataStore giftDefaultLocationInfoDataStore, GiftListRepository giftListRepository) {
        Intrinsics.checkNotNullParameter(giftPanelListRepository, "giftPanelListRepository");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftDefaultLocationInfoDataStore, "giftDefaultLocationInfoDataStore");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        this.e = giftPanelListRepository;
        this.f = propListService;
        this.g = receiverService;
        this.h = giftDefaultLocationInfoDataStore;
        this.i = giftListRepository;
        C1651730syW c1651730syW = new C1651730syW();
        c1651730syW.LIZJ(LJIIIZ());
        c1651730syW.LIZIZ(LJIIIIZZ());
        BehaviorSubject<C1651730syW> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c1651730syW);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.j = behaviorSubjectCreateDefault;
        C21117317dg c21117317dgLIZ = LJII(LJIIJ()).LIZ();
        KProperty<Object>[] kPropertyArr = p;
        this.k = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.l = LJFF(0).LIZ().LIZ(kPropertyArr[1]);
        this.f6482m = LJIIJJI();
        BehaviorSubject<C1650320swF> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(LJIIJ());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.n = behaviorSubjectCreateDefault2;
    }
}
