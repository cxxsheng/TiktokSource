package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725840SSl {
    public static final int LIZ;
    public static final int LIZIZ;

    static {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        Integer num = ThemeStore.LJIIJ().LJIJI;
        Integer num2 = null;
        if (num == null) {
            num = null;
        }
        if (num != null) {
            Context contextLIZ = C0SYK.LIZ();
            Integer num3 = ThemeStore.LJIIJ().LJIJI;
            if (num3 == null) {
                num3 = null;
            }
            Intrinsics.checkNotNull(num3);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZ, num3.intValue());
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#343434");
        }
        LIZ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (ThemeStore.LJIIJ().LJIJJ != null) {
            Context contextLIZ2 = C0SYK.LIZ();
            Integer num4 = ThemeStore.LJIIJ().LJIJJ;
            if (num4 != null) {
                num2 = num4;
            }
            Intrinsics.checkNotNull(num2);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZ2, num2.intValue());
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#343434");
        }
        LIZIZ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#43a3d1");
    }
}
