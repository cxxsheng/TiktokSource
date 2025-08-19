package X;

import Y.ACallableS113S0200000_18;
import android.os.Looper;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile.OptimizedRatioTransformOperation;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.settings.VideoInvisibleWatermarkSettings;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYD, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYD extends C755690Tds<SynthetiseResult> {
    public final /* synthetic */ VideoPublishEditModel j;
    public final /* synthetic */ VEWatermarkParam k;
    public final /* synthetic */ String l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C567980M9h f2285m;
    public final /* synthetic */ VideoInvisibleWatermarkSettings n = null;
    public final /* synthetic */ C719710S4w o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v82, types: [X.0TYg] */
    public C0TYD(C719710S4w c719710S4w, VideoPublishEditModel videoPublishEditModel, VEWatermarkParam vEWatermarkParam, String str, C567980M9h c567980M9h) {
        final C0S1E c0s1eLIZLLL;
        super(0);
        this.o = c719710S4w;
        this.j = videoPublishEditModel;
        this.k = vEWatermarkParam;
        this.l = str;
        this.f2285m = c567980M9h;
        if (videoPublishEditModel.getSaveLocalModel().getStartDownloadTime() == null || videoPublishEditModel.getSaveLocalModel().getStartDownloadTime().longValue() == -1) {
            videoPublishEditModel.getSaveLocalModel().setStartDownloadTime(Long.valueOf(System.currentTimeMillis()));
        }
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            Task taskCall = Task.call(new ACallableS113S0200000_18(videoPublishEditModel, this, 13), ExecutorC703230RbS.b);
            try {
                taskCall.waitForCompletion();
            } catch (InterruptedException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c0s1eLIZLLL = (C0S1E) taskCall.getResult();
        } else {
            c0s1eLIZLLL = C719710S4w.LIZLLL(videoPublishEditModel, c719710S4w, 1);
        }
        final SynthetiseResult synthetiseResult = new SynthetiseResult();
        VideoPublishEditModel videoPublishEditModel2 = this.j;
        synthetiseResult.draftHardEncode = videoPublishEditModel2.mHardEncode;
        synthetiseResult.outputFile = videoPublishEditModel2.getOutputFile();
        synthetiseResult.needRecode = C719710S4w.LJIIIZ(new C0TEQ(this.j).LIZ()) != 0;
        synthetiseResult.flags |= 1;
        synthetiseResult.isEnableFpsSet = C0TRK.LIZ();
        synthetiseResult.editPreviewInfo = this.j.getPreviewInfo();
        synthetiseResult.videoWidth = this.j.videoWidth();
        synthetiseResult.videoHeight = this.j.videoHeight();
        VideoPublishEditModel videoPublishEditModel3 = this.j;
        synthetiseResult.texts = videoPublishEditModel3.texts;
        synthetiseResult.setTabName(VideoPublishEditModelExtKt.LJJJLZIJ(videoPublishEditModel3));
        synthetiseResult.isFastImport = this.j.getEditImportModel().isFastImportForLog();
        synthetiseResult.fastImportResolution = this.j.getEditImportModel().getFastImportResolution();
        synthetiseResult.segmentCount = this.j.segmentCounts();
        synthetiseResult.hasSubtitle = this.j.hasSubtitle();
        if (this.j.isFastImport()) {
            C1ANI.LIZ(c0s1eLIZLLL.LJIJJ, this.j.getPreviewInfo().getVideoList());
        }
        C0TMS.LJIJ(c0s1eLIZLLL.LJIJJ, this.j.getMainBusinessContext());
        if (C0TXV.LIZ()) {
            c0s1eLIZLLL.LJIJJ.LJLI();
        }
        c0s1eLIZLLL.LJIJJ.LJJJIL("com.apple.quicktime.artwork", UploadInfoHelper.LJ(new C0TEQ(this.j).LIZ()));
        c0s1eLIZLLL.LJIJJ.LJIJJLI(this.o.c);
        C719710S4w c719710S4w2 = this.o;
        if (c719710S4w2.d == null) {
            c719710S4w2.d = new VECommonCallback() { // from class: X.0TYg
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str2) {
                    C0TYD c0tyd = this.LIZ;
                    SynthetiseResult synthetiseResult2 = synthetiseResult;
                    C0S1E c0s1e = c0s1eLIZLLL;
                    c0tyd.getClass();
                    SynthetiseResult synthetiseResultM968clone = synthetiseResult2.m968clone();
                    synthetiseResultM968clone.ret = Math.round(f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VECompiler failed. type = ");
                    sb.append(i);
                    sb.append(" ext = ");
                    sb.append(i2);
                    sb.append(" f = ");
                    sb.append(f);
                    sb.append(" msg = ");
                    sb.append(str2);
                    if (c0tyd.LJIIL(new SynthetiseException(StringBuilderCache.release(sb), synthetiseResultM968clone))) {
                        if (i2 == -214) {
                            C704590Rde.LIZ = true;
                        }
                        c0s1e.LJIJJ.destroy();
                    }
                }
            };
        }
        c0s1eLIZLLL.LJIJJ.LL(c719710S4w2.d);
        C719710S4w c719710S4w3 = this.o;
        if (c719710S4w3.e == null) {
            c719710S4w3.e = new C752770TYa(this, synthetiseResult, c0s1eLIZLLL);
        }
        c0s1eLIZLLL.LJIJJ.LJJJI(this.o.e);
        C567980M9h c567980M9h2 = this.f2285m;
        final VEWatermarkParam vEWatermarkParam2 = this.k;
        c567980M9h2.LIZJ(new InterfaceC567990M9i() { // from class: X.0TYE
            @Override // X.InterfaceC567990M9i
            public final void onCancel() {
                C0TYD c0tyd = this.LIZ;
                SynthetiseResult synthetiseResult2 = synthetiseResult;
                C0S1E c0s1e = c0s1eLIZLLL;
                VEWatermarkParam vEWatermarkParam3 = vEWatermarkParam2;
                c0tyd.getClass();
                SynthetiseResult synthetiseResultM968clone = synthetiseResult2.m968clone();
                synthetiseResultM968clone.ret = -66666;
                if (c0tyd.LJIIL(new SynthetiseException("VECompiler canceled.", synthetiseResultM968clone))) {
                    c0s1e.LJIJJ.destroy();
                }
                if (synthetiseResult2.outputFile != null) {
                    File file = new File(synthetiseResult2.outputFile);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    if (vEWatermarkParam3 != null) {
                        File file2 = new File(vEWatermarkParam3.extFile);
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                }
            }
        });
        try {
            VideoPublishEditModel source = this.j;
            VEWatermarkParam vEWatermarkParam3 = this.k;
            C0S1H vEEditor = c0s1eLIZLLL.LJIJJ;
            VideoInvisibleWatermarkSettings videoInvisibleWatermarkSettings = this.n;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(vEEditor, "vEEditor");
            VEVideoEncodeSettings vEVideoEncodeSettingsLIZLLL = SynthesisSettingsResolverKt.LIZLLL(source, synthetiseResult, vEWatermarkParam3, vEEditor, "", videoInvisibleWatermarkSettings, false, false);
            C0TYT.LIZ(c0s1eLIZLLL.LJIJJ, vEVideoEncodeSettingsLIZLLL, this.k);
            c0s1eLIZLLL.LJIJJ.LJJJIL("te_is_fast_import", String.valueOf(this.j.getEditImportModel().isFastImportForLog() ? 1 : 0));
            if (this.j.isMultiVideoEdit() && !TextUtils.isEmpty(this.j.multiEditVideoRecordData.videoMetaData)) {
                c0s1eLIZLLL.LJIJJ.LJJJIL(MiPushMessage.KEY_DESC, this.j.multiEditVideoRecordData.videoMetaData);
            }
            if (C0TXV.LIZ()) {
                c0s1eLIZLLL.LJIJJ.LJLI();
            }
            if (this.j.isEnableOptimizedRatioMask() && (c0s1eLIZLLL instanceof C718650S0u)) {
                C1114490f00 c1114490f00 = (C1114490f00) ((C718650S0u) c0s1eLIZLLL).LJIJJ;
                new OptimizedRatioTransformOperation(0.75f).LIZJ(c1114490f00.LLJJIII());
                c1114490f00.LJLJI();
            }
            if (!TextUtils.isEmpty(this.l)) {
                c0s1eLIZLLL.LJIJJ.LJJLIIJ(this.l, vEVideoEncodeSettingsLIZLLL);
            } else {
                c0s1eLIZLLL.LJIJJ.LJJLIIJ(this.j.getOutputFile(), vEVideoEncodeSettingsLIZLLL);
            }
        } catch (Throwable th) {
            LJIIL(th);
        }
    }
}
