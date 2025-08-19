package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21221717uW implements InterfaceC21199917r0, C07VH, InterfaceC1643780slh {
    public final C21221817uX a;
    public final C21221917uY b;
    public final C21222617uf c;
    public final C21222417ud d;
    public final C346201Fx e;
    public final C1919790zws f;
    public final InterfaceC1636450sZs g;
    public final C21222317uc h;
    public final C21207117sA i;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C262680ABb> observePanelBackgroundInfo() {
        return this.b.l;
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C745440T5v> observeCurrentTab() {
        C21221817uX c21221817uX = this.a;
        c21221817uX.getClass();
        return new BehaviorObservableImpl(c21221817uX.i);
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<InterfaceC21219517uA> observeDialogList() {
        return new BehaviorObservableImpl(this.b.k);
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C21224117uu> observeGiftCombo() {
        C21221817uX c21221817uX = this.a;
        c21221817uX.getClass();
        return new BehaviorObservableImpl(c21221817uX.j);
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C21223817ur> observeRechargeIconInfo() {
        C21222617uf c21222617uf = this.c;
        c21222617uf.getClass();
        return new BehaviorObservableImpl(c21222617uf.c);
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C20830216Wj> observeCashExchangeInfo() {
        final String str = "";
        BehaviorSubject behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new Object(str, str) { // from class: X.16Wj

            @SerializedName("icon_text")
            public final String LIZ;

            @SerializedName("bubble_text")
            public final String LIZIZ;

            {
                Intrinsics.checkNotNullParameter(str, "iconText");
                Intrinsics.checkNotNullParameter(str, "bubbleText");
                this.LIZ = str;
                this.LIZIZ = str;
            }
        });
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        return new BehaviorObservableImpl(behaviorSubjectCreateDefault);
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C21223017uj> observeGiftPosition() {
        C21221817uX c21221817uX = this.a;
        c21221817uX.getClass();
        Observable<R> map = new BehaviorObservableImpl(c21221817uX.k).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 507), 116));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return new BehaviorObservableImpl(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0157  */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.0syd] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0syc] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.0syZ] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0sya] */
    @Override // X.InterfaceC21199917r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1651800syd getInitialPanelInfo() {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21221717uW.getInitialPanelInfo():X.0syd");
    }

    @Override // X.InterfaceC1643780slh
    public final C1643800slj checkGiftResourceReadyById(long j) {
        C1643800slj c1643800slj = new C1643800slj();
        c1643800slj.LIZ(true);
        return c1643800slj;
    }

    @Override // X.InterfaceC1643780slh
    public final C1643790sli getGiftById(long j) {
        C1643790sli c1643790sli = new C1643790sli();
        c1643790sli.LIZ(this.d.findGiftById(j));
        return c1643790sli;
    }

    @Override // X.InterfaceC21199917r0
    public final BehaviorObservable<C21224417ux> observeShowImage(int i, int i2) {
        Map<String, BehaviorSubject<C21224417ux>> map = this.b.f4450m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("giftPosition: ");
        sb.append(i);
        sb.append(", tabPosition: ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objCreateDefault = linkedHashMap.get(strRelease);
        if (objCreateDefault == null) {
            objCreateDefault = BehaviorSubject.createDefault(new C21224417ux(-1, null, Boolean.FALSE, null));
            Intrinsics.checkNotNullExpressionValue(objCreateDefault, "createDefault(value)");
            linkedHashMap.put(strRelease, objCreateDefault);
        }
        return new BehaviorObservableImpl((Observable) objCreateDefault);
    }

    public C21221717uW(C21221817uX giftDialogOperationDataStore, C21221917uY giftListShowDataStore, C21222617uf giftRechargeDataStore, C21222417ud giftListRoomRepository, C346201Fx openVsPanelParams, C1919790zws locationInfo, InterfaceC1636450sZs roomDataService, C21222317uc extraDataStore, C21207117sA profitDataStore) {
        Intrinsics.checkNotNullParameter(giftDialogOperationDataStore, "giftDialogOperationDataStore");
        Intrinsics.checkNotNullParameter(giftListShowDataStore, "giftListShowDataStore");
        Intrinsics.checkNotNullParameter(giftRechargeDataStore, "giftRechargeDataStore");
        Intrinsics.checkNotNullParameter(giftListRoomRepository, "giftListRoomRepository");
        Intrinsics.checkNotNullParameter(openVsPanelParams, "openVsPanelParams");
        Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(extraDataStore, "extraDataStore");
        Intrinsics.checkNotNullParameter(profitDataStore, "profitDataStore");
        this.a = giftDialogOperationDataStore;
        this.b = giftListShowDataStore;
        this.c = giftRechargeDataStore;
        this.d = giftListRoomRepository;
        this.e = openVsPanelParams;
        this.f = locationInfo;
        this.g = roomDataService;
        this.h = extraDataStore;
        this.i = profitDataStore;
    }
}
