package com.bytedance.android.bst.impl.pipeline;

import X.C1CYQ;
import X.C1F2S;
import X.C1F2T;
import X.C1F2W;
import X.C1F2X;
import X.C1F36;
import X.C2219781BnZ;
import X.C2304421F1x;
import X.C2304451F2a;
import X.C2304551F2k;
import X.C2304561F2l;
import X.C2304611F2q;
import X.C2304621F2r;
import X.C2304701F2z;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.click.ClickCatchTask;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.exception.PipelineExceptionKt;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.android.bst.impl.inner.ErrorCodeReportKt;
import com.bytedance.android.bst.impl.results.ExposureComputeResult;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class Pipeline {
    public IBinder LIZ;
    public View LIZIZ;
    public C2304451F2a LIZLLL;
    public SampleMachine LJ;
    public final TransmitHandler LJIIJ;
    public PageConfig LJIIJJI;
    public final HashMap<View, ArrayList<BSTNode>> LJIIL;
    public final HashMap<Integer, Function0<Unit>> LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final C2304701F2z LJIILLIIL;
    public final long LJIIZILJ;
    public volatile boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public String LJIJJLI;
    public final HashMap<View, Rect> LJIL;
    public final PipelineManager LJJ;
    public final Activity LJJI;
    public final AppLogEmitter LJJIFFI;
    public final boolean LJJII;
    public final int LJJIII;
    public final /* synthetic */ C1F2S LJJIIJ = new C1F2S();
    public PipelineState LIZJ = PipelineState.FREE;
    public final ArrayList<BSTNode> LJFF = new ArrayList<>();
    public List<WeakReference<View>> LJI = new ArrayList();
    public final HashMap<View, Rect> LJII = new HashMap<>();
    public final ViewTreeTravel LJIIIIZZ = new ViewTreeTravel(this);
    public final ArrayList<WeakReference<View>> LJIIIZ = new ArrayList<>();

    public final void LIZ(C1F2X c1f2x) {
        this.LJJIIJ.LIZ(c1f2x);
    }

    public final String toString() {
        return this.LJIJJLI;
    }

    public final List<C1F2X> LJFF() {
        return this.LJJIIJ.LIZ;
    }

    public final Object LIZJ() {
        if (!this.LJIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pipeline(");
            sb.append(this.LJIJJLI);
            sb.append(") is dead!");
            PipelineExceptionKt.LIZ(StringBuilderCache.release(sb));
        }
        if (this.LJIJ) {
            return "Pipeline";
        }
        return null;
    }

    public final Object LIZLLL() {
        if (this.LIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pipeline(");
            sb.append(this.LJIJJLI);
            sb.append(") is not host!");
            PipelineExceptionKt.LIZ(StringBuilderCache.release(sb));
        }
        if (this.LIZ != null) {
            return "Pipeline";
        }
        return null;
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        if (this.LIZJ == PipelineState.FREE) {
            return System.identityHashCode(this);
        }
        int iHashCode2 = this.LJJI.hashCode() * 31;
        if (this.LJJII) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (iHashCode2 + i) * 31;
        IBinder iBinder = this.LIZ;
        if (iBinder != null) {
            iHashCode = iBinder.hashCode();
        } else {
            iHashCode = 0;
        }
        return i2 + iHashCode;
    }

    public final void LJII() {
        if (LIZJ() != null && LIZLLL() != null) {
            LJIIJJI("stop pipeline");
            this.LJIJI = false;
            this.LJIJJ = false;
            Iterator it = this.LJJIIJ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            SampleMachine sampleMachine = this.LJ;
            if (sampleMachine != null) {
                sampleMachine.LIZIZ("stop loop");
                sampleMachine.LIZ = false;
                sampleMachine.LJIIIIZZ = false;
                sampleMachine.LJII.LIZ = true;
                C2219781BnZ c2219781BnZ = sampleMachine.LIZJ;
                if (c2219781BnZ != null) {
                    c2219781BnZ.cancel();
                }
                sampleMachine.LIZIZ.clear();
            }
            if (this.LJIILL) {
                this.LJIIIIZZ.LIZIZ = false;
            }
            this.LJIILLIIL.LIZ = true;
        }
    }

    public final void LJI() {
        String strRelease;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJI.getClass().getSimpleName());
        sb.append("_(");
        sb.append(this.LJJI.hashCode());
        sb.append(')');
        sb.append("_");
        if (this.LJJII) {
            strRelease = "Main";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Sub_");
            sb2.append(this.LJJIII);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        this.LJIJJLI = StringBuilderCache.release(sb);
        if (!((ArrayList) C2304421F1x.LIZ().LIZJ).contains(this.LJJI.getClass().getName()) && SettingsManager.LIZJ.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILL = z;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init pipeline isCoverViewAutoFindEnable：");
        sb3.append(this.LJIILL);
        LJIIJJI(StringBuilderCache.release(sb3));
        Iterator it = this.LJJIIJ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public final void onSampleEvent() {
        int i;
        boolean z;
        boolean z2;
        float fCoerceAtLeast;
        boolean z3;
        boolean z4;
        Set<Map.Entry<Integer, Function0<Unit>>> setEntrySet = this.LJIILIIL.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "allPendingTask.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            ((Function0) ((Map.Entry) it.next()).getValue()).invoke();
        }
        this.LJIILIIL.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<BSTNode> it2 = this.LJFF.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            BSTNode next = it2.next();
            next.getClass();
            List<String> list = next.LJIIZILJ.LIZIZ;
            EventType.INSTANCE.getClass();
            if (!list.contains(EventType.LIZIZ) && next.LJIJ.LIZJ.LIZIZ().LIZIZ().length() != 0 && (!next.LJI || (next.LJIJ.LIZJ.LIZJ() && next.LJ))) {
                next.LJIIL(1);
                View viewLJIILL = next.LJIILL();
                if (viewLJIILL == null && next.LJII != null) {
                    LJIIJ(this, next, false, false, 6);
                }
                if (next.LIZLLL && viewLJIILL != null) {
                    TransmitHandler transmitHandler = ExtKt.LIZ;
                    if (!ViewCompat.isAttachedToWindow(viewLJIILL)) {
                        next.LJIIL(-22);
                    } else {
                        next.LJIIL(2);
                        if (!next.LJ) {
                            arrayList.add(next);
                        }
                        HashMap<View, ArrayList<BSTNode>> map = this.LJIIL;
                        ArrayList<BSTNode> arrayList3 = map.get(viewLJIILL);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            map.put(viewLJIILL, arrayList3);
                        }
                        arrayList3.add(next);
                    }
                } else {
                    next.LJIIL(-21);
                }
            }
        }
        Set<View> setKeySet = this.LJIIL.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "exposureCalcGroups.keys");
        this.LJIL.clear();
        for (View view : setKeySet) {
            Rect rectLIZ = C2304611F2q.LIZ.LIZ();
            if (LIZIZ(rectLIZ, view)) {
                this.LJIL.put(view, rectLIZ);
            }
        }
        Set<View> setKeySet2 = this.LJIL.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet2, "globalRectOfViews.keys");
        Set<Map.Entry<View, ArrayList<BSTNode>>> setEntrySet2 = this.LJIIL.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet2, "exposureCalcGroups.entries");
        Iterator<T> it3 = setEntrySet2.iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            if (!setKeySet2.contains(entry.getKey())) {
                Object value = entry.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                Iterator it4 = ((Iterable) value).iterator();
                while (it4.hasNext()) {
                    ((BSTNode) it4.next()).LJIIL(-3);
                }
            }
        }
        Set<Map.Entry<View, ArrayList<BSTNode>>> setEntrySet3 = this.LJIIL.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet3, "exposureCalcGroups.entries");
        CollectionsKt__MutableCollectionsKt.removeAll(setEntrySet3, new ALambdaS885S0100000_1((Set) setKeySet2, 4));
        Set<Map.Entry<View, ArrayList<BSTNode>>> setEntrySet4 = this.LJIIL.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet4, "exposureCalcGroups.entries");
        Iterator<T> it5 = setEntrySet4.iterator();
        while (it5.hasNext()) {
            Object value2 = ((Map.Entry) it5.next()).getValue();
            Intrinsics.checkExpressionValueIsNotNull(value2, "it.value");
            Iterator it6 = ((Iterable) value2).iterator();
            while (it6.hasNext()) {
                ((BSTNode) it6.next()).LJIIL(3);
            }
        }
        if (this.LJIILJJIL && this.LJIILL) {
            Set<View> setKeySet3 = this.LJIIL.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet3, "exposureCalcGroups.keys");
            List list2 = CollectionsKt___CollectionsKt.toList(setKeySet3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.LJIL);
            ViewTreeTravel viewTreeTravel = this.LJIIIIZZ;
            C2304551F2k c2304551F2k = new C2304551F2k(list2, linkedHashMap);
            C2304561F2l c2304561F2l = viewTreeTravel.LJFF;
            if (!c2304561F2l.LIZIZ) {
                if (c2304561F2l.LIZ) {
                    c2304561F2l.LIZJ = c2304551F2k;
                } else {
                    c2304561F2l.LIZ = true;
                    c2304561F2l.LIZJ = c2304551F2k;
                    ExtKt.LJFF(c2304561F2l.LIZLLL / 2, new ALambdaS881S0100000_50(c2304561F2l, 29));
                }
            }
            final ViewTreeTravel viewTreeTravel2 = this.LJIIIIZZ;
            final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 32);
            viewTreeTravel2.getClass();
            C1F36 c1f36 = new C1F36() { // from class: X.1F2o
                @Override // X.C1F36
                public final void onStart() {
                }

                @Override // X.C1F36
                public final void onFinished(boolean z5) {
                    viewTreeTravel2.LIZLLL.remove(this);
                    aLambdaS881S0100000_50.invoke();
                }
            };
            if (!viewTreeTravel2.LIZLLL.contains(c1f36)) {
                viewTreeTravel2.LIZLLL.add(c1f36);
            }
            this.LJIIL.clear();
            return;
        }
        if (!this.LJIIL.isEmpty()) {
            Iterator it7 = this.LJJIIJ.LIZ.iterator();
            while (it7.hasNext()) {
                ((C1F2X) it7.next()).LJ(this.LJIIL, this.LJIL);
            }
            this.LJII.clear();
            List<WeakReference<View>> list3 = this.LJI;
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it8 = list3.iterator();
            while (it8.hasNext()) {
                Object obj = ((Reference) it8.next()).get();
                if (obj != null) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it9 = arrayList4.iterator();
            while (it9.hasNext()) {
                Object next2 = it9.next();
                View it10 = (View) next2;
                Intrinsics.checkExpressionValueIsNotNull(it10, "it");
                TransmitHandler transmitHandler2 = ExtKt.LIZ;
                if (ViewCompat.isAttachedToWindow(it10) && it10.getWindowVisibility() == 0 && it10.isShown()) {
                    arrayList5.add(next2);
                }
            }
            Iterator it11 = arrayList5.iterator();
            while (it11.hasNext()) {
                View it12 = (View) it11.next();
                C2304621F2r<Rect> c2304621F2r = C2304611F2q.LIZ;
                Rect rectLIZ2 = c2304621F2r.LIZ();
                Intrinsics.checkExpressionValueIsNotNull(it12, "it");
                if (LIZIZ(rectLIZ2, it12)) {
                    this.LJII.put(it12, rectLIZ2);
                } else {
                    c2304621F2r.LIZIZ(rectLIZ2);
                }
            }
            Collection<ArrayList<BSTNode>> collectionValues = this.LJIIL.values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "exposureCalcGroups.values");
            Iterator<T> it13 = collectionValues.iterator();
            while (it13.hasNext()) {
                ArrayList nodes = (ArrayList) it13.next();
                Intrinsics.checkExpressionValueIsNotNull(nodes, "nodes");
                Iterator it14 = nodes.iterator();
                while (it14.hasNext()) {
                    ((BSTNode) it14.next()).LJIIL(4);
                }
            }
            Set<View> setKeySet4 = this.LJIIL.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet4, "exposureCalcGroups.keys");
            for (View view2 : setKeySet4) {
                Intrinsics.checkExpressionValueIsNotNull(view2, "view");
                ArrayList<BSTNode> arrayList6 = this.LJIIL.get(view2);
                com.bytedance.android.bst.api.ext.ExtKt.LIZ("Pipeline calculateViewExposure rootView is null", new ALambdaS881S0100000_50(this, 30));
                if (this.LIZIZ != null) {
                    if (view2.getWindowVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Object parent = view2;
                    while (parent instanceof View) {
                        if (Build.VERSION.SDK_INT >= 29 && ((View) parent).getTransitionAlpha() <= i) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        View view3 = (View) parent;
                        if (view3.getAlpha() > i && z4 && view3.getVisibility() == 0) {
                            parent = view3.getParent();
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    z2 = true;
                    Rect rect = this.LJIL.get(view2);
                    if (rect == null) {
                        if (arrayList6 != null) {
                            Iterator<BSTNode> it15 = arrayList6.iterator();
                            while (it15.hasNext()) {
                                it15.next().LJIIL(-7);
                            }
                        }
                        fCoerceAtLeast = 0.0f;
                    } else {
                        TransmitHandler transmitHandler3 = ExtKt.LIZ;
                        float fWidth = rect.width() * rect.height();
                        Rect rectLIZ3 = C2304611F2q.LIZ.LIZ();
                        for (Map.Entry<View, Rect> entry2 : this.LJII.entrySet()) {
                            View key = entry2.getKey();
                            ArrayList arrayList7 = new ArrayList();
                            for (Object parent2 = view2; parent2 instanceof View; parent2 = ((View) parent2).getParent()) {
                                arrayList7.add(parent2);
                            }
                            if (!arrayList7.contains(key)) {
                                arrayList7.clear();
                                while (key instanceof View) {
                                    arrayList7.add(key);
                                    key = ((View) key).getParent();
                                }
                                if (!arrayList7.contains(view2) && rectLIZ3.setIntersect(rect, entry2.getValue())) {
                                    fWidth -= rectLIZ3.width() * rectLIZ3.height();
                                }
                            }
                        }
                        C2304611F2q.LIZ.LIZIZ(rectLIZ3);
                        fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fWidth / (view2.getWidth() * view2.getHeight()), 0.0f);
                    }
                    ExposureComputeResult exposureComputeResultLIZ = C1F2W.LIZ.LIZ();
                    exposureComputeResultLIZ.setKey(UtilsKt.LIZ());
                    exposureComputeResultLIZ.setCreateTime(System.currentTimeMillis());
                    if (z2 && z) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    exposureComputeResultLIZ.setVisible(z3);
                    exposureComputeResultLIZ.setExposurePercent(fCoerceAtLeast);
                    ArrayList<BSTNode> arrayList8 = this.LJIIL.get(view2);
                    if (arrayList8 != null) {
                        Iterator<BSTNode> it16 = arrayList8.iterator();
                        while (it16.hasNext()) {
                            BSTNode next3 = it16.next();
                            arrayList2.add(next3);
                            next3.LJIIL(5);
                            next3.LJIIIZ(exposureComputeResultLIZ);
                        }
                    }
                } else {
                    ArrayList<BSTNode> arrayList9 = this.LJIIL.get(view2);
                    if (arrayList9 != null) {
                        Iterator<BSTNode> it17 = arrayList9.iterator();
                        while (it17.hasNext()) {
                            it17.next().LJIIL(-5);
                        }
                    }
                }
                i = 0;
            }
            this.LJIIL.clear();
            Iterator it18 = this.LJJIIJ.LIZ.iterator();
            while (it18.hasNext()) {
                ((C1F2X) it18.next()).LIZLLL();
            }
        }
        ArrayList arrayList10 = new ArrayList();
        Iterator it19 = arrayList.iterator();
        while (it19.hasNext()) {
            Object next4 = it19.next();
            if (!arrayList2.contains(next4)) {
                arrayList10.add(next4);
            }
        }
        Iterator it20 = arrayList10.iterator();
        while (it20.hasNext()) {
            BSTNode bSTNode = (BSTNode) it20.next();
            if (!bSTNode.LJ) {
                bSTNode.LJIIJ();
            }
        }
    }

    public final void LJIIJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pipeline_");
        sb.append(this.LJIJJLI);
        com.bytedance.android.bst.api.ext.ExtKt.LIZJ(StringBuilderCache.release(sb), new ALambdaS137S1000000_50(str, 4));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Pipeline)) {
            return false;
        }
        Pipeline pipeline = (Pipeline) obj;
        PipelineState pipelineState = pipeline.LIZJ;
        PipelineState pipelineState2 = PipelineState.FREE;
        if (pipelineState == pipelineState2 || this.LIZJ == pipelineState2 || (!Intrinsics.areEqual(this.LJJI, pipeline.LJJI)) || this.LJJII != pipeline.LJJII) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, pipeline.LIZ);
    }

    public final void onClickEvent(ClickCatchTask clickCatchTask) {
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickEvent(");
        sb.append(clickCatchTask);
        sb.append(')');
        LJIIJJI(StringBuilderCache.release(sb));
        Iterator<C1F2X> it = LJFF().iterator();
        while (it.hasNext()) {
            it.next().onClickEvent(clickCatchTask);
        }
        if (clickCatchTask.a == null) {
            LJIIJJI("onClickEvent boundBtmView is null");
        }
        View view = clickCatchTask.a;
        if (view != null) {
            ArrayList<BSTNode> arrayList = this.LJFF;
            ArrayList arrayList2 = new ArrayList();
            Iterator<BSTNode> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BSTNode next2 = it2.next();
                if (next2.LIZLLL) {
                    arrayList2.add(next2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(((BSTNode) next).LJIILL(), view)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BSTNode bSTNode = (BSTNode) next;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onClickEvent find bst node: ");
            sb2.append(bSTNode);
            LJIIJJI(StringBuilderCache.release(sb2));
            C1CYQ c1cyqLIZIZ = clickCatchTask.LIZIZ();
            if (c1cyqLIZIZ == null) {
                LJIIJJI("onClickEvent result is null");
                return;
            }
            if (bSTNode != null) {
                if (bSTNode.LIZ(clickCatchTask)) {
                    bSTNode.LJI(c1cyqLIZIZ);
                    return;
                } else {
                    LJIIJJI("onClickEvent node no need track click!");
                    return;
                }
            }
            ErrorCodeReportKt.LJ(false, clickCatchTask, this);
        }
    }

    public final void LJIIIZ(BSTNode bSTNode, View view) {
        if (bSTNode.LJII != null) {
            LJIIJ(this, bSTNode, false, false, 6);
        }
        view.setTag(R.id.cb4, Long.valueOf(this.LJIIZILJ));
        bSTNode.LJFF(view);
    }

    public static void LJ(List list, List list2) {
        final ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) new Function1<WeakReference<View>, Boolean>() { // from class: com.bytedance.android.bst.impl.pipeline.Pipeline$filterExcludeCoverView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<View> weakReference) {
                Object obj2 = (View) weakReference.get();
                boolean z = true;
                if (obj2 != null) {
                    for (Object obj3 : arrayList) {
                        Object excludeView = (View) obj3;
                        Intrinsics.checkExpressionValueIsNotNull(excludeView, "excludeView");
                        TransmitHandler transmitHandler = ExtKt.LIZ;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object parent = obj2; parent instanceof View; parent = ((View) parent).getParent()) {
                            arrayList2.add(parent);
                        }
                        if (!arrayList2.contains(excludeView)) {
                            arrayList2.clear();
                            for (Object parent2 = excludeView; parent2 instanceof View; parent2 = ((View) parent2).getParent()) {
                                arrayList2.add(parent2);
                            }
                            if (arrayList2.contains(obj2) || Intrinsics.areEqual(obj2, excludeView)) {
                            }
                        }
                        if (obj3 == null) {
                            z = false;
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public final void LJIIL(View view, IBinder iBinder) {
        this.LIZ = iBinder;
        this.LIZIZ = view;
        this.LIZJ = PipelineState.HOSTED;
        LJIIJJI("onHost");
        Iterator it = ((CopyOnWriteArrayList) LJFF()).iterator();
        while (it.hasNext()) {
            ((C1F2X) it.next()).LJFF();
        }
    }

    public final boolean LIZIZ(Rect rect, View view) {
        Object objCreateFailure;
        View view2 = this.LIZIZ;
        if (view2 != null) {
            try {
                objCreateFailure = Boolean.valueOf(view.getGlobalVisibleRect(rect));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bst.im.pip1.Pipeline", "calcViewGlobalRect", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                int i = rect.top;
                int i2 = rect.bottom;
                int i3 = rect.left;
                int i4 = rect.right;
                if (i2 > view2.getTop() && i < view2.getBottom() && i4 > 0 && i4 > view2.getLeft() && i3 <= view2.getRight()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJIIIIZZ(BSTNode bSTNode, boolean z) throws JSONException {
        boolean z2;
        View viewLJIILL;
        if (bSTNode.LJIILL() != null && !this.LJJII) {
            z2 = true;
            if (!z && bSTNode.LJIILL() != null) {
                C1F2T c1f2t = this.LJJ.LIZJ.get(this.LJJI);
                if (c1f2t == null) {
                    LJIIJJI("ERROR: performEnterShelter daemonService is null!");
                    LJIIIIZZ(bSTNode, true);
                } else if (c1f2t.LIZIZ && (viewLJIILL = bSTNode.LJIILL()) != null) {
                    c1f2t.LIZ.put(new WeakReference(viewLJIILL), bSTNode);
                    bSTNode.LJIIIIZZ();
                }
            }
        } else {
            z2 = false;
        }
        LJIIJ(this, bSTNode, false, z2, 2);
        bSTNode.LJIILIIL();
        if (!z2 || z) {
            bSTNode.LJII();
        }
    }

    public static void LJIIJ(Pipeline pipeline, BSTNode bSTNode, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        pipeline.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performUnbindViewIfNeed (");
        sb.append(bSTNode);
        sb.append(") force:");
        sb.append(z);
        sb.append(" isEnteringShelter:");
        sb.append(z2);
        pipeline.LJIIJJI(StringBuilderCache.release(sb));
        View viewLJIILL = bSTNode.LJIILL();
        if (z || (viewLJIILL == null && bSTNode.LJII != null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("performUnbindViewIfNeed (");
            sb2.append(bSTNode);
            sb2.append(") unbind!");
            pipeline.LJIIJJI(StringBuilderCache.release(sb2));
            if (!bSTNode.LJ) {
                bSTNode.LJIIJ();
            }
            bSTNode.LJIILJJIL(z2);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("performUnbindViewIfNeed (");
        sb3.append(bSTNode);
        sb3.append(") cancel unbind!");
        pipeline.LJIIJJI(StringBuilderCache.release(sb3));
    }

    public Pipeline(PipelineManager pipelineManager, Activity activity, AppLogEmitter appLogEmitter, boolean z, int i) {
        this.LJJ = pipelineManager;
        this.LJJI = activity;
        this.LJJIFFI = appLogEmitter;
        this.LJJII = z;
        this.LJJIII = i;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Pipeline_<init>_currentMainHandler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = new PageConfig();
        this.LJIIL = new HashMap<>();
        this.LJIILIIL = new HashMap<>();
        this.LJIILJJIL = true;
        this.LJIILL = true;
        this.LJIILLIIL = new C2304701F2z("Pipeline");
        this.LJIIZILJ = UtilsKt.LIZ();
        this.LJIJ = true;
        this.LJIJJLI = "";
        this.LJIL = new HashMap<>();
    }
}
