package X;

import Y.ACallableS113S0200000_18;
import Y.ACallableS405S0100000_18;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile.SingleImageOptimizedRatioTransformOperation;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.ugc.aweme.creative.PublishStageImageSceneParams;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYN extends C755690Tds<SynthetiseResult> {
    public final /* synthetic */ VideoPublishEditModel j;
    public final /* synthetic */ Context k;
    public final /* synthetic */ C719710S4w l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TYN(C719710S4w c719710S4w, VideoPublishEditModel videoPublishEditModel, Context context) {
        final C0S1E c0s1eLIZLLL;
        super(0);
        this.l = c719710S4w;
        this.j = videoPublishEditModel;
        this.k = context;
        if (videoPublishEditModel.getSaveLocalModel().getStartDownloadTime() == null || videoPublishEditModel.getSaveLocalModel().getStartDownloadTime().longValue() == -1) {
            videoPublishEditModel.getSaveLocalModel().setStartDownloadTime(Long.valueOf(System.currentTimeMillis()));
        }
        ((ArrayList) C719710S4w.g).add(this);
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            Task taskCall = Task.call(new ACallableS113S0200000_18(videoPublishEditModel, this, 12), ExecutorC703230RbS.b);
            try {
                taskCall.waitForCompletion();
            } catch (InterruptedException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c0s1eLIZLLL = (C0S1E) taskCall.getResult();
        } else {
            c0s1eLIZLLL = C719710S4w.LIZLLL(videoPublishEditModel, c719710S4w, 6);
        }
        C0S1H c0s1h = c0s1eLIZLLL.LJIJJ;
        if (c0s1h != null) {
            c0s1h.LJIJJLI(this.l.c);
        }
        C501980Jfd c501980JfdLIZIZ = C542530L9k.LIZIZ(this.k, this.j);
        int i = c501980JfdLIZIZ.LIZ;
        int i2 = c501980JfdLIZIZ.LIZIZ;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        BaseShortVideoContext baseShortVideoContextRi = new C0TEQ(this.j).LIZ().Ri();
        Intrinsics.checkNotNull(baseShortVideoContextRi, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        PublishStageImageSceneParams publishStageImageSceneParamsLJ = VideoQualityWatchDog.LJ((VideoPublishEditModel) baseShortVideoContextRi);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('*');
        sb.append(i2);
        publishStageImageSceneParamsLJ.setFileOutputResolution(StringBuilderCache.release(sb));
        C019Q.LIZ();
        final SynthetiseResult synthetiseResult = new SynthetiseResult();
        if (!TextUtils.isEmpty(this.j.getLocalTempPath())) {
            File file = new File(this.j.getLocalTempPath());
            File file2 = file.getParentFile();
            Intrinsics.checkNotNullParameter(file2, "file");
            FileUtils.LJIIZILJ(file2);
            file.getParentFile().mkdir();
        }
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setVideoRes(i, i2);
        builder.setResizeMode(1);
        builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_JPEG);
        final VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        vEVideoEncodeSettingsBuild.setImageCompileQuality(100.0f);
        C0S1H c0s1h2 = c0s1eLIZLLL.LJIJJ;
        final VideoPublishEditModel videoPublishEditModel2 = this.j;
        C715310Ruw.LIZLLL("compileSingleImage", c0s1h2, new Function1() { // from class: X.0TYh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final C0TYN c0tyn = this.a;
                final VideoPublishEditModel videoPublishEditModel3 = videoPublishEditModel2;
                VEVideoEncodeSettings vEVideoEncodeSettings = vEVideoEncodeSettingsBuild;
                final SynthetiseResult synthetiseResult2 = synthetiseResult;
                final C755690Tds c755690Tds = this;
                final C0S1E c0s1e = c0s1eLIZLLL;
                C712410RqG c712410RqG = (C712410RqG) obj;
                c0tyn.getClass();
                if (videoPublishEditModel3.isEnableOptimizedRatioMask()) {
                    new SingleImageOptimizedRatioTransformOperation(0.75f, null).LIZJ(c712410RqG.LIZ.LJIIIZ());
                    c712410RqG.LIZ.LIZJ();
                }
                c712410RqG.LIZIZ.LJIIJ().LJJLIIIJLJLI(videoPublishEditModel3.getLocalTempPath(), C1IBB.LJ(vEVideoEncodeSettings), new INLEListenerCompile() { // from class: X.0TYi
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                    public final void onCompileProgress(float f) {
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                    public final void onCompileDone() {
                        c0tyn.LJIIJJI(synthetiseResult2);
                        C719710S4w c719710S4w2 = c0tyn.l;
                        C755690Tds c755690Tds2 = c755690Tds;
                        c719710S4w2.getClass();
                        ((ArrayList) C719710S4w.g).remove(c755690Tds2);
                        if (videoPublishEditModel3.getSaveLocalModel().getStartDownloadTime() != null) {
                            videoPublishEditModel3.getSaveLocalModel().setCompileDuration(String.valueOf(System.currentTimeMillis() - videoPublishEditModel3.getSaveLocalModel().getStartDownloadTime().longValue()));
                        }
                        Task.callInBackground(new ACallableS405S0100000_18(c0s1e, 24));
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                    public final void onCompileError(int i3, int i4, float f, String str) {
                        C0S5E c0s5e = C0S5E.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("image template compile error : ");
                        sb2.append(i3);
                        sb2.append(" msg: ");
                        sb2.append(str);
                        c0s5e.LJ(StringBuilderCache.release(sb2));
                        c0tyn.LJIIJJI(synthetiseResult2);
                        C719710S4w c719710S4w2 = c0tyn.l;
                        C755690Tds c755690Tds2 = c755690Tds;
                        c719710S4w2.getClass();
                        ((ArrayList) C719710S4w.g).remove(c755690Tds2);
                        Task.callInBackground(new ACallableS405S0100000_18(c0s1e, 23));
                    }
                });
                return null;
            }
        });
    }
}
