package X;

import android.content.Context;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXTemplateData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.GeckoBinarySource;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeIsDSLCacheExperiment;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320981FmP implements InterfaceC2320781Fm5, InterfaceC2320891FmG {
    public final int LIZ;
    public Context LIZIZ;
    public final CopyOnWriteArrayList<C2320931FmK> LIZJ;
    public TransmitHandler LIZLLL;
    public volatile boolean LJ;

    public C2320981FmP() {
        int i;
        Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
        GeckoBinarySource geckoBinarySourceLIZ = C2320771Fm4.LIZ();
        geckoBinarySourceLIZ.getClass();
        ((ArrayList) geckoBinarySourceLIZ.LIZIZ).add(this);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv389", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "live_life_preload_dsl_count", 31744, 0) == 1) {
            i = 6;
        } else {
            i = 10;
        }
        this.LIZ = i;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    public final void LIZJ(final boolean z) {
        TransmitHandler transmitHandler;
        if (((Number) LiveLocalLifeIsDSLCacheExperiment.LIZ.getValue()).intValue() == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fillCachedViewPool should clear ");
            sb.append(z);
            ALog.i("DSLCachedViewInfo", StringBuilderCache.release(sb));
            if (this.LIZLLL == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("dsl_shelf_preload_handler_thread");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler2, "GoodsShelfCardPreloadManager$DSLCachedViewInfo_fillCachedViewPool_dslPreloadHandler");
                this.LIZLLL = transmitHandler2;
            }
            this.LJ = false;
            if (LiveLocalLifeDSLEngine.LIZIZ("live_life_shelf_item", null) && (transmitHandler = this.LIZLLL) != null) {
                transmitHandler.post(new Runnable() { // from class: X.1FmQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            this.LIZJ.clear();
                        }
                        C2320981FmP c2320981FmP = this;
                        int size = c2320981FmP.LIZ - c2320981FmP.LIZJ.size();
                        for (int i = 0; i < size; i++) {
                            try {
                                CopyOnWriteArrayList<C2320931FmK> copyOnWriteArrayList = this.LIZJ;
                                Context context = this.LIZIZ;
                                Intrinsics.checkNotNull(context);
                                C2320931FmK c2320931FmK = new C2320931FmK(context, LiveLocalLiveDSLSourceProvider.LIZJ());
                                GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject());
                                IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
                                if (iGXEngineTemplateEngine != null) {
                                    IGXTemplateEngine.DefaultImpls.bindData$default(iGXEngineTemplateEngine, c2320931FmK.b, gXTemplateData, null, false, null, 28, null);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cache added ");
                                sb2.append(c2320931FmK);
                                ALog.i("DSLCachedViewInfo", StringBuilderCache.release(sb2));
                                copyOnWriteArrayList.add(c2320931FmK);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.man.GoodsShelfCardPreloadManager$DSLCachedViewInfo$fillCachedViewPool$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("DSLCachedViewInfo", e);
                            }
                            if (this.LJ) {
                                ALog.i("DSLCachedViewInfo", "fillCachedViewPool clear during caching");
                                this.LIZJ.clear();
                                return;
                            }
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
        if (!Intrinsics.areEqual(templateId, LiveLocalLiveDSLSourceProvider.LIZ("live_life_shelf_item")) && !Intrinsics.areEqual(templateId, "card_container")) {
            return;
        }
        ALog.i("DSLCachedViewInfo", "DSLCachedView updated due to template update");
        this.LJ = true;
        this.LIZJ.clear();
        LIZJ(true);
    }

    @Override // X.InterfaceC2320781Fm5
    public final void LIZIZ(String templateId, String version, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (!Intrinsics.areEqual(templateId, LiveLocalLiveDSLSourceProvider.LIZ("live_life_shelf_item")) && !Intrinsics.areEqual(templateId, "card_container")) {
            return;
        }
        ALog.i("DSLCachedViewInfo", "DSLCachedView updated due to template update");
        this.LJ = true;
        this.LIZJ.clear();
        LIZJ(true);
    }
}
