package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1650200sw3;
import X.C21117317dg;
import X.C21201417rF;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S0110000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftScrollDataStore extends BaseMVIDataStore<GiftScrollDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final InterfaceC21118217dp g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    public final InterfaceC21118217dp<GiftScrollDataStore, HashMap<Integer, Boolean>> LJIIIIZZ() {
        return (InterfaceC21118217dp) this.e.getValue(this, h[0]);
    }

    public final InterfaceC21118217dp<GiftScrollDataStore, Boolean> LJIIIZ() {
        return (InterfaceC21118217dp) this.f.getValue(this, h[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftScrollDataStore.class, "currentIsFirstScreen", "getCurrentIsFirstScreen()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftScrollDataStore.class, "currentSelectedGiftIsShow", "getCurrentSelectedGiftIsShow()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftScrollDataStore.class, "_currentSelectedGiftIsShow", "get_currentSelectedGiftIsShow()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public GiftScrollDataStore() {
        C21117317dg c21117317dgLIZ = LJFF(new HashMap()).LIZ();
        KProperty<Object>[] kPropertyArr = h;
        this.e = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.f = LJFF(Boolean.TRUE).LIZ().LIZ(kPropertyArr[1]);
        this.g = LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI(boolean z) {
        C21201417rF.LIZ.getClass();
        if (C21201417rF.LJJIII.getGiftShowChangeOpt() && ((Boolean) this.g.getValue(this, h[2])).booleanValue() == z) {
            return;
        }
        LIZLLL("onGiftShowRangeChanged", new ALambdaS100S0110000_32(this, z, 1));
    }

    public final void LJIIJ(final int i, final boolean z) {
        LIZLLL("onFirstScreenChanged", new Function1<InterfaceC21118017dn<GiftScrollDataStore>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftScrollDataStore$onFirstScreenChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21118017dn<GiftScrollDataStore> interfaceC21118017dn) {
                InterfaceC21118017dn<GiftScrollDataStore> mutateExternal = interfaceC21118017dn;
                Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
                HashMap map = (HashMap) mutateExternal.LIZIZ(this.this$0.LJIIIIZZ());
                if (!Intrinsics.areEqual(map.get(Integer.valueOf(i)), Boolean.valueOf(z))) {
                    map.put(Integer.valueOf(i), Boolean.valueOf(z));
                    mutateExternal.LIZ(this.this$0.LJIIIIZZ(), map);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
