package X;

import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20899516je extends C20895516j0 implements InterfaceC20900416jn {
    public final InterfaceC20900716jq k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f4312m;
    public boolean n;
    public int o;
    public long p;
    public boolean q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4313t;
    public String u;
    public Integer v;
    public Integer w;
    public Map<String, String> x;
    public boolean y;
    public final NextLiveData<Unit> z;

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.k;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.k;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.k;
    }

    public final void LIZ(InterfaceC20912116lg interfaceC20912116lg, InterfaceC20908616l7 interfaceC20908616l7, boolean z) {
        String inviteModeStatus;
        Integer numValueOf;
        boolean z2 = true;
        this.n = true;
        if (interfaceC20912116lg == null || !interfaceC20912116lg.Gh0()) {
            z2 = false;
        }
        this.f4313t = z2;
        Map<String, String> mapKj0 = null;
        if (interfaceC20908616l7 != null) {
            inviteModeStatus = interfaceC20908616l7.getInviteModeStatus();
        } else {
            inviteModeStatus = null;
        }
        this.u = inviteModeStatus;
        this.w = Integer.valueOf(C20900316jm.LJJIIZ(this).LLILZ());
        if (interfaceC20912116lg != null) {
            numValueOf = Integer.valueOf(interfaceC20912116lg.ql0());
        } else {
            numValueOf = null;
        }
        this.v = numValueOf;
        if (interfaceC20912116lg != null) {
            mapKj0 = interfaceC20912116lg.kj0();
        }
        this.x = mapKj0;
        this.y = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20899516je(InterfaceC20900716jq context, InterfaceC20923716nY anchorRtcManager, InterfaceC1487320ohL roomService, InterfaceC20897816jN internalLinkService) {
        super(context, roomService, internalLinkService);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        this.k = context;
        this.o = 1;
        this.z = new NextLiveData<>();
    }
}
