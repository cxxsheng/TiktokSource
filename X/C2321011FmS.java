package X;

import android.content.Context;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXTemplateData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.dsl.GeckoBinarySource;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeDslCardPreloadExperiment;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321011FmS implements InterfaceC2320841FmB {
    public Context LIZ;
    public volatile C2320911FmI LIZIZ;
    public TransmitHandler LIZJ;
    public volatile boolean LIZLLL;

    public C2321011FmS() {
        Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
        GeckoBinarySource geckoBinarySourceLIZ = C2320831FmA.LIZ();
        geckoBinarySourceLIZ.getClass();
        ((ArrayList) geckoBinarySourceLIZ.LIZIZ).add(this);
    }

    public final void LIZJ(final boolean z) {
        TransmitHandler transmitHandler;
        if (((Number) LiveLocalLifeDslCardPreloadExperiment.LIZ.getValue()).intValue() == 2) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fillCachedViewPool should clear ");
            sb.append(z);
            interfaceC1912620zlJLJ.i("DSLCardCachedViewInfo", StringBuilderCache.release(sb));
            if (this.LIZJ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("dsl_card_preload_handler_thread");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler2, "ExpoundCardPreloadManager$DSLCardCachedViewInfo_fillCachedViewPool_dslPreloadHandler");
                this.LIZJ = transmitHandler2;
            }
            this.LIZLLL = false;
            if (LiveLocalLifeDSLEngine.LIZIZ("live_life_expound_card", null) && (transmitHandler = this.LIZJ) != null) {
                transmitHandler.post(new Runnable() { // from class: X.1FmR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            this.LIZIZ = null;
                        }
                        try {
                            C2321011FmS c2321011FmS = this;
                            Context context = this.LIZ;
                            Intrinsics.checkNotNull(context);
                            C2320911FmI c2320911FmI = new C2320911FmI(context, C1FAI.LIZJ());
                            GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject());
                            IGXTemplateEngine iGXTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
                            if (iGXTemplateEngine != null) {
                                IGXTemplateEngine.DefaultImpls.bindData$default(iGXTemplateEngine, c2320911FmI.b, gXTemplateData, null, false, null, 28, null);
                            }
                            InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cache added ");
                            sb2.append(c2320911FmI);
                            interfaceC1912620zlJLJ2.i("DSLCardCachedViewInfo", StringBuilderCache.release(sb2));
                            c2321011FmS.LIZIZ = c2320911FmI;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.l.car.man.ExpoundCardPreloadManager$DSLCardCachedViewInfo$fillCachedViewPool$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            LiveLifeSaaSUtil.LJ().e("DSLCardCachedViewInfo", e);
                        }
                        if (this.LIZLLL) {
                            LiveLifeSaaSUtil.LJ().i("DSLCardCachedViewInfo", "fillCachedViewPool clear during caching");
                            this.LIZIZ = null;
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC2320841FmB
    public final void LIZ(String templateId, String version, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (!Intrinsics.areEqual(templateId, C1FAI.LIZ("live_life_expound_card"))) {
            return;
        }
        LiveLifeSaaSUtil.LJ().i("DSLCardCachedViewInfo", "DSLCachedView updated due to template update");
        this.LIZLLL = true;
        this.LIZIZ = null;
        LIZJ(true);
    }

    @Override // X.InterfaceC2320841FmB
    public final void LIZIZ(String templateId, String version, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (!Intrinsics.areEqual(templateId, C1FAI.LIZ("live_life_expound_card"))) {
            return;
        }
        LiveLifeSaaSUtil.LJ().i("DSLCardCachedViewInfo", "DSLCachedView updated due to template update");
        this.LIZLLL = true;
        this.LIZIZ = null;
        LIZJ(true);
    }
}
