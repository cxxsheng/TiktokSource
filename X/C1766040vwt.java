package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.creativex.litecam.context.PreviewSize;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.closefriends.impls.MomentInitializeServiceImpl$initLiteCam$1;
import com.ss.android.ugc.aweme.property.RecordOutputCategory;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766040vwt implements InterfaceC1761910vqE {
    public final Gson LIZ;
    public final ResourceFinder LIZIZ;
    public final ExecutorService LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final File LJFF;

    @Override // X.InterfaceC1761910vqE
    public final File getWorkspace() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1761910vqE
    public final int LIZ() {
        return ((Number) RecordOutputCategory.LIZ.getValue()).intValue();
    }

    @Override // X.InterfaceC1761910vqE
    public final InterfaceC1761790vq2 getLogger() {
        return (InterfaceC1761790vq2) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1761910vqE
    public final PreviewSize LJIILJJIL() {
        String str = RecordVideoSizeManager.LIZ;
        com.ss.android.ugc.asve.context.PreviewSize previewSizeLIZLLL = RecordVideoSizeManager.LIZLLL(this.LIZ);
        if (previewSizeLIZLLL != null) {
            return new PreviewSize(previewSizeLIZLLL.getWidth(), previewSizeLIZLLL.getHeight());
        }
        return null;
    }

    public C1766040vwt(Gson gSon, VESDKABManager vesdkabManager, MomentInitializeServiceImpl$initLiteCam$1 momentInitializeServiceImpl$initLiteCam$1, C1765560vw7 veAppField) {
        Intrinsics.checkNotNullParameter(gSon, "gSon");
        Intrinsics.checkNotNullParameter(vesdkabManager, "vesdkabManager");
        Intrinsics.checkNotNullParameter(veAppField, "veAppField");
        this.LIZ = gSon;
        this.LIZIZ = momentInitializeServiceImpl$initLiteCam$1;
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor(...)");
        this.LIZJ = normalExecutor;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(106));
        Application application = C1764640vud.LIZIZ;
        if (application != null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "vesdk");
            if (!file.exists()) {
                C1771850w6G.LIZIZ("LiteCam file not exist");
                if (!file.mkdirs()) {
                    C1771850w6G.LIZIZ("LiteCam file mkdirs fail");
                }
            }
            this.LJFF = file;
            try {
                Integer hdHwDecoderMinSideSize = C01Z8.LIZIZ.LIZ.getHdHwDecoderMinSideSize();
                Intrinsics.checkNotNullExpressionValue(hdHwDecoderMinSideSize, "getHdHwDecoderMinSideSize(...)");
                if (hdHwDecoderMinSideSize.intValue() > 720) {
                }
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.imp3.mom22", "<i", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            }
            String.valueOf(C765500Tth.LIZ());
            return;
        }
        "call LiteCamInitializer::attachApplication first".toString();
        throw new IllegalArgumentException("call LiteCamInitializer::attachApplication first");
    }
}
