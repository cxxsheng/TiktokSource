package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053480dPb extends C1038920d27<C1038870d22> {
    public final AbstractC1049720dJX g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1049070dIU() { // from class: X.0dPc
            @Override // X.InterfaceC1049070dIU
            public final AbstractC1049720dJX Yi0() {
                return this.a.g;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1053480dPb(C1055690dTA context) {
        super(C1038870d22.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = context;
    }
}
