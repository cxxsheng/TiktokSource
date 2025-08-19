package com.bytedance.android.bst.impl.pipeline;

import X.C1F21;
import X.C1F2X;
import X.C1F36;
import X.C2304101F0r;
import X.C2304421F1x;
import X.C2304551F2k;
import X.C2304561F2l;
import X.C2304611F2q;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ViewTreeTravel {
    public final long LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public final CopyOnWriteArrayList<C1F36> LIZLLL;
    public boolean LJ;
    public final C2304561F2l LJFF;
    public final Pipeline LJI;

    public ViewTreeTravel(Pipeline pipeline) {
        this.LJI = pipeline;
        Lazy lazy = SettingsManager.LIZ;
        long jLJIIIIZZ = SettingsManager.LIZJ.LJIIIIZZ() * 10;
        this.LIZ = jLJIIIIZZ;
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = true;
        this.LJFF = new C2304561F2l(jLJIIIIZZ, new ALambdaS934S0100000_50(this, 15));
        pipeline.LIZ(new C1F2X() { // from class: X.1F2h
            @Override // X.C1F2X
            public final void LJ(Map<View, ? extends List<BSTNode>> map, Map<View, Rect> map2) {
                List list = CollectionsKt___CollectionsKt.toList(map.keySet());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(map2);
                this.LIZ.LIZLLL(new C2304551F2k(list, linkedHashMap));
            }
        });
    }

    public static View LIZJ(View view) {
        if (view == null) {
            return null;
        }
        Function1<? super View, Boolean> function1 = C2304421F1x.LIZ().LIZ;
        if (function1 != null && !function1.invoke(view).booleanValue() && !(view instanceof AdapterView) && !(view instanceof ScrollView)) {
            Object parent = view.getParent();
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            return LIZJ((View) parent);
        }
        return view;
    }

    public final void LIZLLL(C2304551F2k c2304551F2k) {
        if (!this.LIZIZ || Math.abs(System.currentTimeMillis() - this.LIZJ) < this.LIZ) {
            return;
        }
        this.LIZJ = System.currentTimeMillis();
        View view = this.LJI.LIZIZ;
        if (view != null) {
            TransmitHandler transmitHandler = ExtKt.LIZ;
            if (ViewCompat.isAttachedToWindow(view)) {
                ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, c2304551F2k, 15);
                C2304101F0r c2304101F0r = C2304101F0r.LJ;
                C1F21 c1f21 = new C1F21(aLambdaS575S0200000_50);
                c2304101F0r.getClass();
                C2304101F0r.LIZIZ(c1f21);
            }
        }
    }

    public static List LIZIZ(C2304551F2k c2304551F2k) {
        List<View> list = c2304551F2k.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            View viewLIZJ = LIZJ((View) it.next());
            if (viewLIZJ != null) {
                arrayList.add(viewLIZJ);
            }
        }
        Set<View> set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Rect rectLIZ = C2304611F2q.LIZ.LIZ();
        List list2 = CollectionsKt___CollectionsKt.toList(c2304551F2k.LIZIZ.values());
        for (View view : set) {
            while (view.getParent() instanceof ViewGroup) {
                ViewParent parent = view.getParent();
                if (parent != null) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int childCount = viewGroup.getChildCount();
                    for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < childCount; iIndexOfChild++) {
                        View childAt = viewGroup.getChildAt(iIndexOfChild);
                        Intrinsics.checkExpressionValueIsNotNull(childAt, "currentParent.getChildAt(i)");
                        LIZ(childAt, list2, arrayList2, 0, rectLIZ);
                    }
                    view = viewGroup;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new WeakReference(it2.next()));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
    }

    public static void LIZ(View view, List list, ArrayList arrayList, int i, Rect rect) {
        Object objCreateFailure;
        if (view.getVisibility() == 0 && view.getAlpha() != 0.0f && i <= 2) {
            try {
                objCreateFailure = Boolean.valueOf(view.getGlobalVisibleRect(rect));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bst.im.pip1.ViewTreeTravel", "collectCoverChildViews", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (!((Boolean) objCreateFailure).booleanValue()) {
                return;
            }
            Resources resources = view.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "view.resources");
            int i2 = resources.getDisplayMetrics().widthPixels;
            Resources resources2 = view.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources2, "view.resources");
            int i3 = resources2.getDisplayMetrics().heightPixels;
            if (view.getWidth() <= i2 * 0.7f && view.getHeight() <= i3 * 0.7f) {
                return;
            }
            for (Object obj : list) {
                if (Rect.intersects((Rect) obj, rect)) {
                    if (obj != null) {
                        if (view.willNotDraw() && view.getBackground() == null) {
                            if (view instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) view;
                                int childCount = viewGroup.getChildCount();
                                for (int i4 = 0; i4 < childCount; i4++) {
                                    View childAt = viewGroup.getChildAt(i4);
                                    Intrinsics.checkExpressionValueIsNotNull(childAt, "current.getChildAt(index)");
                                    LIZ(childAt, list, arrayList, i + 1, rect);
                                }
                                return;
                            }
                            return;
                        }
                        arrayList.add(view);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
