package X;

import android.content.Context;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXTemplateData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.GeckoBinarySource;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeDslCardPreloadExperiment;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321021FmT implements InterfaceC2320781Fm5, InterfaceC2320891FmG {
    public Context LIZ;
    public volatile C2320901FmH LIZIZ;
    public TransmitHandler LIZJ;
    public volatile boolean LIZLLL;

    public C2321021FmT() {
        Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
        GeckoBinarySource geckoBinarySourceLIZ = C2320771Fm4.LIZ();
        geckoBinarySourceLIZ.getClass();
        ((ArrayList) geckoBinarySourceLIZ.LIZIZ).add(this);
    }

    public final void LIZJ(final boolean z) {
        TransmitHandler transmitHandler;
        if (((Number) LiveLocalLifeDslCardPreloadExperiment.LIZ.getValue()).intValue() == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fillCachedViewPool should clear ");
            sb.append(z);
            ALog.i("DSLCardCachedViewInfo", StringBuilderCache.release(sb));
            if (this.LIZJ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("dsl_card_preload_handler_thread");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler2, "ExpoundCardPreloadManager$DSLCardCachedViewInfo_fillCachedViewPool_dslPreloadHandler");
                this.LIZJ = transmitHandler2;
            }
            this.LIZLLL = false;
            if (LiveLocalLifeDSLEngine.LIZIZ("live_life_expound_card", null) && (transmitHandler = this.LIZJ) != null) {
                transmitHandler.post(new Runnable() { // from class: X.1FmU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            this.LIZIZ = null;
                        }
                        try {
                            C2321021FmT c2321021FmT = this;
                            Context context = this.LIZ;
                            Intrinsics.checkNotNull(context);
                            C2320901FmH c2320901FmH = new C2320901FmH(context, LiveLocalLiveDSLSourceProvider.LIZJ());
                            GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject());
                            IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
                            if (iGXEngineTemplateEngine != null) {
                                IGXTemplateEngine.DefaultImpls.bindData$default(iGXEngineTemplateEngine, c2320901FmH.b, gXTemplateData, null, false, null, 28, null);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cache added ");
                            sb2.append(c2320901FmH);
                            ALog.i("DSLCardCachedViewInfo", StringBuilderCache.release(sb2));
                            c2321021FmT.LIZIZ = c2320901FmH;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.man.ExpoundCardPreloadManager$DSLCardCachedViewInfo$fillCachedViewPool$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("DSLCardCachedViewInfo", e);
                        }
                        if (this.LIZLLL) {
                            ALog.i("DSLCardCachedViewInfo", "fillCachedViewPool clear during caching");
                            this.LIZIZ = null;
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC2320781Fm5
    public final void LIZ(String templateId, String version, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (!Intrinsics.areEqual(templateId, LiveLocalLiveDSLSourceProvider.LIZ("live_life_expound_card"))) {
            return;
        }
        ALog.i("DSLCardCachedViewInfo", "DSLCachedView updated due to template update");
        this.LIZLLL = true;
        this.LIZIZ = null;
        LIZJ(true);
    }

    @Override // X.InterfaceC2320781Fm5
    public final void LIZIZ(String templateId, String version, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (!Intrinsics.areEqual(templateId, LiveLocalLiveDSLSourceProvider.LIZ("live_life_expound_card"))) {
            return;
        }
        ALog.i("DSLCardCachedViewInfo", "DSLCachedView updated due to template update");
        this.LIZLLL = true;
        this.LIZIZ = null;
        LIZJ(true);
    }
}
