package Y;

import X.C0R84;
import X.C0RIU;
import X.C1766520vxf;
import X.C2268221DjV;
import X.C764890Tsi;
import com.GlobalProxyLancet;
import com.bytedance.ies.nleeditor.NLE;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes9.dex */
public class ACallableS218S0000000_16 implements Callable {
    public final int $t;

    public static final Object call$1(ACallableS218S0000000_16 aCallableS218S0000000_16) {
        int i = C0R84.k;
        return "";
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public ACallableS218S0000000_16(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS218S0000000_16 aCallableS218S0000000_16) {
        Object objCreateFailure;
        if (EditorPerfOptSwitch.LIZ().getEditInfiniProjectSdkLoadOpt()) {
            try {
                NLE.LIZ.LIZIZ(false);
                C1766520vxf.LIZ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (EditorPerfOptSwitch.LIZ().getEditTemplateSdkLoadOpt()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            if (C764890Tsi.LIZ()) {
                try {
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService.LIZ.LJJIJL();
                } catch (Throwable th2) {
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (EditorPerfOptSwitch.LIZ().getEditIlaSdkLoadOpt()) {
            try {
                ILASDKInitializer.LIZ.LIZIZ();
            } catch (Throwable th3) {
                objCreateFailure = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        return Result.m1865boximpl(objCreateFailure);
    }

    public ACallableS218S0000000_16(C0RIU c0riu, int i) {
        this.$t = i;
    }
}
