package X;

import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.JatoXLConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.thread.SearchAiJatoTrigger;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperimentConfig;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0hXH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212000hXH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        long j;
        if (((Number) JatoSearchAIExperimentConfig.LIZJ.getValue()).longValue() == -1) {
            j = PageSessionHandleDelay.DEFAULT;
        } else {
            j = C1170810gSq.LIZJ;
        }
        LIZ(new int[]{2, 8, 1, 16}, j, SearchAiJatoTrigger.ON_REQUEST_QUERY);
    }

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SearchAiJatoXLUtils_<clinit>_handler");
        if (((Number) JatoSearchAIExperiment.LIZ.getValue()).intValue() != 0) {
            JatoXLConfig.Builder builder = new JatoXLConfig.Builder();
            builder.setContext(ApplicationHolder.getApplication());
            builder.setIsCpusetEnabled(true);
            builder.setUseJitBlock(true);
            builder.setIsDebug(SearchTool.LJIIJJI());
            builder.setExecutor(ThreadPoolHelper.getIOExecutor());
            builder.setMonitor(new JatoListener() { // from class: X.0hXJ
                @Override // com.bytedance.common.jato.JatoListener
                public final void onDebugInfo(String str) {
                }

                @Override // com.bytedance.common.jato.JatoListener
                public final void onErrorInfo(String str, Throwable th) {
                }
            });
            JatoXL.init(builder.build());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int[] r7, long r8, com.ss.android.ugc.aweme.search.ai.commonbiz.sse.thread.SearchAiJatoTrigger r10) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r4 = 1
            if (r0 != 0) goto L10
            return
        L10:
            int r3 = r7.length
            r2 = 0
        L12:
            if (r2 >= r3) goto L70
            r5 = r7[r2]
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & r5
            if (r0 != r5) goto L57
            r6 = 2
            if (r5 == r6) goto L68
            X.0hXI r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperimentConfig.LIZ
            java.lang.String r0 = "way"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperimentConfig.LIZIZ
            java.lang.String r0 = "ALL"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = r10.name()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L44
            return
        L44:
            if (r5 == r4) goto L6c
            if (r5 == r6) goto L68
            r0 = 8
            if (r5 == r0) goto L64
            r0 = 16
            if (r5 == r0) goto L5a
            r0 = 32
            if (r5 != r0) goto L57
            com.bytedance.common.jato.JatoXL.tryGpuBoost(r8)
        L57:
            int r2 = r2 + 1
            goto L12
        L5a:
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            r0 = -20
            com.bytedance.common.jato.JatoXL.boostRenderThread(r1, r0)
            goto L57
        L64:
            com.bytedance.common.jato.JatoXL.requestBlockGc(r8)
            goto L57
        L68:
            com.bytedance.common.jato.JatoXL.tryCpuBoost(r8)
            goto L57
        L6c:
            com.bytedance.common.jato.JatoXL.bindBigCore()
            goto L57
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1212000hXH.LIZ(int[], long, com.ss.android.ugc.aweme.search.ai.commonbiz.sse.thread.SearchAiJatoTrigger):void");
    }
}
