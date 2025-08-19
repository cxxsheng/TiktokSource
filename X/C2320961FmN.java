package X;

import android.content.Context;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXTemplateData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.dsl.GXFastPreviewSource;
import com.bytedance.locallife.live.dsl.GeckoBinarySource;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeIsDSLCacheExperiment;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320961FmN implements InterfaceC2320841FmB {
    public final int LIZ;
    public Context LIZIZ;
    public final CopyOnWriteArrayList<C2320921FmJ> LIZJ;
    public TransmitHandler LIZLLL;
    public volatile boolean LJ;

    public C2320961FmN() {
        int i;
        Integer num;
        Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
        GeckoBinarySource geckoBinarySourceLIZ = C2320831FmA.LIZ();
        geckoBinarySourceLIZ.getClass();
        ((ArrayList) geckoBinarySourceLIZ.LIZIZ).add(this);
        if (LiveLifeSaaSUtil.LJIIIIZZ()) {
            Lazy<GXFastPreviewSource> lazy2 = GXFastPreviewSource.LJ;
            GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
            gXFastPreviewSourceLIZ.getClass();
            ((ArrayList) gXFastPreviewSourceLIZ.LIZJ).add(this);
        }
        try {
            num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_life_preload_dsl_count");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv389", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (num != null) {
            if (num.intValue() == 1) {
                i = 6;
                this.LIZ = i;
                this.LIZJ = new CopyOnWriteArrayList<>();
            }
        }
        i = 10;
        this.LIZ = i;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    public final void LIZJ(final boolean z) {
        TransmitHandler transmitHandler;
        if (((Number) LiveLocalLifeIsDSLCacheExperiment.LIZ.getValue()).intValue() == 2) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fillCachedViewPool should clear ");
            sb.append(z);
            interfaceC1912620zlJLJ.i("DSLCachedViewInfo", StringBuilderCache.release(sb));
            if (this.LIZLLL == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("dsl_shelf_preload_handler_thread");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler2, "GoodsShelfCardPreloadManager$DSLCachedViewInfo_fillCachedViewPool_dslPreloadHandler");
                this.LIZLLL = transmitHandler2;
            }
            this.LJ = false;
            if (LiveLocalLifeDSLEngine.LIZIZ("live_life_shelf_item", null) && (transmitHandler = this.LIZLLL) != null) {
                transmitHandler.post(new Runnable() { // from class: X.1FmO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            this.LIZJ.clear();
                        }
                        C2320961FmN c2320961FmN = this;
                        int size = c2320961FmN.LIZ - c2320961FmN.LIZJ.size();
                        for (int i = 0; i < size; i++) {
                            try {
                                CopyOnWriteArrayList<C2320921FmJ> copyOnWriteArrayList = this.LIZJ;
                                Context context = this.LIZIZ;
                                Intrinsics.checkNotNull(context);
                                C2320921FmJ c2320921FmJ = new C2320921FmJ(context, C1FAI.LIZJ());
                                GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject());
                                IGXTemplateEngine iGXTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
                                if (iGXTemplateEngine != null) {
                                    IGXTemplateEngine.DefaultImpls.bindData$default(iGXTemplateEngine, c2320921FmJ.b, gXTemplateData, null, false, null, 28, null);
                                }
                                InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cache added ");
                                sb2.append(c2320921FmJ);
                                interfaceC1912620zlJLJ2.i("DSLCachedViewInfo", StringBuilderCache.release(sb2));
                                copyOnWriteArrayList.add(c2320921FmJ);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.man.GoodsShelfCardPreloadManager$DSLCachedViewInfo$fillCachedViewPool$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                LiveLifeSaaSUtil.LJ().e("DSLCachedViewInfo", e);
                            }
                            if (this.LJ) {
                                LiveLifeSaaSUtil.LJ().i("DSLCachedViewInfo", "fillCachedViewPool clear during caching");
                                this.LIZJ.clear();
                                return;
                            }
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
        if (!Intrinsics.areEqual(templateId, C1FAI.LIZ("live_life_shelf_item")) && !Intrinsics.areEqual(templateId, "card_container")) {
            return;
        }
        LiveLifeSaaSUtil.LJ().i("DSLCachedViewInfo", "DSLCachedView updated due to template update");
        this.LJ = true;
        this.LIZJ.clear();
        LIZJ(true);
    }

    @Override // X.InterfaceC2320841FmB
    public final void LIZIZ(String templateId, String version, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (!Intrinsics.areEqual(templateId, C1FAI.LIZ("live_life_shelf_item")) && !Intrinsics.areEqual(templateId, "card_container")) {
            return;
        }
        LiveLifeSaaSUtil.LJ().i("DSLCachedViewInfo", "DSLCachedView updated due to template update");
        this.LJ = true;
        this.LIZJ.clear();
        LIZJ(true);
    }
}
