package X;

import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P3A, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P3A implements C0P2R {
    public boolean LIZ;
    public final InterfaceC642470P1u LIZIZ;

    @Override // X.C0P2R
    public final MixStreamType LIZJ() {
        return MixStreamType.SERVER_MIX;
    }

    @Override // X.C0P2R
    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C0P3A(InterfaceC642470P1u liveLinkService) {
        Intrinsics.checkNotNullParameter(liveLinkService, "liveLinkService");
        this.LIZIZ = liveLinkService;
    }
}
