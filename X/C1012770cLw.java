package X;

import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012770cLw implements InterfaceC1012810cM0 {
    @Override // X.InterfaceC1012810cM0
    public final boolean LIZ() {
        return C1006140cBF.LJIILLIIL();
    }

    @Override // X.InterfaceC1012810cM0
    public final boolean LIZIZ() {
        Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("relation_lable_switch", Boolean.FALSE);
        Intrinsics.checkNotNull(liveSettingValue, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) liveSettingValue).booleanValue();
    }
}
