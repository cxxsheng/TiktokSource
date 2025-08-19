package X;

import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337891GWq implements InterfaceC2337901GWr {
    public final C2337881GWp LIZ;

    @Override // X.InterfaceC2337901GWr
    public final SwitchConfig LIZ() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC2337901GWr
    public final Map<String, Integer> LIZIZ() {
        return this.LIZ.LJFF;
    }

    @Override // X.InterfaceC2337901GWr
    public final BidInfo getBidInfo() {
        return this.LIZ.LIZ;
    }

    @Override // X.InterfaceC2337901GWr
    public final CheckFilter getCheckFilter() {
        return this.LIZ.LJII;
    }

    @Override // X.InterfaceC2337901GWr
    public final int getDuration() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC2337901GWr
    public final Set<String> getHostWhiteSet() {
        return this.LIZ.LJI;
    }

    @Override // X.InterfaceC2337901GWr
    public final long getSettingId() {
        return this.LIZ.LJ;
    }

    @Override // X.InterfaceC2337901GWr
    public final long getUpdateTime() {
        return this.LIZ.LIZJ;
    }

    public C2337891GWq(C2337881GWp hybridSetting) {
        Intrinsics.checkNotNullParameter(hybridSetting, "hybridSetting");
        this.LIZ = hybridSetting;
    }
}
