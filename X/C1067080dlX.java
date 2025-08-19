package X;

import Y.AObjectS334S0200000_24;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1067080dlX extends AbstractC1054570dRM {
    public final /* synthetic */ ViewOnClickListenerC1072750dug a;

    public C1067080dlX(ViewOnClickListenerC1072750dug viewOnClickListenerC1072750dug) {
        this.a = viewOnClickListenerC1072750dug;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 c03b7, String eventName) {
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new AObjectS334S0200000_24(this, c03b7, 0));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT_FINISH);
    }
}
