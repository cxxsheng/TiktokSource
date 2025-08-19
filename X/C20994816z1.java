package X;

import Y.ACListenerS80S0100000_43;
import Y.AComparatorS78S0000000_25;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.16z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20994816z1 extends C20914716m6 implements InterfaceC20908316l4 {
    public final Function0<InterfaceC20938716py> a;
    public final InterfaceC20923716nY b;
    public final FrameLayout c;
    public final String d;
    public final Function0<Integer> e;
    public final Map<String, InterfaceC20996916zM> f;
    public final Map<String, InterfaceC20996916zM> g;
    public List<C20996216zF> h;
    public List<C210022170n> i;
    public InterfaceC20996916zM j;
    public boolean k;

    @Override // X.InterfaceC20908316l4
    public final void LJIIIZ() {
        this.k = false;
    }

    @Override // X.InterfaceC20908316l4
    public final void LJIILIIL() {
        InterfaceC20996916zM c170n;
        InterfaceC20989816yD liveCore;
        InterfaceC631110OiQ interfaceC631110OiQLJLJJLL;
        C629610Og0 localOriginLayer;
        if (this.b.LJIILIIL()) {
            InterfaceC20938716py interfaceC20938716pyInvoke = this.a.invoke();
            if (interfaceC20938716pyInvoke != null && (liveCore = interfaceC20938716pyInvoke.getLiveCore()) != null && (interfaceC631110OiQLJLJJLL = liveCore.LJLJJLL()) != null && (localOriginLayer = interfaceC631110OiQLJLJJLL.getLocalOriginLayer()) != null) {
                c170n = new C170N(localOriginLayer, true);
            } else {
                c170n = null;
            }
        } else {
            c170n = new InterfaceC20996916zM() { // from class: X.16zL
                @Override // X.InterfaceC20996916zM
                public final void LIZ(C20996216zF renderState) {
                    Intrinsics.checkNotNullParameter(renderState, "renderState");
                }

                @Override // X.InterfaceC20996916zM
                public final void detach() {
                }
            };
        }
        this.j = c170n;
        if (c170n != null) {
            LJIILL(this.d, c170n, "attach");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRtcStart with singleViewMode: ");
        sb.append(this.b.LJIILIIL());
        C21223317um.LIZJ(4, "FrameRenderImpl", StringBuilderCache.release(sb), null);
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJJIL(String str, long j) {
        InterfaceC20996916zM interfaceC20996916zM = (InterfaceC20996916zM) TypeIntrinsics.asMutableMap(this.f).remove(str);
        if (interfaceC20996916zM != null) {
            interfaceC20996916zM.detach();
        }
        TypeIntrinsics.asMutableMap(this.g).remove(str);
    }

    public final void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        Object next;
        Iterator<T> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C210022170n) next).LJ, this.d)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C210022170n c210022170n = (C210022170n) next;
        if (c210022170n != null) {
            c210022170n.onRoomRootViewTouchEvent(view, motionEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List<X.16zF>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC20908316l4
    public final void LIZLLL(List<C20996216zF> list, boolean z) {
        Object obj;
        LiveCore liveCore;
        View currentDisplay;
        int iIntValue;
        FrameLayout.LayoutParams layoutParams;
        RectF rectF;
        ?? renderStates = list;
        Intrinsics.checkNotNullParameter(renderStates, "renderStates");
        ?? r1 = StringBuilderCache.get();
        r1.append("updateRenderStatus with renderStates: ");
        r1.append(renderStates);
        r1.append(" and frame: ");
        r1.append(this.f);
        Pair<Integer, Integer> pairLJIILJJIL = null;
        C21223317um.LIZJ(4, "FrameRenderImpl", StringBuilderCache.release(r1), null);
        for (C210022170n c210022170n : this.i) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c210022170n.LIZ, c210022170n.LIZLLL);
        }
        List<C20996216zF> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(renderStates, new AComparatorS78S0000000_25(86));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (C20996216zF c20996216zF : listSortedWith) {
            FrameLayout frameLayout = this.c;
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C210022170n c210022170n2 = new C210022170n(frameLayout, c20996216zF, context, this.d);
            Function0<Unit> function0 = c210022170n2.LIZIZ.LJFF;
            if (function0 != null) {
                View view = new View(c210022170n2.LIZJ);
                c210022170n2.LIZLLL = view;
                RectF rectF2 = c210022170n2.LIZIZ.LIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS80S0100000_43(function0, 149));
                FrameLayout frameLayout2 = c210022170n2.LIZ;
                View view2 = c210022170n2.LIZLLL;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                layoutParams2.leftMargin = (int) rectF2.left;
                layoutParams2.topMargin = (int) rectF2.top;
                frameLayout2.addView(view2, layoutParams2);
            }
            arrayList.add(c210022170n2);
        }
        this.i = arrayList;
        if (z) {
            C20993716yq liveCore2 = this.b.getLiveCore();
            if (liveCore2 != null) {
                obj = liveCore2.LIZIZ;
            } else {
                obj = null;
            }
            if ((obj instanceof LiveCore) && (liveCore = (LiveCore) obj) != null && (currentDisplay = liveCore.getCurrentDisplay()) != null) {
                InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
                if (interfaceC20907116ksLJIJI != null) {
                    pairLJIILJJIL = interfaceC20907116ksLJIJI.LJIILJJIL();
                }
                int iIntValue2 = 0;
                if (pairLJIILJJIL != null) {
                    iIntValue = pairLJIILJJIL.getFirst().intValue();
                    iIntValue2 = pairLJIILJJIL.getSecond().intValue();
                } else {
                    iIntValue = 0;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : renderStates) {
                    if (((C20996216zF) obj2).LIZIZ) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((C20996216zF) it.next()).LIZLLL);
                }
                Iterator it2 = arrayList3.iterator();
                float fCoerceAtMost = Float.MAX_VALUE;
                float fCoerceAtLeast = Float.MIN_VALUE;
                float fCoerceAtLeast2 = Float.MIN_VALUE;
                float fCoerceAtMost2 = Float.MAX_VALUE;
                while (it2.hasNext()) {
                    RectF rectF3 = (RectF) it2.next();
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost, rectF3.left);
                    fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost2, rectF3.top);
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, rectF3.right);
                    fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast2, rectF3.bottom);
                }
                RectF rectF4 = new RectF(fCoerceAtMost, fCoerceAtMost2, fCoerceAtLeast, fCoerceAtLeast2);
                float f = iIntValue;
                float f2 = rectF4.left * f;
                float f3 = iIntValue2;
                float f4 = rectF4.top * f3;
                float fWidth = rectF4.width() * f;
                float fHeight = rectF4.height() * f3;
                UtilityKotlinExtentionsKt.LJJIFFI(currentDisplay, true);
                ViewGroup.LayoutParams layoutParams3 = currentDisplay.getLayoutParams();
                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.leftMargin = (int) f2;
                    layoutParams.topMargin = (int) f4;
                    layoutParams.width = (int) fWidth;
                    layoutParams.height = (int) fHeight;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(currentDisplay, layoutParams);
                    renderStates = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(renderStates, 10));
                    for (C20996216zF c20996216zF2 : renderStates) {
                        RectF rectF5 = c20996216zF2.LIZLLL;
                        if (c20996216zF2.LIZIZ) {
                            rectF = new RectF((rectF5.left - rectF4.left) / rectF4.width(), (rectF5.top - rectF4.top) / rectF4.height(), (rectF5.right - rectF4.left) / rectF4.width(), (rectF5.bottom - rectF4.top) / rectF4.height());
                        } else {
                            rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
                        }
                        String linkerID = c20996216zF2.LIZ;
                        boolean z2 = c20996216zF2.LIZIZ;
                        RectF screenRectF = c20996216zF2.LIZJ;
                        int i = c20996216zF2.LJ;
                        Function0<Unit> function02 = c20996216zF2.LJFF;
                        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
                        Intrinsics.checkNotNullParameter(screenRectF, "screenRectF");
                        renderStates.add(new C20996216zF(linkerID, z2, screenRectF, rectF, i, function02));
                    }
                }
            }
        }
        Map<String, InterfaceC20996916zM> map = this.g;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator it3 = ((LinkedHashMap) map).entrySet().iterator();
        while (it3.hasNext()) {
            linkedHashMap.put(((Map.Entry) it3.next()).getKey(), Boolean.FALSE);
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        for (C20996216zF c20996216zF3 : renderStates) {
            InterfaceC20996916zM interfaceC20996916zM = (InterfaceC20996916zM) ((LinkedHashMap) this.g).get(c20996216zF3.LIZ);
            if (interfaceC20996916zM == null) {
                interfaceC20996916zM = (InterfaceC20996916zM) ((LinkedHashMap) this.f).get(c20996216zF3.LIZ);
                if (interfaceC20996916zM != null) {
                    this.g.put(c20996216zF3.LIZ, interfaceC20996916zM);
                    interfaceC20996916zM.LIZ(c20996216zF3);
                }
            } else {
                interfaceC20996916zM.LIZ(c20996216zF3);
            }
            mutableMap.put(c20996216zF3.LIZ, Boolean.TRUE);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : mutableMap.entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it4 = linkedHashMap2.entrySet().iterator();
        while (it4.hasNext()) {
            Object key = ((Map.Entry) it4.next()).getKey();
            InterfaceC20996916zM interfaceC20996916zM2 = (InterfaceC20996916zM) ((LinkedHashMap) this.g).get(key);
            if (interfaceC20996916zM2 != null) {
                interfaceC20996916zM2.detach();
            }
            this.g.remove(key);
        }
        this.h = renderStates;
    }

    public final void LJIILL(String str, InterfaceC20996916zM interfaceC20996916zM, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addRenderFrame for linkerID: ");
        sb.append(str);
        sb.append(" and frame: ");
        sb.append(interfaceC20996916zM);
        sb.append(" from source: ");
        sb.append(str2);
        Object obj = null;
        C21223317um.LIZJ(4, "FrameRenderImpl", StringBuilderCache.release(sb), null);
        this.f.put(str, interfaceC20996916zM);
        Iterator<T> it = this.h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C20996216zF) next).LIZ, str)) {
                obj = next;
                break;
            }
        }
        C20996216zF c20996216zF = (C20996216zF) obj;
        if (c20996216zF != null) {
            interfaceC20996916zM.LIZ(c20996216zF);
            this.g.put(str, interfaceC20996916zM);
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJIJI(String str, TextureView textureView, int i, int i2) {
        if (str == null || textureView == null) {
            return;
        }
        LJIILL(str, new C20995516z8(this.c, textureView), "onFirstFrameTextureView");
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
        if (str == null || surfaceView == null) {
            return;
        }
        LJIILL(str, new C20995516z8(this.c, surfaceView), "onFirstFrameSurfaceView");
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJJIFFI(String str, TextureView textureView, int i, int i2) {
        if (str == null || textureView == null) {
            return;
        }
        LJIILL(str, new C20995516z8(this.c, textureView), "onFirstFrameTextureView");
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
        if (str == null || surfaceView == null) {
            return;
        }
        LJIILL(str, new C20995516z8(this.c, surfaceView), "onFirstFrameSurfaceView");
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LLLZLL(String str, C20993716yq c20993716yq, int i, int i2) {
        InterfaceC637280OsN interfaceC637280OsN;
        if (c20993716yq != null) {
            Object obj = c20993716yq.LIZ;
            Object obj2 = null;
            if (obj instanceof InterfaceC406280Fpf) {
                if (!(obj instanceof InterfaceC637280OsN)) {
                    obj = null;
                }
                interfaceC637280OsN = (InterfaceC637280OsN) obj;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC637280OsN.class), c20993716yq.LIZIZ);
                if (objLJ instanceof InterfaceC637280OsN) {
                    obj2 = objLJ;
                }
                interfaceC637280OsN = (InterfaceC637280OsN) obj2;
            }
            if (interfaceC637280OsN == null || str == null) {
                return;
            }
            LJIILL(str, new C170N(interfaceC637280OsN, false), "onFirstFrameLayer");
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LLLZZIL(String str, C20993716yq c20993716yq, int i, int i2) {
        InterfaceC637280OsN interfaceC637280OsN;
        if (c20993716yq != null) {
            Object obj = c20993716yq.LIZ;
            Object obj2 = null;
            if (obj instanceof InterfaceC406280Fpf) {
                if (!(obj instanceof InterfaceC637280OsN)) {
                    obj = null;
                }
                interfaceC637280OsN = (InterfaceC637280OsN) obj;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC637280OsN.class), c20993716yq.LIZIZ);
                if (objLJ instanceof InterfaceC637280OsN) {
                    obj2 = objLJ;
                }
                interfaceC637280OsN = (InterfaceC637280OsN) obj2;
            }
            if (interfaceC637280OsN == null || str == null) {
                return;
            }
            LJIILL(str, new C170N(interfaceC637280OsN, false), "onFirstFrameLayer");
        }
    }

    public C20994816z1(Function0 liveVideoClientFactoryGetter, InterfaceC20923716nY anchorRtcManager, FrameLayout renderContainer, String selfLinkerID, AObjectS521S0100000_43 sceneFn) {
        Intrinsics.checkNotNullParameter(liveVideoClientFactoryGetter, "liveVideoClientFactoryGetter");
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
        Intrinsics.checkNotNullParameter(selfLinkerID, "selfLinkerID");
        Intrinsics.checkNotNullParameter(sceneFn, "sceneFn");
        this.a = liveVideoClientFactoryGetter;
        this.b = anchorRtcManager;
        this.c = renderContainer;
        this.d = selfLinkerID;
        this.e = sceneFn;
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = CollectionsKt__CollectionsKt.emptyList();
        this.i = CollectionsKt__CollectionsKt.emptyList();
        this.k = true;
    }
}
