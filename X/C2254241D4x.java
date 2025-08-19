package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTHideDotEnterWithoutConsumeConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1D4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254241D4x implements InterfaceC2254221D4v {
    public final C2254151D4o LIZ;
    public final Keva LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1024860cfR
    public final void LIZ() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1024860cfR
    public final String getTag() {
        return "FTHideDotEnterWithoutConsumeStrategy";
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
        return (C1D58) FTHideDotEnterWithoutConsumeConfigSetting.LIZIZ.getValue();
    }

    public static String LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide_dot_enter_without_consume_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJIILJJIL() {
        Integer intOrNull;
        int i = 0;
        for (String str : C1D52.LIZIZ(this.LIZIZ, LJIILL())) {
            if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
                break;
            }
            i++;
            if (i >= ((C1D54) FTHideDotEnterWithoutConsumeConfigSetting.LIZIZ.getValue()).LIZJ()) {
                return true;
            }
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

    @Override // X.InterfaceC1024860cfR
    public final void LJI(boolean z) {
        int iIntValue;
        Integer intOrNull;
        if (z) {
            return;
        }
        if (!this.LIZJ) {
            C1D52.LIZ(this, LJIILL(), 0, this.LIZIZ);
            return;
        }
        int iLJIIZILJ = this.LIZ.LJIIZILJ();
        C2254151D4o c2254151D4o = this.LIZ;
        String strLJIILLIIL = c2254151D4o.LJIILLIIL(c2254151D4o.LJIJJ());
        if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Lazy lazy = FTHideDotEnterWithoutConsumeConfigSetting.LIZIZ;
        if (iLJIIZILJ <= ((C1D54) lazy.getValue()).LIZLLL() && iIntValue <= ((C1D54) lazy.getValue()).LIZIZ()) {
            C1D52.LIZ(this, LJIILL(), 1, this.LIZIZ);
        } else {
            C1D52.LIZ(this, LJIILL(), 0, this.LIZIZ);
        }
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZIZ(int i, FamiliarDotType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC1024860cfR
    public final String[] LJIIIZ(Keva keva, String str) {
        return C1D52.LIZIZ(keva, str);
    }

    public C2254241D4x(C2254151D4o dataRecordStrategy, Keva keva) {
        Intrinsics.checkNotNullParameter(dataRecordStrategy, "dataRecordStrategy");
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = dataRecordStrategy;
        this.LIZIZ = keva;
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIILIIL(String str, boolean z, boolean z2) {
        if (z) {
            return;
        }
        this.LIZJ = StringExtKt.isNotNullOrEmpty(str);
    }
}
