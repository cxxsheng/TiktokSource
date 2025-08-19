package X;

import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudiencePKComponent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20882816gx implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final C20882916gy b;
    public final DoubleAudiencePKComponent c;
    public final String d;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    public final void LIZ(String str) {
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload pkWidget source=");
        sb.append(str);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        this.b.LIZIZ.LIZ();
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null) {
            interfaceC20887716hkLJJIFFI.o4(4, false, false);
        }
        DoubleAudiencePKComponent doubleAudiencePKComponent = this.c;
        if (doubleAudiencePKComponent.j && doubleAudiencePKComponent.g) {
            doubleAudiencePKComponent.LIZ(0L, "finish_interact");
        }
    }

    public C20882816gx(InterfaceC20900516jo context, C20882916gy bizDataContext, DoubleAudiencePKComponent pkComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(pkComponent, "pkComponent");
        this.a = context;
        this.b = bizDataContext;
        this.c = pkComponent;
        this.d = "DoubleAudienceLifeControlOperationComponent";
    }
}
