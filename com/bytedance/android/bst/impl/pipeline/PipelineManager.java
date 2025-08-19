package com.bytedance.android.bst.impl.pipeline;

import X.C1F2O;
import X.C1F2S;
import X.C1F2T;
import X.C1F2X;
import X.C2304421F1x;
import X.C2304451F2a;
import X.C2304671F2w;
import X.C2304681F2x;
import X.ViewOnAttachStateChangeListenerC2304471F2c;
import android.app.Activity;
import android.app.Application;
import android.os.IBinder;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.filter.PageConfigManager;
import com.bytedance.android.bst.impl.filter.PageFilter;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS60S0001000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PipelineManager {
    public PageConfigManager LJI;
    public final /* synthetic */ C1F2S LJIIIIZZ = new C1F2S();
    public final AppLogEmitter LIZ = new AppLogEmitter();
    public final HashMap<Activity, Pipeline> LIZIZ = new HashMap<>();
    public final HashMap<Activity, C1F2T> LIZJ = new HashMap<>();
    public final HashMap<Activity, HashMap<IBinder, Pipeline>> LIZLLL = new HashMap<>();
    public final HashMap<Activity, ArrayList<PipelineSeed>> LJ = new HashMap<>();
    public final C2304681F2x LJFF = new C2304681F2x(this);
    public final ArrayList<Pipeline> LJII = new ArrayList<>();

    public final void LIZ(C2304671F2w c2304671F2w) {
        this.LJIIIIZZ.LIZ(c2304671F2w);
    }

    public final void LJI() {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 == null) {
            ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(60));
        } else {
            C1F2O c1f2o = new C1F2O(PageFilter.LIZJ);
            app2.registerActivityLifecycleCallbacks(c1f2o.LIZJ);
            c1f2o.LIZ(new ALambdaS934S0100000_50(this, 11));
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 12);
            HashMap<String, ArrayList<Function1<Activity, Unit>>> map = c1f2o.LIZ;
            ArrayList<Function1<Activity, Unit>> arrayList = map.get("onActivityStarted");
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put("onActivityStarted", arrayList);
            }
            arrayList.add(aLambdaS934S0100000_50);
            ALambdaS934S0100000_50 aLambdaS934S0100000_502 = new ALambdaS934S0100000_50(this, 13);
            HashMap<String, ArrayList<Function1<Activity, Unit>>> map2 = c1f2o.LIZ;
            ArrayList<Function1<Activity, Unit>> arrayList2 = map2.get("onActivityStopped");
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                map2.put("onActivityStopped", arrayList2);
            }
            arrayList2.add(aLambdaS934S0100000_502);
            c1f2o.LIZIZ(new ALambdaS934S0100000_50(this, 14));
        }
        C2304681F2x c2304681F2x = this.LJFF;
        c2304681F2x.LIZ.LIZ(new CacheCleaner$startClean$1(c2304681F2x));
    }

    public final void LJIIIZ(C2304671F2w c2304671F2w) {
        this.LJIIIIZZ.LIZ.remove(c2304671F2w);
    }

    public final void LJ(List<? extends View> list) {
        for (final View view : list) {
            final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(view, 10);
            if (ViewCompat.isAttachedToWindow(view)) {
                Pipeline pipelineLJFF = LJFF(view);
                if (pipelineLJFF != null) {
                    aLambdaS934S0100000_50.invoke(pipelineLJFF);
                } else {
                    LIZ(new C2304671F2w() { // from class: X.1F2R
                        @Override // X.C2304671F2w
                        public final void LIZIZ(Pipeline pipeline) {
                            if (view.getWindowToken() != null && Intrinsics.areEqual(view.getWindowToken(), pipeline.LIZ)) {
                                this.LIZ.LJIIIZ(this);
                                aLambdaS934S0100000_50.invoke(pipeline);
                            }
                        }
                    });
                }
            } else {
                view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC2304471F2c(view, this, view, aLambdaS934S0100000_50));
            }
        }
    }

    public final void LIZJ(View view) {
        Activity activity = ExtKt.getActivity(view);
        if (activity == null) {
            ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(48));
            return;
        }
        View rootView = view.getRootView();
        ExtKt.LIZ("createPipeline rootView is null", new ALambdaS881S0100000_50(rootView, 34));
        TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
        if (ViewCompat.isAttachedToWindow(view) && rootView != null) {
            IBinder windowToken = view.getWindowToken();
            Intrinsics.checkExpressionValueIsNotNull(windowToken, "view.windowToken");
            LIZLLL(activity, windowToken, rootView);
            return;
        }
        PipelineSeed pipelineSeed = new PipelineSeed(new WeakReference(view), new ALambdaS272S0300000_50(this, activity, view, 2));
        HashMap<Activity, ArrayList<PipelineSeed>> map = this.LJ;
        ArrayList<PipelineSeed> arrayList = map.get(activity);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(activity, arrayList);
        }
        arrayList.add(pipelineSeed);
        pipelineSeed.LIZ();
    }

    public final void LJII(Pipeline pipeline) {
        if (pipeline.LJIJ) {
            if (pipeline.LJIJI) {
                pipeline.LJII();
            }
            if (pipeline.LIZJ() != null) {
                pipeline.LJIIJJI("destroy pipeline");
                pipeline.LJIJ = false;
                Iterator it = pipeline.LJJIIJ.LIZ.iterator();
                while (it.hasNext()) {
                    ((C1F2X) it.next()).LIZIZ();
                }
                Iterator<BSTNode> it2 = pipeline.LJFF.iterator();
                while (it2.hasNext()) {
                    pipeline.LJIIIIZZ(it2.next(), false);
                }
                TransmitHandler transmitHandler = pipeline.LJIIJ;
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, transmitHandler);
            }
            Iterator it3 = this.LJIIIIZZ.LIZ.iterator();
            while (it3.hasNext()) {
                it3.next().getClass();
            }
        }
    }

    public final Pipeline LJFF(View view) {
        Object next;
        Activity activity = ExtKt.getActivity(view);
        Object obj = null;
        if (activity == null) {
            ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(51));
            return null;
        }
        TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
        if (!ViewCompat.isAttachedToWindow(view)) {
            ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(52));
            Object tag = view.getTag(R.id.cb4);
            if (tag == null) {
                tag = -1;
            }
            if (!Intrinsics.areEqual(tag, (Object) (-1)) && (tag instanceof Long)) {
                long jLongValue = ((Number) tag).longValue();
                Pipeline pipeline = this.LIZIZ.get(activity);
                if (pipeline != null && pipeline.LJIIZILJ == jLongValue) {
                    return pipeline;
                }
                HashMap<IBinder, Pipeline> map = this.LIZLLL.get(activity);
                if (map != null) {
                    Collection<Pipeline> collectionValues = map.values();
                    Intrinsics.checkExpressionValueIsNotNull(collectionValues, "pairs.values");
                    Iterator<T> it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((Pipeline) next).LJIIZILJ == jLongValue) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pipeline pipeline2 = (Pipeline) next;
                    if (pipeline2 != null) {
                        return pipeline2;
                    }
                }
                return null;
            }
            ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(53));
            return null;
        }
        Pipeline pipeline3 = this.LIZIZ.get(activity);
        if (pipeline3 != null && Intrinsics.areEqual(pipeline3.LIZ, view.getWindowToken())) {
            return pipeline3;
        }
        HashMap<IBinder, Pipeline> map2 = this.LIZLLL.get(activity);
        if (map2 == null) {
            return null;
        }
        Collection<Pipeline> collectionValues2 = map2.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues2, "subPipelines.values");
        Iterator<T> it2 = collectionValues2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((Pipeline) next2).LIZ, view.getWindowToken())) {
                obj = next2;
                break;
            }
        }
        return (Pipeline) obj;
    }

    public final void LJIIIIZZ(Pipeline pipeline) {
        if (pipeline.LJIJ) {
            if (pipeline.LJJII && pipeline.LIZ == null && !this.LJII.contains(pipeline)) {
                this.LJII.add(pipeline);
                return;
            }
            if (pipeline.LJIJI || pipeline.LIZJ() == null || pipeline.LIZLLL() == null) {
                return;
            }
            pipeline.LJIIJJI("start pipeline");
            Iterator it = pipeline.LJJIIJ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            pipeline.LJIJI = true;
            if (pipeline.LJ == null) {
                SampleMachine sampleMachine = new SampleMachine(pipeline);
                pipeline.LJ = sampleMachine;
                pipeline.LIZLLL = new C2304451F2a(pipeline, sampleMachine);
                SampleMachine sampleMachine2 = pipeline.LJ;
                if (sampleMachine2 == null) {
                    Intrinsics.throwNpe();
                }
                Pipeline$setupPipelineIfNeed$1 pipeline$setupPipelineIfNeed$1 = new Pipeline$setupPipelineIfNeed$1(pipeline);
                if (!sampleMachine2.LJ.contains(pipeline$setupPipelineIfNeed$1)) {
                    sampleMachine2.LJ.add(pipeline$setupPipelineIfNeed$1);
                }
            }
            SampleMachine sampleMachine3 = pipeline.LJ;
            if (sampleMachine3 != null && !sampleMachine3.LIZ) {
                sampleMachine3.LIZIZ("start loop");
                sampleMachine3.LJII.getClass();
                C2304421F1x.LIZ();
                sampleMachine3.LIZ = true;
                sampleMachine3.LIZLLL();
                sampleMachine3.LIZLLL = System.currentTimeMillis();
            }
            if (pipeline.LJIILL) {
                pipeline.LJIIIIZZ.LIZIZ = true;
            }
            Iterator it2 = pipeline.LJJIIJ.LIZ.iterator();
            while (it2.hasNext()) {
                ((C1F2X) it2.next()).LJII();
            }
            pipeline.LJIJJ = true;
            pipeline.LJIILLIIL.getClass();
            C2304421F1x.LIZ();
        }
    }

    public final void LIZIZ(View view, int i) {
        TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
        if (!ViewCompat.isAttachedToWindow(view)) {
            ExtKt.bstLog("PipelineManager", "ERROR: clearViewStatusCache view is not attach to Window");
            return;
        }
        Pipeline pipelineLJFF = LJFF(view);
        if (pipelineLJFF != null && pipelineLJFF.LJIJ) {
            pipelineLJFF.LJIIJJI("clearViewStatusCache");
            ArrayList<BSTNode> arrayList = pipelineLJFF.LJFF;
            ArrayList arrayList2 = new ArrayList();
            Iterator<BSTNode> it = arrayList.iterator();
            while (it.hasNext()) {
                BSTNode next = it.next();
                if (next.LJIIZILJ.LIZLLL == i) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = pipelineLJFF.LJJIIJ.LIZ.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                pipelineLJFF.LJIIIIZZ((BSTNode) it3.next(), false);
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) pipelineLJFF.LJFF, (Function1) new ALambdaS60S0001000_50(i, 0));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ERROR: clearViewStatusCache pipeline is not available!:(");
        sb.append(pipelineLJFF);
        sb.append(')');
        ExtKt.bstLog("PipelineManager", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(Activity activity, IBinder iBinder, View view) {
        Pipeline pipeline = this.LIZIZ.get(activity);
        if (pipeline != null && pipeline.LIZJ == PipelineState.HOSTED && Intrinsics.areEqual(pipeline.LIZ, iBinder)) {
            ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(50));
            return;
        }
        HashMap<Activity, HashMap<IBinder, Pipeline>> map = this.LIZLLL;
        HashMap<IBinder, Pipeline> map2 = map.get(activity);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(activity, map2);
        }
        HashMap<IBinder, Pipeline> map3 = map2;
        if (map3.get(iBinder) == null) {
            Pipeline pipeline2 = new Pipeline(this, activity, this.LIZ, false, map3.size());
            C1F2T c1f2t = this.LIZJ.get(activity);
            if (c1f2t == null) {
                c1f2t = new C1F2T();
                this.LIZJ.put(activity, c1f2t);
            }
            if (!c1f2t.LIZIZ) {
                c1f2t.LIZIZ = true;
            }
            PageConfigManager pageConfigManager = this.LJI;
            if (pageConfigManager != null) {
                pipeline2.LJIIJJI = pageConfigManager.LIZ(activity);
            }
            Iterator it = this.LJIIIIZZ.LIZ.iterator();
            while (it.hasNext()) {
                ((C2304671F2w) it.next()).LIZ(pipeline2);
            }
            pipeline2.LJI();
            if (!pipeline2.LJJII) {
                pipeline2.LIZ(new PipelineManager$monitorWindowOfSubPipeline$1(this, pipeline2));
            }
            LJIIJ(pipeline2, iBinder, view);
            map3.put(iBinder, pipeline2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d4, code lost:
    
        r8.remove(r5);
        LJII(r3);
        r6.add(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.bst.impl.pipeline.Pipeline r12, android.os.IBinder r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bst.impl.pipeline.PipelineManager.LJIIJ(com.bytedance.android.bst.impl.pipeline.Pipeline, android.os.IBinder, android.view.View):void");
    }
}
