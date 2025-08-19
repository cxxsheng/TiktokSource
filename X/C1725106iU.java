package X;

import com.bytedance.android.live.commonui.LiveSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1725106iU extends AbstractC1711206gF {
    public Class<? extends InterfaceC1774706qU> LIZJ;

    public final boolean LJIILL() {
        boolean z = false;
        if (C1739306km.LIZIZ() == null) {
            return false;
        }
        if (LIZJ() && (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() || !LIZIZ())) {
            z = true;
        }
        return !Intrinsics.areEqual(this.LIZJ, r2.LIZLLL(z));
    }
}
