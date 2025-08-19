package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400451IrI extends AbstractC2400651Irc {
    public final int LIZIZ;
    public final String LIZJ;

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

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return R.drawable.__res_0x7f0871ea;
    }

    @Override // X.AbstractC2400651Irc, X.InterfaceC1920907Xo
    public final String getDescription() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LIZIZ;
    }

    public C2400451IrI() {
        C2400541IrR.LIZ.getClass();
        this.LIZIZ = C2400541IrR.LJ;
        this.LIZJ = "没有声音输出";
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "perf_mic_error"), TuplesKt.to("suggest_type", "performance"));
    }

    @Override // X.AbstractC2400651Irc
    public final InterfaceC1920907Xo LJIJJ(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XC) {
            return new C2400471IrK();
        }
        if (event instanceof C1919707Xc) {
            return new C2400471IrK();
        }
        if (event instanceof C2400491IrM) {
            return new C2400461IrJ();
        }
        if (event instanceof C2400481IrL) {
            return new C2400441IrH();
        }
        return this;
    }
}
