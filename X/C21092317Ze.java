package X;

import Y.AObjectS204S0200000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.platform.aio.Severity;
import com.bytedance.revenue.platform.api.core.Uris;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21092317Ze extends AbstractC21092417Zf {
    public final C17AI d;
    public final Lazy e;

    @Override // X.C07VH
    public final void onStart() {
        C790290Usa c790290Usa = InterfaceC790310Usc.LIZ;
        C790280UsZ c790280UsZ = new InterfaceC790310Usc() { // from class: X.0UsZ
            @Override // X.InterfaceC790310Usc
            public final void LIZ(Severity severity, String tag, String message) {
                Intrinsics.checkNotNullParameter(severity, "severity");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC790310Usc
            public final boolean LIZIZ(Severity severity, String tag) {
                Intrinsics.checkNotNullParameter(severity, "severity");
                Intrinsics.checkNotNullParameter(tag, "tag");
                return false;
            }
        };
        c790290Usa.getClass();
        Intrinsics.checkNotNullParameter(c790280UsZ, "<set-?>");
        C790290Usa.LIZIZ = c790280UsZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21092317Ze(C17AI hybridService, InterfaceC21122117eS centerDriverService) {
        super(centerDriverService);
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        Intrinsics.checkNotNullParameter(centerDriverService, "centerDriverService");
        this.d = hybridService;
        this.e = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(368));
    }

    public final void LJIILIIL(InterfaceC21092017Zb centerServiceManager, RevenueInstanceScope scope) {
        C17MI serviceCenter;
        Intrinsics.checkNotNullParameter(centerServiceManager, "centerServiceManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.b.put(scope, centerServiceManager);
        if (!C0QIY.LIZ() && (serviceCenter = centerServiceManager.getServiceCenter()) != null) {
            this.c = new C21122317eU(centerServiceManager.LIZJ(), serviceCenter);
        }
    }

    public final C21122317eU LJIIJ(Context context, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        C21122317eU c21122317eU = this.c;
        if (c21122317eU == null) {
            C17AI c17ai = this.d;
            Uris uris = Uris.INSTANCE;
            ReadOnlyProperty readOnlyProperty = C0QIW.LIZJ;
            KProperty<?>[] kPropertyArr = C0QIW.LIZ;
            Uri.Builder builderBuildUpon = uris.parse((String) readOnlyProperty.getValue(null, kPropertyArr[1])).buildUpon();
            String json = GsonProtectorUtils.toJson(Json.getGson(), C0QIW.LIZLLL.getValue(null, kPropertyArr[2]));
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            C21092917Zk c21092917ZkIC0 = c17ai.IC0(context, builderBuildUpon.appendQueryParameter("revenue_service_urls", json).build(), new AObjectS204S0200000_43(this, (Function0) function0, 100));
            Intrinsics.checkNotNull(c21092917ZkIC0, "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.impl.ui.AnnieXCardImpl");
            C21092817Zj c21092817Zj = c21092917ZkIC0.e;
            for (C17ZU c17zu : ((InterfaceC21068717Qc) this.e.getValue()).Rm()) {
                if (c17zu instanceof C17ZV) {
                    c21092817Zj.registerMethod(c17zu.LIZ, ((C17ZV) c17zu).LIZIZ);
                } else if (c17zu instanceof C17ZW) {
                    c21092817Zj.registerMethod(c17zu.LIZ, (BaseStatelessMethod<?, ?>) null);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            ReadOnlyProperty readOnlyProperty2 = C0QIY.LIZJ;
            KProperty<?>[] kPropertyArr2 = C0QIY.LIZ;
            c21092817Zj.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_service_center_reuse", Boolean.valueOf(C0QIY.LIZ())), TuplesKt.to("live_service_center_aiolink_async", Boolean.valueOf(((Boolean) readOnlyProperty2.getValue(null, kPropertyArr2[1])).booleanValue())), TuplesKt.to("live_redpacket_service_lazy_load", Boolean.valueOf(((Boolean) C0QIY.LIZLLL.getValue(null, kPropertyArr2[2])).booleanValue()))));
            InterfaceC21122117eS interfaceC21122117eS = this.a;
            C21133517gI c21133517gI = c21092917ZkIC0.b;
            Intrinsics.checkNotNull(c21133517gI);
            interfaceC21122117eS.LJJII(c21133517gI);
            C21122317eU c21122317eU2 = new C21122317eU(c21092917ZkIC0.b, c21092917ZkIC0);
            this.c = c21122317eU2;
            return c21122317eU2;
        }
        return c21122317eU;
    }
}
