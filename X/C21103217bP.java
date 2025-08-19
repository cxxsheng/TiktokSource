package X;

import X.C1651970syu;
import X.C17ZH;
import X.C21103217bP;
import X.C21109417cP;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereDataStore;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS619S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17bP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21103217bP extends BaseMVIComposableViewModel<C17ZH, Object> implements C07VH {
    public final AtmosphereDataStore v;
    public final String w;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return SetsKt__SetsJVMKt.setOf(this.v);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZH();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21103217bP(AtmosphereDataStore dataStore) {
        super(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.v = dataStore;
        LJIJI();
        this.w = ((C1626850sKO) C1646450sq0.LJJIFFI.getValue(null, C1646450sq0.LIZ[24])).LIZIZ();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        final C17ZH state = (C17ZH) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIIIZ(), new ALambdaS619S0200000_43(this, state, 1));
        AtmosphereDataStore atmosphereDataStore = this.v;
        ReadOnlyProperty readOnlyProperty = atmosphereDataStore.g;
        KProperty<?>[] kPropertyArr = AtmosphereDataStore.n;
        InterfaceC21118217dp interfaceC21118217dp = (InterfaceC21118217dp) readOnlyProperty.getValue(atmosphereDataStore, kPropertyArr[1]);
        AtmosphereDataStore atmosphereDataStore2 = this.v;
        c21109317cO.LIZLLL(interfaceC21118217dp, (InterfaceC21118217dp) atmosphereDataStore2.h.getValue(atmosphereDataStore2, kPropertyArr[2]), new Function3<C1651970syu<C17ZH>, C21109417cP<String>, C21109417cP<Long>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereViewModel$reduce$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C1651970syu<C17ZH> c1651970syu, C21109417cP<String> c21109417cP, C21109417cP<Long> c21109417cP2) {
                C1651970syu<C17ZH> select = c1651970syu;
                C21109417cP<String> information = c21109417cP;
                C21109417cP<Long> endTime = c21109417cP2;
                Intrinsics.checkNotNullParameter(select, "$this$select");
                Intrinsics.checkNotNullParameter(information, "information");
                Intrinsics.checkNotNullParameter(endTime, "endTime");
                long jLongValue = this.this$0.v.LJIIJ().getFirst().longValue();
                C21103217bP c21103217bP = this.this$0;
                String strLIZ = information.LIZ();
                String second = this.this$0.v.LJIIJ().getSecond();
                long jLongValue2 = endTime.LIZ().longValue();
                c21103217bP.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("activity_information", strLIZ);
                linkedHashMap2.put("platform", 1);
                linkedHashMap2.put("effect_id", Long.valueOf(jLongValue));
                linkedHashMap2.put("end_time", Long.valueOf(jLongValue2));
                linkedHashMap.put("arg3", linkedHashMap2);
                linkedHashMap.put("msg_type", 40);
                linkedHashMap.put("arg1", 101);
                linkedHashMap.put("arg2", 1000000);
                linkedHashMap.put("file_path", second);
                C17ZH c17zh = state;
                InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) c17zh.LIZIZ.getValue(c17zh, C17ZH.LIZJ[1]);
                select.getClass();
                C1651970syu.LJIIIZ(interfaceC21118517ds, linkedHashMap);
                return Unit.INSTANCE;
            }
        });
    }
}
