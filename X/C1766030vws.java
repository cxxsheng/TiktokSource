package X;

import com.GlobalProxyLancet;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766030vws implements C0R5O {
    public final Gson LIZ;
    public final VESDKABManager LIZIZ;
    public final ResourceFinder LIZJ;
    public final InterfaceC1765640vwF LIZLLL;
    public final C1765560vw7 LJ;
    public final ExecutorService LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final File LJIIIZ;
    public final String LJIIJ;

    public final InterfaceC705590RfG LIZ() {
        return (InterfaceC705590RfG) this.LJI.getValue();
    }

    public final int LIZIZ() {
        Map<String, Integer> map = C1766610vxo.LIZIZ;
        if (map != null) {
            Integer num = map.get("lower_fps_min_side_threshold");
            if (num == null) {
                return 1090;
            }
            return num.intValue();
        }
        try {
            if (!C765500Tth.LJFF()) {
                Integer hdHwDecoderMinSideSize = C01Z8.LIZIZ.LIZ.getHdHwDecoderMinSideSize();
                Intrinsics.checkNotNullExpressionValue(hdHwDecoderMinSideSize, "getHdHwDecoderMinSideSize(...)");
                int iIntValue = hdHwDecoderMinSideSize.intValue();
                if (iIntValue <= 720 || iIntValue >= 2200) {
                    return 1090;
                }
                return iIntValue;
            }
            return 1090;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.asc", "glowfph2hwdec13minsid", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
        }
        return 1090;
    }

    public C1766030vws(Gson gSon, VESDKABManager veSDKABManager, C1765680vwJ c1765680vwJ, C1766080vwx c1766080vwx, C1765560vw7 veAppField) {
        Intrinsics.checkNotNullParameter(gSon, "gSon");
        Intrinsics.checkNotNullParameter(veSDKABManager, "veSDKABManager");
        Intrinsics.checkNotNullParameter(veAppField, "veAppField");
        this.LIZ = gSon;
        this.LIZIZ = veSDKABManager;
        this.LIZJ = c1765680vwJ;
        this.LIZLLL = c1766080vwx;
        this.LJ = veAppField;
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor(...)");
        this.LJFF = normalExecutor;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(397));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(220));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(219));
        this.LJIIIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C704300RdB.LIZIZ()), "vesdk");
        this.LJIIJ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    }
}
