package X;

import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P39, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P39 implements C0P2R {
    public final InterfaceC642470P1u LIZ;
    public boolean LIZIZ;

    @Override // X.C0P2R
    public final MixStreamType LIZJ() {
        return MixStreamType.RTC_CLIENT_MIX;
    }

    @Override // X.C0P2R
    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C0P39(InterfaceC642470P1u liveLinkService) {
        Intrinsics.checkNotNullParameter(liveLinkService, "liveLinkService");
        this.LIZ = liveLinkService;
    }
}
