package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13N9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13N9 implements C13O5 {
    public static final C13NA LIZIZ;
    public static final C13NA LIZJ;

    public static boolean LIZ(int i, int i2) {
        return (i & i2) == i2;
    }

    static {
        C13NA c13na;
        C13NA c13na2;
        Integer coldBootSelectConfig = PlayerSettingCenter.getColdBootSelectConfig();
        Intrinsics.checkNotNullExpressionValue(coldBootSelectConfig, "<get-coldBootSelectConfig>(...)");
        int iIntValue = coldBootSelectConfig.intValue();
        if (iIntValue == 0) {
            c13na = C13NB.LIZ;
        } else {
            c13na = new C13NA(iIntValue % 100, (iIntValue / 100) % 100, (iIntValue / 10000) % 100);
        }
        LIZIZ = c13na;
        Integer coldBootCacheSelectConfig = PlayerSettingCenter.getColdBootCacheSelectConfig();
        Intrinsics.checkNotNullExpressionValue(coldBootCacheSelectConfig, "<get-coldBootCacheSelectConfig>(...)");
        int iIntValue2 = coldBootCacheSelectConfig.intValue();
        if (iIntValue2 == 0) {
            c13na2 = C13NB.LIZ;
        } else {
            c13na2 = new C13NA(iIntValue2 % 100, (iIntValue2 / 100) % 100, (iIntValue2 / 10000) % 100);
        }
        LIZJ = c13na2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C13NO LIZIZ(final com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r13, X.C13NA r14) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13N9.LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, X.13NA):X.13NO");
    }
}
