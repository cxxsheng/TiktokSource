package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1641900sif;
import X.C1642720sjz;
import X.C1647590srq;
import X.C17ZJ;
import X.C17ZK;
import X.C21062617Nt;
import X.C21117317dg;
import X.InterfaceC21062517Ns;
import X.InterfaceC21118217dp;
import Y.AFunctionS474S0100000_42;
import android.text.TextUtils;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickSearchBack;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS168S1100000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftSearchDataStore extends BaseMVIDataStore<GiftSearchDataStore> implements C07VH, InterfaceC21062517Ns {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final BehaviorSubject<Boolean> g;
    public final InterfaceC21118217dp h;
    public final InterfaceC21118217dp i;
    public String j;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC21118217dp<GiftSearchDataStore, Boolean> LJIIIZ() {
        return (InterfaceC21118217dp) this.e.getValue(this, k[0]);
    }

    public final InterfaceC21118217dp<GiftSearchDataStore, String> LJIIJ() {
        return (InterfaceC21118217dp) this.f.getValue(this, k[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIIJJI() {
        return (String) this.i.getValue(this, k[3]);
    }

    public final void LJIIIIZZ() {
        if (LJIILIIL()) {
            return;
        }
        LIZLLL("enterSearch", new ALambdaS927S0100000_43(this, 313));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILIIL() {
        return ((Boolean) this.h.getValue(this, k[2])).booleanValue();
    }

    @Override // X.InterfaceC21062517Ns
    public final Observable<C21062617Nt> observeSearchResult() {
        Observable map = this.g.map(new AFunctionS474S0100000_42(AFLambdaS402S0000000_43.get$arr$(98), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21062517Ns
    public final void back() {
        if (!LJIILIIL()) {
            return;
        }
        LIZLLL("back", new ALambdaS916S0100000_32(this, 303));
        this.j = "";
        C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
        if (c1642720sjzLJ != null) {
            c1642720sjzLJ.LIZ(new ClickSearchBack());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftSearchDataStore.class, "currentIsSearch", "getCurrentIsSearch()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftSearchDataStore.class, "currentSearchKeyword", "getCurrentSearchKeyword()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftSearchDataStore.class, "_currentIsSearch", "get_currentIsSearch()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftSearchDataStore.class, "_currentSearchKeyword", "get_currentSearchKeyword()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftSearchDataStore() {
        C21117317dg c21117317dgLIZ = LJFF(Boolean.FALSE).LIZ();
        KProperty<Object>[] kPropertyArr = k;
        this.e = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.f = LJFF("").LIZ().LIZ(kPropertyArr[1]);
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.g = behaviorSubjectCreate;
        this.h = LJIIIZ();
        this.i = LJIIJ();
        this.j = "";
    }

    @Override // X.InterfaceC21062517Ns
    public final void doSearch(String str) {
        Object objLJFF;
        if (!TextUtils.isEmpty(str)) {
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1647590srq.class);
            } else {
                objLJFF = null;
            }
            C1647590srq c1647590srq = (C1647590srq) objLJFF;
            if (c1647590srq != null) {
                c1647590srq.LIZ(17, str);
            }
        }
        LIZLLL("doSearch", new ALambdaS168S1100000_43(this, str, 2));
    }
}
