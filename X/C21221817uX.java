package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.17uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21221817uX implements C07VH {
    public final InterfaceC21223517uo a;
    public final C21222617uf b;
    public final C21221917uY c;
    public final C1919790zws d;
    public final C21223217ul e;
    public final C21222417ud f;
    public final C21222517ue g;
    public final CompositeDisposable h;
    public final BehaviorSubject<C745440T5v> i;
    public final BehaviorSubject<C21224117uu> j;
    public final BehaviorSubject<C21223017uj> k;

    public final void LIZIZ() {
        int iLIZIZ;
        BehaviorSubject<C21223017uj> behaviorSubject = this.k;
        C745440T5v value = this.i.getValue();
        if (value != null) {
            iLIZIZ = value.LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        behaviorSubject.onNext(new C21223017uj(iLIZIZ, -1, 0, 0L));
    }

    public final void LIZ() {
        String strLIZIZ;
        C21224117uu value = this.j.getValue();
        if (value != null && (strLIZIZ = value.LIZIZ()) != null) {
            this.a.m81(strLIZIZ);
            this.b.a.refreshAvailableDiamonds("gift_panel");
        }
        this.j.onNext(new C21224117uu(0, null));
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223217ul c21223217ul = this.e;
        C1919790zws giftLocationInfo = this.d;
        c21223217ul.getClass();
        Intrinsics.checkNotNullParameter(giftLocationInfo, "giftLocationInfo");
        c21223217ul.d.LIZLLL = 0L;
        c21223217ul.e = System.currentTimeMillis();
        c21223217ul.c = System.currentTimeMillis() + Random.Default.nextInt();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21223017uj LIZJ() {
        /*
            r11 = this;
            X.0zws r0 = r11.d
            long r0 = r0.LIZ
            java.lang.String r5 = java.lang.String.valueOf(r0)
            X.17uY r0 = r11.c
            io.reactivex.subjects.BehaviorSubject<X.17uA> r0 = r0.k
            java.lang.Object r0 = r0.getValue()
            X.17uA r0 = (X.InterfaceC21219517uA) r0
            r6 = 0
            if (r0 == 0) goto L63
            java.util.List r1 = r0.getPageList()
            if (r1 == 0) goto L63
            io.reactivex.subjects.BehaviorSubject<X.0T5v> r0 = r11.i
            java.lang.Object r0 = r0.getValue()
            X.0T5v r0 = (X.C745440T5v) r0
            if (r0 == 0) goto L61
            int r0 = r0.LIZIZ()
        L29:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            X.17uM r0 = (X.InterfaceC21220717uM) r0
            if (r0 == 0) goto L63
            java.util.List r0 = r0.getGiftList()
            if (r0 == 0) goto L63
            java.util.Iterator r4 = r0.iterator()
            r7 = 0
            r3 = 0
        L3d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r4.next()
            int r2 = r3 + 1
            if (r3 >= 0) goto L4e
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L4e:
            X.17uL r0 = (X.InterfaceC21220617uL) r0
            long r0 = r0.getGiftId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L5f
            r7 = r3
        L5f:
            r3 = r2
            goto L3d
        L61:
            r0 = 0
            goto L29
        L63:
            r7 = 0
        L64:
            X.17uj r5 = new X.17uj
            io.reactivex.subjects.BehaviorSubject<X.0T5v> r0 = r11.i
            java.lang.Object r0 = r0.getValue()
            X.0T5v r0 = (X.C745440T5v) r0
            if (r0 == 0) goto L74
            int r6 = r0.LIZIZ()
        L74:
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21221817uX.LIZJ():X.17uj");
    }

    @Override // X.C07VH
    public final void onStop() {
        int iLIZIZ;
        List<InterfaceC21220717uM> pageList;
        InterfaceC21220717uM interfaceC21220717uM;
        List<InterfaceC21220617uL> giftList;
        InterfaceC21220617uL interfaceC21220617uL;
        String tabName;
        InterfaceC21219517uA value = this.c.k.getValue();
        C745440T5v value2 = this.i.getValue();
        int iLIZ = 0;
        if (value2 != null) {
            iLIZIZ = value2.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        C21223017uj value3 = this.k.getValue();
        if (value3 != null) {
            iLIZ = value3.LIZ();
        }
        if (value != null && (pageList = value.getPageList()) != null && (interfaceC21220717uM = (InterfaceC21220717uM) CollectionsKt___CollectionsKt.getOrNull(pageList, iLIZIZ)) != null && (giftList = interfaceC21220717uM.getGiftList()) != null && (interfaceC21220617uL = (InterfaceC21220617uL) CollectionsKt___CollectionsKt.getOrNull(giftList, iLIZ)) != null) {
            interfaceC21220617uL.getGiftId();
            C21223217ul c21223217ul = this.e;
            InterfaceC21220717uM interfaceC21220717uM2 = (InterfaceC21220717uM) CollectionsKt___CollectionsKt.getOrNull(value.getPageList(), iLIZIZ);
            if (interfaceC21220717uM2 == null || (tabName = interfaceC21220717uM2.getTabName()) == null) {
                tabName = "";
            }
            c21223217ul.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - c21223217ul.e;
            int i = (iLIZ / 4) + 1;
            C1148580fsz c1148580fsz = new C1148580fsz();
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            c1148680ft9.LIZ("stay_duration", String.valueOf(jCurrentTimeMillis));
            c1148680ft9.LIZ("tab_name", tabName);
            c1148680ft9.LIZ("tab_location", String.valueOf(iLIZIZ + 1));
            c1148680ft9.LIZ("start_row_location", String.valueOf(i));
            c1148680ft9.LIZ("end_row_location", String.valueOf(i + 2));
            c1148680ft9.LIZ("gift_dialog_request_id", String.valueOf(c21223217ul.c));
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_tab_leave", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        this.h.clear();
    }

    public C21221817uX(InterfaceC21223517uo sendGiftService, C21222617uf giftRechargeDataStore, C21221917uY giftListShowDataStore, C1919790zws giftLocationInfo, C21223217ul logService, C21222417ud giftListRoomRepository, C21222517ue giftExtraRepository) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(sendGiftService, "sendGiftService");
        Intrinsics.checkNotNullParameter(giftRechargeDataStore, "giftRechargeDataStore");
        Intrinsics.checkNotNullParameter(giftListShowDataStore, "giftListShowDataStore");
        Intrinsics.checkNotNullParameter(giftLocationInfo, "giftLocationInfo");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftListRoomRepository, "giftListRoomRepository");
        Intrinsics.checkNotNullParameter(giftExtraRepository, "giftExtraRepository");
        this.a = sendGiftService;
        this.b = giftRechargeDataStore;
        this.c = giftListShowDataStore;
        this.d = giftLocationInfo;
        this.e = logService;
        this.f = giftListRoomRepository;
        this.g = giftExtraRepository;
        this.h = new CompositeDisposable();
        Integer num = (Integer) ((LinkedHashMap) giftListShowDataStore.i).get(Integer.valueOf(giftLocationInfo.LIZIZ));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        BehaviorSubject<C745440T5v> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C745440T5v(iIntValue));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.i = behaviorSubjectCreateDefault;
        BehaviorSubject<C21224117uu> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(new C21224117uu(0, null));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(value)");
        this.j = behaviorSubjectCreateDefault2;
        BehaviorSubject<C21223017uj> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(LIZJ());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(value)");
        this.k = behaviorSubjectCreateDefault3;
    }
}
