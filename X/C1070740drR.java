package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070740drR extends AbstractC1072290dtw {
    public final C1068600dnz d;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1070740drR(C1068860doP pageData) {
        super(pageData, pageData.LIZIZ);
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.d = new C1068600dnz(pageData);
    }
}
