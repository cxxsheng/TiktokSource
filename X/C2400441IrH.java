package X;

import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400441IrH extends AbstractC2400651Irc {
    public final int LIZIZ;

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final void LIZIZ() {
    }

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return 0;
    }

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final String getSchema() {
        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return C1481420oXp.LIZ();
    }

    public C2400441IrH() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LJ;
    }

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final String getDescription() {
        C0CMU pkService;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (pkService = iLinkServiceExternal.getPkService()) != null && pkService.Ec() > 0) {
            return "已被系统静音";
        }
        return "已设置为静音";
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "perf_mic_muted"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400651Irc
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XD) {
            return new C2400461IrJ();
        }
        if (event instanceof C1919707Xc) {
            return new C2400461IrJ();
        }
        if (event instanceof C07XQ) {
            return new C2400471IrK();
        }
        if (event instanceof C07XR) {
            return new C2400451IrI();
        }
        return this;
    }
}
