package X;

import Y.AObjectS25S0210000_43;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.171L, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171L implements InterfaceC20954416sV {
    public final /* synthetic */ MultiDynamicManager LIZ;
    public final /* synthetic */ boolean LIZIZ;

    @Override // X.InterfaceC20954416sV
    public final void LIZ() {
        this.LIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC20954416sV
    public final void LIZIZ(C17MI hybridCard) {
        Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
        C21223317um.LIZLLL("MultiDynamicManager", "use preload lynx load success ");
        C171K c171k = (C171K) GsonProtectorUtils.fromJson(Json.getGson(), AnonymousClass1700.LIZ.LIZJ(), TypesJVMKt.getJavaType(Reflection.typeOf(C171K.class)));
        this.LIZ.g.put(c171k.LJIILJJIL(), hybridCard);
        MultiDynamicManager multiDynamicManager = this.LIZ;
        multiDynamicManager.LJIJI(c171k, new AObjectS25S0210000_43(multiDynamicManager, this.LIZIZ, hybridCard, 2));
    }

    public C171L(MultiDynamicManager multiDynamicManager, boolean z) {
        this.LIZ = multiDynamicManager;
        this.LIZIZ = z;
    }
}
