package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758710Tik {
    public static final int LJFF(String outputAudio, String inputAudio) {
        Intrinsics.checkNotNullParameter(outputAudio, "outputAudio");
        Intrinsics.checkNotNullParameter(inputAudio, "inputAudio");
        if (!FileExtKt.LIZIZ(inputAudio)) {
            return -10000;
        }
        File parentFile = new File(outputAudio).getParentFile();
        Intrinsics.checkNotNullExpressionValue(parentFile, "getParentFile(...)");
        FileExtKt.LIZLLL(parentFile);
        return VEUtils.transCodeAudio(inputAudio, outputAudio, 2, 128000);
    }

    public static final String LIZJ(int i, String dir, boolean z) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FileExtKt.LIZ(dir));
            sb.append(i + 1);
            sb.append("_frag_v");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FileExtKt.LIZ(dir));
        sb2.append(i + 1);
        sb2.append("_frag_a");
        return StringBuilderCache.release(sb2);
    }

    public static final int LJ(String videoPath, String audioPath, String savePath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        if (!FileExtKt.LIZIZ(videoPath) || !FileExtKt.LIZIZ(audioPath)) {
            return -10000;
        }
        File file = new File(savePath);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        File parentFile = file.getParentFile();
        Intrinsics.checkNotNullExpressionValue(parentFile, "getParentFile(...)");
        FileExtKt.LIZLLL(parentFile);
        return VEUtils.mux(videoPath, audioPath, savePath);
    }

    public static final int LIZ(String inputFile, String outputVideo, String outputAudio) {
        Intrinsics.checkNotNullParameter(inputFile, "inputFile");
        Intrinsics.checkNotNullParameter(outputVideo, "outputVideo");
        Intrinsics.checkNotNullParameter(outputAudio, "outputAudio");
        if (!FileExtKt.LIZIZ(inputFile)) {
            return -10000;
        }
        File parentFile = new File(outputVideo).getParentFile();
        Intrinsics.checkNotNullExpressionValue(parentFile, "getParentFile(...)");
        FileExtKt.LIZLLL(parentFile);
        File parentFile2 = new File(outputAudio).getParentFile();
        Intrinsics.checkNotNullExpressionValue(parentFile2, "getParentFile(...)");
        FileExtKt.LIZLLL(parentFile2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ffmpeg -i ");
        sb.append(inputFile);
        sb.append(" -vcodec copy -an ");
        sb.append(outputVideo);
        sb.append(" -acodec aac -vn ");
        sb.append(outputAudio);
        return VEUtils.execFFmpegCommand(StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(long r6, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$1
            if (r0 == 0) goto L21
            r4 = r9
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$1 r4 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L27
            goto L40
        L21:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$1 r4 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$1
            r4.<init>(r9)
            goto L12
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$2 r0 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$2     // Catch: java.lang.Exception -> L46
            r0.<init>(r8, r5)     // Catch: java.lang.Exception -> L46
            r4.label = r1     // Catch: java.lang.Exception -> L46
            java.lang.Object r3 = kotlinx.coroutines.TimeoutKt.withTimeout(r6, r0, r4)     // Catch: java.lang.Exception -> L46
            if (r3 != r2) goto L43
            return r2
        L40:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L46
        L43:
            com.ss.android.vesdk.VEUtils$VEAudioFileInfo r3 = (com.ss.android.vesdk.VEUtils.VEAudioFileInfo) r3     // Catch: java.lang.Exception -> L46
            return r3
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.nl.veu"
            java.lang.String r2 = "gaufii"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0lyb r0 = X.C765970TuS.LIZJ()
            r0.LIZ(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C758710Tik.LIZIZ(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZLLL(long r6, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$1
            if (r0 == 0) goto L21
            r4 = r9
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$1 r4 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L27
            goto L40
        L21:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$1 r4 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$1
            r4.<init>(r9)
            goto L12
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$2 r0 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$2     // Catch: java.lang.Exception -> L46
            r0.<init>(r8, r5)     // Catch: java.lang.Exception -> L46
            r4.label = r1     // Catch: java.lang.Exception -> L46
            java.lang.Object r3 = kotlinx.coroutines.TimeoutKt.withTimeout(r6, r0, r4)     // Catch: java.lang.Exception -> L46
            if (r3 != r2) goto L43
            return r2
        L40:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L46
        L43:
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r3 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r3     // Catch: java.lang.Exception -> L46
            return r3
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.nl.veu"
            java.lang.String r2 = "gvifii"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0lyb r0 = X.C765970TuS.LIZJ()
            r0.LIZ(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C758710Tik.LIZLLL(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
