package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTLowFrequencyConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1D50, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D50 implements InterfaceC2254221D4v {
    public final C2254151D4o LIZ;

    @Override // X.InterfaceC1024860cfR
    public final void LIZ() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIILIIL(String str, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC1024860cfR
    public final String getTag() {
        return "FTLowFrequencyStrategy";
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LIZJ() {
        return C1D52.LIZJ(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJ() {
        return C1D52.LJFF(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJII() {
        return C1D52.LJ(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJIIJJI() {
        return C1D52.LIZLLL(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final C1D58 getConfig() {
        return (C1D58) FTLowFrequencyConfigSetting.LIZIZ.getValue();
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJIILJJIL() {
        int iIntValue;
        Integer intOrNull;
        C2254151D4o c2254151D4o = this.LIZ;
        c2254151D4o.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_ft_time_");
        sb.append(c2254151D4o.LJIILL());
        String strLJIILLIIL = c2254151D4o.LJIILLIIL(StringBuilderCache.release(sb));
        if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        long serverTime = NetworkUtils.getServerTime() - iIntValue;
        long days = 0;
        if (serverTime > 0) {
            days = TimeUnit.SECONDS.toDays(serverTime);
        }
        if (days < ((C1D59) FTLowFrequencyConfigSetting.LIZIZ.getValue()).LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJFF(C1024850cfQ avatarInfo) {
        Intrinsics.checkNotNullParameter(avatarInfo, "avatarInfo");
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public C1D50(C2254151D4o dataRecordStrategy) {
        Intrinsics.checkNotNullParameter(dataRecordStrategy, "dataRecordStrategy");
        this.LIZ = dataRecordStrategy;
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZIZ(int i, FamiliarDotType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC1024860cfR
    public final String[] LJIIIZ(Keva keva, String str) {
        return C1D52.LIZIZ(keva, str);
    }
}
