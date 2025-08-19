package X;

import android.graphics.Bitmap;
import android.util.TypedValue;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.property.RecordAlbumIconLoadOpti;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraPreloadTask;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EnableRecordVBoost;
import com.ss.android.ugc.aweme.shortvideo.util.performance.RecordFirstFrameBoostAB;
import com.ss.android.ugc.aweme.shortvideo.util.performance.RecordFirstFrameBoostConfig;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0Rad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702720Rad {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ() {
        if (EnableRecordVBoost.LIZ()) {
            CameraVBoost.LIZ();
        }
        RecordFirstFrameBoostConfig recordFirstFrameBoostConfig = (RecordFirstFrameBoostConfig) RecordFirstFrameBoostAB.LIZIZ.getValue();
        if (recordFirstFrameBoostConfig.getCpuBoostDurMs() > 0) {
            InterfaceC702730Rae interfaceC702730Rae = C2317371Fga.LJJII;
            int cpuBoostDurMs = recordFirstFrameBoostConfig.getCpuBoostDurMs();
            interfaceC702730Rae.getClass();
            JatoXL.tryCpuBoost(cpuBoostDurMs);
        }
        if (recordFirstFrameBoostConfig.getGpuBoostDurMs() > 0) {
            InterfaceC702730Rae interfaceC702730Rae2 = C2317371Fga.LJJII;
            int gpuBoostDurMs = recordFirstFrameBoostConfig.getGpuBoostDurMs();
            interfaceC702730Rae2.getClass();
            JatoXL.tryGpuBoost(gpuBoostDurMs);
        }
        C2317371Fga.LJJII.getClass();
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).release();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_leave_downgrade", 1);
            C1261570ipE.LJFF(C1282220jMX.LJJJJJL, System.currentTimeMillis(), jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs9", "relplaman", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (recordFirstFrameBoostConfig.getEnableBlockGC()) {
            C2317371Fga.LJJII.getClass();
            JatoXL.startBlockGc("TOOLS_NEW_RECORD");
        }
        if (recordFirstFrameBoostConfig.getJitBlockDurMs() > 0) {
            InterfaceC702730Rae interfaceC702730Rae3 = C2317371Fga.LJJII;
            int jitBlockDurMs = recordFirstFrameBoostConfig.getJitBlockDurMs();
            interfaceC702730Rae3.getClass();
            C1275840jCF.LIZ(jitBlockDurMs);
        }
        CameraPreloadTask.LIZ(false, 0, false, false, true);
        new AbstractC702740Raf() { // from class: X.0Qdg
            @Override // X.AbstractC702740Raf
            public final int LIZ() {
                return 1;
            }

            @Override // X.AbstractC702740Raf
            public final void LIZIZ(int i) {
                if (!RecordAlbumIconLoadOpti.LIZJ) {
                    return;
                }
                Task.callInBackground(new Callable() { // from class: X.0Qde
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String cachedIconPath = UploadButton.getCachedIconPath();
                        if (cachedIconPath != null) {
                            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(cachedIconPath));
                            float f = 50;
                            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                            ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
                            imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
                            Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }.LIZIZ(1);
        new EffectIconPrefetchTask().LIZIZ(1);
    }
}
