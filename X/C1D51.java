package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTAvatarDesensitizationConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D51, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D51 implements InterfaceC2254221D4v {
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
        return "FTAvatarDesensitizationStrategy";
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
        return (C1D58) FTAvatarDesensitizationConfigSetting.LIZIZ.getValue();
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJIILJJIL() {
        C2254151D4o c2254151D4o = this.LIZ;
        if (C1024920cfX.LIZIZ(c2254151D4o.LIZ, c2254151D4o.LJIJ()).length >= ((C1D57) FTAvatarDesensitizationConfigSetting.LIZIZ.getValue()).LIZIZ()) {
            return true;
        }
        return false;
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

    public C1D51(C2254151D4o dataRecordStrategy) {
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
