package X;

import com.bytedance.android.live.profit.redpacket.RedPacketScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NT, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NT implements C07VH, C17W3 {
    public final RevenueInstanceScope a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1640640sgd c;
    public final InterfaceC1641580si9 d;
    public final InterfaceC21093617Zr e;
    public final InterfaceC1628150sMU f;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        boolean z;
        boolean z2 = false;
        if (this.b.k6().isStar() || this.b.k6().isKoiRoom() || ((this.b.k6().isMediaRoom() && !this.b.isAnchor()) || this.c.ye1())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RedPacket is not loaded, isStarRoom=");
            sb.append(this.b.k6().isStar());
            sb.append(", isKoiRoom=");
            sb.append(this.b.k6().isKoiRoom());
            sb.append(", isAudienceMediaRoom=");
            if (this.b.k6().isMediaRoom() && !this.b.isAnchor()) {
                z2 = true;
            }
            sb.append(z2);
            sb.append(", isVs=");
            sb.append(this.c.ye1());
            C20878916gK.LIZ("ttlive_red_packet", StringBuilderCache.release(sb));
            return;
        }
        RedPacketScope.__ScopeImpl __scopeimpl = new RedPacketScope.__ScopeImpl(this.a);
        __scopeimpl.setContext(this.b.getContext());
        if (C671060QDt.LIZIZ().getLuckyBoxType() > 0) {
            z = true;
        } else {
            z = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((Number) C17ST.LJIILLIIL.getValue(null, C17ST.LIZ[14])).intValue() > 0) {
            z2 = true;
        }
        __scopeimpl.setRedPacketContext(new C17NV(z, jCurrentTimeMillis, z2));
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
    }

    public C17NT(RevenueInstanceScope instScope, InterfaceC1642330sjM roomDataService, InterfaceC1640640sgd vsService, InterfaceC1641580si9 messageService, InterfaceC21093617Zr rpcService, InterfaceC1628150sMU stiService) {
        Intrinsics.checkNotNullParameter(instScope, "instScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(vsService, "vsService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(stiService, "stiService");
        this.a = instScope;
        this.b = roomDataService;
        this.c = vsService;
        this.d = messageService;
        this.e = rpcService;
        this.f = stiService;
    }
}
