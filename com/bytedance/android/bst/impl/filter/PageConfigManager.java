package com.bytedance.android.bst.impl.filter;

import X.AbstractC2304601F2p;
import X.C1F2O;
import X.C2219781BnZ;
import X.C2304421F1x;
import X.C2304451F2a;
import android.app.Activity;
import android.app.Application;
import android.os.IBinder;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import com.bytedance.android.bst.impl.pipeline.SampleMachine;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PageConfigManager {
    public final Map<Activity, PageConfig> LIZ = new LinkedHashMap();
    public final Gson LIZIZ = new Gson();
    public final PipelineManager LIZJ;

    public final void LIZIZ() {
        this.LIZJ.LJI = this;
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 == null) {
            ExtKt.LIZJ("PageConfigManager", AFLambdaS348S0000000_50.get$arr$(42));
            return;
        }
        C1F2O c1f2o = new C1F2O(null);
        app2.registerActivityLifecycleCallbacks(c1f2o.LIZJ);
        c1f2o.LIZIZ(new ALambdaS923S0100000_39(this, 1));
    }

    public PageConfigManager(PipelineManager pipelineManager) {
        this.LIZJ = pipelineManager;
    }

    public final PageConfig LIZ(Activity activity) {
        PageConfig pageConfig = (PageConfig) ((LinkedHashMap) this.LIZ).get(activity);
        if (pageConfig == null) {
            return new PageConfig();
        }
        return pageConfig;
    }

    public final void LIZJ(Activity activity, PageConfig pageConfig) {
        if (!activity.isFinishing()) {
            this.LIZ.put(activity, pageConfig);
            PipelineManager pipelineManager = this.LIZJ;
            pipelineManager.getClass();
            ArrayList arrayList = new ArrayList();
            Pipeline pipeline = pipelineManager.LIZIZ.get(activity);
            if (pipeline != null) {
                arrayList.add(pipeline);
            }
            HashMap<IBinder, Pipeline> map = pipelineManager.LIZLLL.get(activity);
            if (map != null) {
                Collection<Pipeline> collectionValues = map.values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "it.values");
                arrayList.addAll(collectionValues);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pipeline pipeline2 = (Pipeline) it.next();
                if (!Intrinsics.areEqual(pipeline2.LJIIJJI, pageConfig)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPageConfigUpdate ");
                    sb.append(pageConfig);
                    ExtKt.bstLog("Pipeline", StringBuilderCache.release(sb));
                    PageConfig pageConfig2 = pipeline2.LJIIJJI;
                    pipeline2.LJIIJJI = pageConfig;
                    if (pageConfig2.getUseHighFrequencyDrawEvent() != pageConfig.getUseHighFrequencyDrawEvent()) {
                        ExtKt.bstLog("Pipeline", "restart sample machine");
                        C2304451F2a c2304451F2a = pipeline2.LIZLLL;
                        if (c2304451F2a != null && c2304451F2a.LIZ) {
                            c2304451F2a.LIZ = false;
                            Iterator<AbstractC2304601F2p> it2 = c2304451F2a.LIZIZ.iterator();
                            while (it2.hasNext()) {
                                it2.next().LIZJ();
                            }
                            c2304451F2a.LIZIZ.clear();
                            c2304451F2a.LIZ();
                            c2304451F2a.LIZIZ();
                        }
                        SampleMachine sampleMachine = pipeline2.LJ;
                        if (sampleMachine != null && sampleMachine.LIZ) {
                            sampleMachine.LIZIZ("stop loop");
                            sampleMachine.LIZ = false;
                            sampleMachine.LJIIIIZZ = false;
                            sampleMachine.LJII.LIZ = true;
                            C2219781BnZ c2219781BnZ = sampleMachine.LIZJ;
                            if (c2219781BnZ != null) {
                                c2219781BnZ.cancel();
                            }
                            sampleMachine.LIZIZ.clear();
                            if (!sampleMachine.LIZ) {
                                sampleMachine.LIZIZ("start loop");
                                sampleMachine.LJII.getClass();
                                C2304421F1x.LIZ();
                                sampleMachine.LIZ = true;
                                sampleMachine.LIZLLL();
                                sampleMachine.LIZLLL = System.currentTimeMillis();
                            }
                        }
                    }
                }
            }
        }
    }
}
