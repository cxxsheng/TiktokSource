package X;

import Y.AObjectS334S0200000_24;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1067070dlW extends AbstractC1054570dRM {
    public final /* synthetic */ InterfaceC1051350dMA a;
    public final /* synthetic */ ViewOnClickListenerC1072750dug b;

    @Override // X.AbstractC1054570dRM, X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        return this.a;
    }

    public C1067070dlW(ViewOnClickListenerC1072750dug viewOnClickListenerC1072750dug, InterfaceC1051350dMA interfaceC1051350dMA) {
        this.b = viewOnClickListenerC1072750dug;
        this.a = interfaceC1051350dMA;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 c03b7, String eventName) {
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new AObjectS334S0200000_24(this, c03b7, 1));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.SHOW_MORE_REPLY);
    }
}
