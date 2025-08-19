package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054520dRH extends AbstractC1054570dRM {
    public final /* synthetic */ InterfaceC1051350dMA a;
    public final /* synthetic */ InterfaceC1051350dMA b;

    @Override // X.AbstractC1054570dRM, X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        return this.b;
    }

    @Override // X.AbstractC1054570dRM, X.InterfaceC1051350dMA
    public final ITrackContext mh() {
        return this.a.mh();
    }

    public C1054520dRH(InterfaceC1051350dMA interfaceC1051350dMA, InterfaceC1051350dMA interfaceC1051350dMA2) {
        this.a = interfaceC1051350dMA;
        this.b = interfaceC1051350dMA2;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 params, String eventName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a.nh(params, eventName);
    }
}
