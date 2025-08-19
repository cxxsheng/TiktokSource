package Y;

import X.C0MCK;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public class AObjectS22S0000000_13 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public AObjectS22S0000000_13(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        return Keva.getRepo("KeyBoardHeightSp");
    }

    public static final Object invoke$1(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        IMLog.e("EmojiUploadHelper", "openAlbum need load tools plugin, but fail");
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        IMLog.e("EmojiUploadHelper", "openAlbum need load tools plugin, but fail");
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        return Boolean.valueOf(StringsKt__StringsJVMKt.equals("oppo", Build.BRAND, true));
    }

    public static final Object invoke$8(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        return Boolean.valueOf(StringsKt__StringsJVMKt.equals("vivo", Build.BRAND, true));
    }

    public static final Object invoke$3(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        boolean z;
        Lazy lazy = C0MCK.LIZ;
        if (((String) C0MCK.LIZIZ.getValue()).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$5(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        boolean z;
        Lazy lazy = C0MCK.LIZ;
        if (((String) C0MCK.LIZLLL.getValue()).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$4(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        try {
            String strLIZ = C0MCK.LIZ("ro.miui.ui.version.name");
            if (strLIZ != null) {
                String strSubstring = strLIZ.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro15.rom5", "miuiVersion_delegate$lambda$1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static final Object invoke$6(AObjectS22S0000000_13 aObjectS22S0000000_13) {
        try {
            String strLIZ = C0MCK.LIZ("ro.build.version.emui");
            if (strLIZ != null) {
                String strSubstring = strLIZ.substring(10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro15.rom5", "emuiVersion_delegate$lambda$3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }
}
