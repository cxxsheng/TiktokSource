package X;

import X.C734800SlH;
import X.InterfaceC734820SlJ;
import Y.AComparatorS70S0000000_17;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.EditBasicUEI;
import com.ss.android.ugc.aweme.property.EditBasicUEIFix;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.state.BoundingViewState;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0300002_17;
import kotlin.jvm.internal.ALambdaS8S0100002_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734790SlG extends GestureDispatcher implements InterfaceC732430ShS<BaseSticker> {
    public final C734710Sl8 s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<BoundingViewState> f2237t;
    public boolean u;
    public boolean v;
    public InterfaceC734850SlM w;
    public long x;
    public BaseSticker y;

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
        LJ();
    }

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
        this.a.LJIILJJIL(null);
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher
    public final boolean LJFF(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return C731840SgV.LIZ(sticker);
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (C0S4R.LIZ() && this.f != null) {
            if (Intrinsics.areEqual(this.w, C731450Sfs.LIZ)) {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
            } else {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX);
            }
        }
        return super.onMove(detector);
    }

    public final boolean LJIJI(BaseSticker baseSticker) {
        InterfaceC734450Ski interfaceC734450Ski;
        List<InterfaceC734450Ski> listLJFF = this.a.LJFF();
        if (listLJFF != null && (interfaceC734450Ski = (InterfaceC734450Ski) CollectionsKt___CollectionsKt.firstOrNull((List) listLJFF)) != null && interfaceC734450Ski.LJIILIIL(baseSticker)) {
            return true;
        }
        this.a.LJIILJJIL(baseSticker);
        if (baseSticker.LJJLI() == 10000) {
            Iterator<T> it = this.a.LJFF().iterator();
            while (it.hasNext()) {
                ((InterfaceC734450Ski) it.next()).LJIILJJIL(baseSticker, false);
            }
        }
        baseSticker.LJLJLJ(this.w.getScene());
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher, X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        BaseSticker baseSticker;
        Intrinsics.checkNotNullParameter(e, "e");
        if (C0S4R.LIZ() && (baseSticker = this.f) != null) {
            if (Intrinsics.areEqual(this.y, baseSticker) && System.currentTimeMillis() - this.x < 500) {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
                BaseSticker baseSticker2 = this.f;
                Intrinsics.checkNotNull(baseSticker2);
                return LJIJI(baseSticker2);
            }
            this.x = System.currentTimeMillis();
            BaseSticker baseSticker3 = this.f;
            this.y = baseSticker3;
            Intrinsics.checkNotNull(baseSticker3);
            return LJIJ(baseSticker3);
        }
        return super.onSingleTapConfirmed(e);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(com.ss.android.ugc.tools.sticker.manager.BaseSticker r5) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C734790SlG.LJIJ(com.ss.android.ugc.tools.sticker.manager.BaseSticker):boolean");
    }

    public final Pair<Float, Float> LJIIZILJ(float f, float f2) {
        float f3;
        Pair<Float, Float> pair = new Pair<>(Float.valueOf(f), Float.valueOf(f2));
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = this.s;
            c734710Sl8.getClass();
            C734720Sl9 c734720Sl9 = c734710Sl8.LIZIZ;
            float f4 = 0.0f;
            if (c734720Sl9 != null) {
                f3 = c734720Sl9.LJI;
            } else {
                f3 = 0.0f;
            }
            Float fValueOf = Float.valueOf(f - f3);
            C734720Sl9 c734720Sl92 = c734710Sl8.LIZIZ;
            if (c734720Sl92 != null) {
                f4 = c734720Sl92.LJII;
            }
            pair = new Pair<>(fValueOf, Float.valueOf(f2 - f4));
        }
        if (!C0S4R.LIZ()) {
            return TuplesKt.to(Float.valueOf(C734770SlE.LIZJ(f, this.c)), Float.valueOf(f2));
        }
        return pair;
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIILL(BaseSticker baseSticker, float f, float f2) {
        BaseSticker sticker = baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if ((!EditBasicUEI.LIZ() || ((Boolean) EditBasicUEIFix.LIZ.getValue()).booleanValue()) && sticker.G) {
            return;
        }
        Pair<Float, Float> pairLJIIZILJ = LJIIZILJ(f, f2);
        float fFloatValue = pairLJIIZILJ.getFirst().floatValue();
        float fFloatValue2 = pairLJIIZILJ.getSecond().floatValue();
        sticker.LJLL(fFloatValue, fFloatValue2);
        if (!(sticker instanceof C733190Sig)) {
            this.a.LJIILIIL(sticker);
            Function1<? super BaseSticker, Unit> function1 = this.i;
            if (function1 != null) {
                function1.invoke(sticker);
            }
        }
        LIZJ(sticker, new ALambdaS8S0100002_17(sticker, fFloatValue, fFloatValue2, 2));
        if (!C734840SlL.LIZ()) {
            return;
        }
        for (InterfaceC734450Ski interfaceC734450Ski : this.a.LJFF()) {
            if (Intrinsics.areEqual(interfaceC734450Ski.LJIIL(sticker), Boolean.TRUE)) {
                interfaceC734450Ski.LJIIJ();
            }
        }
    }

    public final Pair<Float, Float> LJIJJ(float f, float f2, View view) {
        Float fValueOf;
        C734720Sl9 c734720Sl9;
        C734720Sl9 c734720Sl92;
        float f3;
        Pair<Float, Float> pair = new Pair<>(Float.valueOf(f), Float.valueOf(f2));
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = this.s;
            C734720Sl9 c734720Sl93 = c734710Sl8.LIZIZ;
            Float fValueOf2 = null;
            if (c734720Sl93 != null) {
                fValueOf = Float.valueOf(c734720Sl93.LIZ);
            } else {
                fValueOf = null;
            }
            float f4 = 0.0f;
            if (!Intrinsics.areEqual(fValueOf, 0.0f) && (c734720Sl9 = c734710Sl8.LIZIZ) != null && Float.valueOf(c734720Sl9.LIZ) != null) {
                C734720Sl9 c734720Sl94 = c734710Sl8.LIZIZ;
                if (c734720Sl94 != null) {
                    fValueOf2 = Float.valueOf(c734720Sl94.LIZIZ);
                }
                if (!Intrinsics.areEqual(fValueOf2, 0.0f) && (c734720Sl92 = c734710Sl8.LIZIZ) != null && Float.valueOf(c734720Sl92.LIZIZ) != null) {
                    C734720Sl9 c734720Sl95 = c734710Sl8.LIZIZ;
                    if (c734720Sl95 != null) {
                        f3 = c734720Sl95.LIZ;
                        f4 = c734720Sl95.LIZIZ;
                    } else {
                        f3 = 0.0f;
                    }
                    pair = new Pair<>(Float.valueOf(f3 * f), Float.valueOf(f4 * f2));
                } else {
                    throw new IllegalArgumentException("[CoordinateTransformer]canvasHeight is 0");
                }
            } else {
                throw new IllegalArgumentException("[CoordinateTransformer]canvasWidth is 0");
            }
        }
        if (!C0S4R.LIZ()) {
            return TuplesKt.to(Float.valueOf(f * view.getWidth()), Float.valueOf(f2 * view.getHeight()));
        }
        return pair;
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIIJJI(Object obj, float f, float f2) {
        BaseSticker sticker = (BaseSticker) obj;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        boolean z = false;
        if (!this.g) {
            return false;
        }
        if (sticker.LJJLI() == 29) {
            Boolean boolValueOf = null;
            if (sticker instanceof C733190Sig) {
                boolValueOf = Boolean.valueOf(sticker.LJII(f, f2));
            }
            if (C098S.LIZ(boolValueOf)) {
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) this.q, (Iterable) this.r);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listPlus) {
                    if (((BaseSticker) obj2).LJJLI() == 29) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BaseSticker baseSticker = (BaseSticker) it.next();
                    Intrinsics.checkNotNull(baseSticker, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.pixeltemplateresourceslot.PixelTemplateResourceSlot");
                    arrayList2.add(baseSticker);
                }
                for (C733480Sj9 c733480Sj9 : CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS70S0000000_17(4))) {
                    if ((c733480Sj9 instanceof C733190Sig) && c733480Sj9 != null) {
                        if (C733580SjJ.LIZ(f, f2, c733480Sj9.LJJJJLI(), c733480Sj9.LJJJJIZL()) || c733480Sj9.LJII(f, f2)) {
                            this.a.LJIILJJIL(c733480Sj9);
                            if (C0S4R.LIZ()) {
                                LJIJ(c733480Sj9);
                            }
                            if (!C0S4R.LIZ()) {
                                boolean zLJIIL = this.a.LJIIL();
                                StickerHelpBoxView helpBoxView = c733480Sj9.f2231O.LJJIIZ().getHelpBoxView();
                                if (c733480Sj9.L.LIZIZ.isAigcSlot() || zLJIIL) {
                                    z = true;
                                }
                                helpBoxView.LJIJI(z);
                                return true;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        if (!(sticker instanceof C733190Sig)) {
            this.a.LJIILIIL(sticker);
            Function1<? super BaseSticker, Unit> function1 = this.i;
            if (function1 != null) {
                function1.invoke(sticker);
            }
        }
        if (this.b.LJFF && sticker.LJJJJJL().LJIIIIZZ() && (sticker.LJJJJJL().LJIIL(f, f2) || sticker.LJJJJJL().LJIILIIL(f, f2) || sticker.LJJJJJL().LJIIJJI(f, f2) || sticker.LJJJJJL().LJIILL(f, f2) || sticker.LJII(f, f2))) {
            return true;
        }
        if (C0S4R.LIZ()) {
            if (Intrinsics.areEqual(this.y, sticker) && System.currentTimeMillis() - this.x < 500) {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
                LJIJI(sticker);
                return true;
            }
            this.x = System.currentTimeMillis();
            this.y = sticker;
            return LJIJ(sticker);
        }
        if (!sticker.LJJJJJL().LJIIIIZZ() && !sticker.LJJJJJL().LJIIJ()) {
            return LJIJ(sticker);
        }
        LJIJI(sticker);
        return true;
    }

    public final Pair<Float, Float> LJIJJLI(BaseSticker baseSticker, float f, float f2, ViewGroup viewGroup) {
        Float fValueOf;
        C734720Sl9 c734720Sl9;
        C734720Sl9 c734720Sl92;
        float f3;
        Float fValueOf2;
        C734720Sl9 c734720Sl93;
        C734720Sl9 c734720Sl94;
        float f4;
        Pair<Float, Float> pair = new Pair<>(Float.valueOf(f), Float.valueOf(f2));
        if (C0S4R.LIZ()) {
            float f5 = 0.0f;
            Float fValueOf3 = null;
            if (baseSticker.LJIJJLI()) {
                C734710Sl8 c734710Sl8 = this.s;
                C734720Sl9 c734720Sl95 = c734710Sl8.LIZIZ;
                if (c734720Sl95 != null) {
                    fValueOf2 = Float.valueOf(c734720Sl95.LIZJ);
                } else {
                    fValueOf2 = null;
                }
                if (!Intrinsics.areEqual(fValueOf2, 0.0f) && (c734720Sl93 = c734710Sl8.LIZIZ) != null && Float.valueOf(c734720Sl93.LIZJ) != null) {
                    C734720Sl9 c734720Sl96 = c734710Sl8.LIZIZ;
                    if (c734720Sl96 != null) {
                        fValueOf3 = Float.valueOf(c734720Sl96.LIZLLL);
                    }
                    if (!Intrinsics.areEqual(fValueOf3, 0.0f) && (c734720Sl94 = c734710Sl8.LIZIZ) != null && Float.valueOf(c734720Sl94.LIZLLL) != null) {
                        C734720Sl9 c734720Sl97 = c734710Sl8.LIZIZ;
                        if (c734720Sl97 != null) {
                            f4 = c734720Sl97.LIZJ;
                            f5 = c734720Sl97.LIZLLL;
                        } else {
                            f4 = 0.0f;
                        }
                        pair = new Pair<>(Float.valueOf(f / f4), Float.valueOf(f2 / f5));
                    } else {
                        throw new IllegalArgumentException("[CoordinateTransformer]canvasHeight is 0");
                    }
                } else {
                    throw new IllegalArgumentException("[CoordinateTransformer]canvasWidth is 0");
                }
            } else {
                C734710Sl8 c734710Sl82 = this.s;
                C734720Sl9 c734720Sl98 = c734710Sl82.LIZIZ;
                if (c734720Sl98 != null) {
                    fValueOf = Float.valueOf(c734720Sl98.LIZ);
                } else {
                    fValueOf = null;
                }
                if (!Intrinsics.areEqual(fValueOf, 0.0f) && (c734720Sl9 = c734710Sl82.LIZIZ) != null && Float.valueOf(c734720Sl9.LIZ) != null) {
                    C734720Sl9 c734720Sl99 = c734710Sl82.LIZIZ;
                    if (c734720Sl99 != null) {
                        fValueOf3 = Float.valueOf(c734720Sl99.LIZIZ);
                    }
                    if (!Intrinsics.areEqual(fValueOf3, 0.0f) && (c734720Sl92 = c734710Sl82.LIZIZ) != null && Float.valueOf(c734720Sl92.LIZIZ) != null) {
                        C734720Sl9 c734720Sl910 = c734710Sl82.LIZIZ;
                        if (c734720Sl910 != null) {
                            f3 = c734720Sl910.LIZ;
                            f5 = c734720Sl910.LIZIZ;
                        } else {
                            f3 = 0.0f;
                        }
                        pair = new Pair<>(Float.valueOf(f / f3), Float.valueOf(f2 / f5));
                    } else {
                        throw new IllegalArgumentException("[CoordinateTransformer]canvasHeight is 0");
                    }
                } else {
                    throw new IllegalArgumentException("[CoordinateTransformer]canvasWidth is 0");
                }
            }
        }
        if (!C0S4R.LIZ()) {
            C736350Snm.LIZ.getClass();
            return TuplesKt.to(Float.valueOf(f / C736350Snm.LJ(viewGroup)), Float.valueOf(f2 / C736350Snm.LIZJ(viewGroup)));
        }
        return pair;
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIIZZ(BaseSticker baseSticker, float f, float f2, float f3, float f4) {
        BaseSticker sticker = baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if ((!EditBasicUEI.LIZ() || ((Boolean) EditBasicUEIFix.LIZ.getValue()).booleanValue()) && sticker.G && !sticker.a.LJJIJLIJ) {
            return;
        }
        Pair<Float, Float> pairLJIIZILJ = LJIIZILJ(f3, f4);
        float fFloatValue = pairLJIIZILJ.getFirst().floatValue();
        float fFloatValue2 = pairLJIIZILJ.getSecond().floatValue();
        LIZJ(sticker, new ALambdaS8S0100002_17(sticker, fFloatValue, fFloatValue2, 1));
        sticker.LJZI(fFloatValue, fFloatValue2);
    }

    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        if (this.g) {
            Pair<Float, Float> pairLJIIZILJ = LJIIZILJ(f, f2);
            float fFloatValue = pairLJIIZILJ.getFirst().floatValue();
            float fFloatValue2 = pairLJIIZILJ.getSecond().floatValue();
            List listReversed = CollectionsKt___CollectionsKt.reversed(this.r);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listReversed) {
                if (((BaseSticker) obj).LJII(i, i2)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BaseSticker baseStickerLJIILLIIL = LJIILLIIL((BaseSticker) it.next(), i, i2, fFloatValue, fFloatValue2);
                if (baseStickerLJIILLIIL != null) {
                    return baseStickerLJIILLIIL;
                }
            }
            List<BaseSticker> list = this.q;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!(next instanceof C733190Sig)) {
                    arrayList2.add(next);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                BaseSticker baseStickerLJIILLIIL2 = LJIILLIIL((BaseSticker) it3.next(), i, i2, fFloatValue, fFloatValue2);
                if (baseStickerLJIILLIIL2 != null) {
                    return baseStickerLJIILLIIL2;
                }
            }
            Iterator it4 = CollectionsKt___CollectionsKt.reversed(this.r).iterator();
            while (it4.hasNext()) {
                BaseSticker baseStickerLJIILLIIL3 = LJIILLIIL((BaseSticker) it4.next(), i, i2, fFloatValue, fFloatValue2);
                if (baseStickerLJIILLIIL3 != null && (function2 == null || !((Boolean) function2.invoke(this.c, baseStickerLJIILLIIL3)).booleanValue())) {
                    return baseStickerLJIILLIIL3;
                }
            }
            List<BaseSticker> list2 = this.q;
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = ((ArrayList) list2).iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (next2 instanceof C733190Sig) {
                    arrayList3.add(next2);
                }
            }
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                BaseSticker baseStickerLJIILLIIL4 = LJIILLIIL((BaseSticker) it6.next(), i, i2, fFloatValue, fFloatValue2);
                if (baseStickerLJIILLIIL4 != null) {
                    return baseStickerLJIILLIIL4;
                }
            }
        }
        return null;
    }

    public final BaseSticker LJIILLIIL(BaseSticker baseSticker, int i, int i2, float f, float f2) {
        int iIntValue;
        RectF rectFInvoke;
        String stickerId;
        C733480Sj9 c733480Sj9;
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        boolean z = true;
        int iIntValue2 = -1;
        if (C0S4R.LIZ()) {
            float f3 = i2;
            float fLJFF = i - this.s.LJFF();
            Function0<Integer> function0 = this.b.LJI;
            if (function0 != null) {
                iIntValue2 = function0.invoke().intValue();
            }
            if (!baseSticker.LJLI() || !baseSticker.LJLJJI(iIntValue2)) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[GestureDispatcher:findTarget] sticker: ");
            sb.append(baseSticker);
            sb.append(", isStickerTimeInvalid: ");
            sb.append(z);
            sb.append(", curTime: ");
            sb.append(iIntValue2);
            sb.append(", startTime: ");
            sb.append(baseSticker.LJJJLZIJ());
            sb.append(", endTime: ");
            sb.append(baseSticker.LJJIIZI());
            sb.append(", uiStartTime: ");
            sb.append(baseSticker.LJJLIIIJ());
            sb.append(", uiEndTime: ");
            sb.append(baseSticker.LJJLIIIIJ());
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            if ((iIntValue2 < 0 || !z) && ((!(baseSticker instanceof C733190Sig) || baseSticker.LJLIL()) && baseSticker.l && baseSticker.LJLJI() && this.s.LJI(baseSticker, fLJFF, f3))) {
                return baseSticker;
            }
            return null;
        }
        Function0<Integer> function02 = this.b.LJI;
        if (function02 != null) {
            iIntValue = function02.invoke().intValue();
        } else {
            iIntValue = -1;
        }
        if (!baseSticker.LJLI() || !baseSticker.LJLJJI(iIntValue)) {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[GestureDispatcher:findTarget] sticker: ");
        sb2.append(baseSticker);
        sb2.append(", isStickerTimeInvalid: ");
        sb2.append(z);
        sb2.append(", curTime: ");
        sb2.append(iIntValue);
        sb2.append(", startTime: ");
        sb2.append(baseSticker.LJJJLZIJ());
        sb2.append(", endTime: ");
        sb2.append(baseSticker.LJJIIZI());
        sb2.append(", uiStartTime: ");
        sb2.append(baseSticker.LJJLIIIJ());
        sb2.append(", uiEndTime: ");
        sb2.append(baseSticker.LJJLIIIIJ());
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        if (iIntValue < 0 || !z || (!this.u && !this.v)) {
            C736370Sno c736370Sno = this.b;
            Function2<BaseSticker, Integer, RectF> function2 = c736370Sno.LJIIIIZZ;
            if (function2 != null) {
                Function0<Integer> function03 = c736370Sno.LJI;
                if (function03 != null) {
                    iIntValue2 = function03.invoke().intValue();
                }
                rectFInvoke = function2.invoke(baseSticker, Integer.valueOf(iIntValue2));
            } else {
                rectFInvoke = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[GestureDispatcher:findTarget] sticker: ");
            sb3.append(baseSticker);
            sb3.append(", realX: ");
            sb3.append(f);
            sb3.append(", realY: ");
            sb3.append(f2);
            sb3.append(", rect: ");
            sb3.append(rectFInvoke);
            C737430SpW.LIZ(StringBuilderCache.release(sb3));
            if ((baseSticker instanceof C733480Sj9) && (c733480Sj9 = (C733480Sj9) baseSticker) != null && (c0sfo = c733480Sj9.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
                stickerId = infoStickerBizModel.getStickerId();
            } else {
                stickerId = null;
            }
            if (Intrinsics.areEqual(stickerId, AnonymousClass0108.LIZ())) {
                float f4 = i;
                Pair<Float, Float> pairLJIIZILJ = LJIIZILJ(f4, f4);
                float fFloatValue = pairLJIIZILJ.getFirst().floatValue();
                float fFloatValue2 = pairLJIIZILJ.getSecond().floatValue();
                if (rectFInvoke != null) {
                    rectFInvoke.left /= 1.2f;
                    rectFInvoke.right *= 1.2f;
                    rectFInvoke.top /= 1.2f;
                    rectFInvoke.bottom *= 1.2f;
                    if (baseSticker.LJJLJLI(fFloatValue, fFloatValue2, rectFInvoke) && baseSticker != null) {
                        return baseSticker;
                    }
                }
            } else if (rectFInvoke != null) {
                if (baseSticker.LJJLL(i, i2, rectFInvoke, this.a)) {
                    return baseSticker;
                }
            } else if (baseSticker.LJJLJ(i, i2, f, f2, this.a)) {
                return baseSticker;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C734790SlG(C736360Snn stickerManager, C736370Sno config, StickerContainer stickerContainer, C734710Sl8 coordinateTransformer, C735840Smx boundingBoxView, MutableLiveData boundingVisibilityState) {
        super(stickerManager, config, stickerContainer);
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        Intrinsics.checkNotNullParameter(boundingBoxView, "boundingBoxView");
        Intrinsics.checkNotNullParameter(boundingVisibilityState, "boundingVisibilityState");
        this.s = coordinateTransformer;
        this.f2237t = boundingVisibilityState;
        this.u = true;
        this.w = C731450Sfs.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, X.0SlH] */
    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, final boolean z) {
        float f7;
        BaseSticker baseSticker2;
        float f8 = f6;
        final BaseSticker sticker = baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniGestureDispatcher:onTwoFingersAction] target: ");
        sb.append(sticker);
        sb.append(", canMove: ");
        sb.append(LIZIZ());
        sb.append(", dx: ");
        sb.append(f3);
        sb.append(", dy: ");
        sb.append(f4);
        sb.append(", dScale:");
        sb.append(f5);
        sb.append(", dRotation: ");
        sb.append(f8);
        sb.append(", isEnd: ");
        sb.append(z);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        List<InterfaceC734820SlJ> list = this.e;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                if (!interfaceC734820SlJ.LJIIJJI(sticker) && interfaceC734820SlJ.LJIIL(sticker, f5, f8)) {
                    return false;
                }
            }
        }
        this.k = true;
        ViewGroup viewGroup = null;
        if (!this.a.LJIILL()) {
            InterfaceC734430Skg interfaceC734430Skg = this.a;
            if (sticker.LJJLI() != 29 && !sticker.a.LJJIJLIJ) {
                baseSticker2 = null;
            } else {
                baseSticker2 = sticker;
            }
            interfaceC734430Skg.LJIILJJIL(baseSticker2);
        }
        float f9 = 0.0f;
        if (!sticker.n) {
            f8 = 0.0f;
        }
        Pair<Float, Float> pairLJIIZILJ = LJIIZILJ(f, f2);
        final float fFloatValue = pairLJIIZILJ.getFirst().floatValue();
        final float fFloatValue2 = pairLJIIZILJ.getSecond().floatValue();
        Pair<Float, Float> pairLJIJJ = LJIJJ(f3, f4, touchLayer);
        float fFloatValue3 = pairLJIJJ.getFirst().floatValue();
        float fFloatValue4 = pairLJIJJ.getSecond().floatValue();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C734800SlH(fFloatValue3, fFloatValue4, f5, f8);
        if (this.h) {
            LIZJ(sticker, new Function1<InterfaceC734820SlJ, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.infini.gesture.InfiniGestureDispatcher$onTwoFingersAction$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v2, types: [T, X.0SlH] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC734820SlJ interfaceC734820SlJ2) {
                    InterfaceC734820SlJ it2 = interfaceC734820SlJ2;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    BaseSticker baseSticker3 = sticker;
                    int i = this.d;
                    C734800SlH c734800SlH = objectRef.element;
                    ?? LIZLLL = it2.LIZLLL(baseSticker3, i, c734800SlH.LIZ, c734800SlH.LIZIZ, fFloatValue, fFloatValue2, c734800SlH.LIZJ, c734800SlH.LIZLLL, z);
                    if (LIZLLL != 0) {
                        objectRef.element = LIZLLL;
                    }
                    return Unit.INSTANCE;
                }
            });
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onMove] target: ");
            sb2.append(sticker);
            sb2.append(", intercept: ");
            sb2.append(objectRef.element);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
        }
        C734800SlH c734800SlH = (C734800SlH) objectRef.element;
        float f10 = c734800SlH.LIZ;
        float f11 = c734800SlH.LIZIZ;
        ViewParent parent = sticker.LJJJJJL().getContentView().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        }
        Pair<Float, Float> pairLJIJJLI = LJIJJLI(sticker, f10, f11, viewGroup);
        float fFloatValue5 = pairLJIJJLI.getFirst().floatValue();
        float fFloatValue6 = pairLJIJJLI.getSecond().floatValue();
        C733290Siq c733290Siq = sticker.a;
        boolean z2 = c733290Siq.LJJIIJZLJL;
        if (!z2) {
            fFloatValue5 = 0.0f;
        }
        boolean z3 = c733290Siq.LJJIIZ;
        if (!z3) {
            fFloatValue6 = 0.0f;
        }
        if (z2) {
            f7 = ((C734800SlH) objectRef.element).LIZ;
        } else {
            f7 = 0.0f;
        }
        if (z3) {
            f9 = ((C734800SlH) objectRef.element).LIZIZ;
        }
        C734800SlH c734800SlH2 = (C734800SlH) objectRef.element;
        sticker.LJZ(fFloatValue5, fFloatValue6, f7, f9, c734800SlH2.LIZLLL, c734800SlH2.LIZJ, z);
        if (C0S4R.LIZ()) {
            if (Intrinsics.areEqual(this.w, C731450Sfs.LIZ)) {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
            } else {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, X.0SlH] */
    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        BaseSticker baseSticker2;
        float f9 = f8;
        BaseSticker sticker = baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniGestureDispatcher:onSingleFingerAction] target: ");
        sb.append(sticker);
        sb.append(", canMove: ");
        sb.append(LIZIZ());
        sb.append(", dx: ");
        sb.append(f5);
        sb.append(", dy: ");
        sb.append(f6);
        sb.append(" dScale:");
        sb.append(f7);
        sb.append(" dRotation:");
        sb.append(f9);
        sb.append(" enableInterceptor:");
        sb.append(this.h);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (!this.g) {
            return false;
        }
        if (this.d == 1) {
            List<InterfaceC734820SlJ> list = this.e;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                    if (!interfaceC734820SlJ.LJIIJJI(sticker) && interfaceC734820SlJ.LJIIL(sticker, f7, f9)) {
                        return false;
                    }
                }
            }
        }
        if (!sticker.n) {
            f9 = 0.0f;
        }
        Pair<Float, Float> pairLJIIZILJ = LJIIZILJ(f3, f4);
        float fFloatValue = pairLJIIZILJ.getFirst().floatValue();
        float fFloatValue2 = pairLJIIZILJ.getSecond().floatValue();
        Pair<Float, Float> pairLJIJJ = LJIJJ(f5, f6, touchLayer);
        float fFloatValue3 = pairLJIJJ.getFirst().floatValue();
        float fFloatValue4 = pairLJIJJ.getSecond().floatValue();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C734800SlH(fFloatValue3, fFloatValue4, f7, f9);
        boolean zLJIILL = sticker.LJJJJJL().LJIILL(f, f2);
        if (this.d == -1) {
            this.d = zLJIILL ? 1 : 0;
        }
        if (this.h) {
            sticker = sticker;
            LIZJ(sticker, new ALambdaS0S0300002_17(sticker, (BaseSticker) this, (C734790SlG) objectRef, (Ref.ObjectRef<C734800SlH>) fFloatValue, fFloatValue2, Float.MIN_VALUE));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onMove] target: ");
            sb2.append(sticker);
            sb2.append(", intercept: ");
            sb2.append(objectRef.element);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
        }
        if (C0S4R.LIZ()) {
            if (Intrinsics.areEqual(this.w, C731450Sfs.LIZ)) {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
            } else {
                this.f2237t.postValue(BoundingViewState.HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX);
            }
        }
        this.k = true;
        ViewGroup viewGroup = null;
        if (!this.a.LJIILL()) {
            InterfaceC734430Skg interfaceC734430Skg = this.a;
            if (sticker.LJJLI() != 29 && !sticker.a.LJJIJLIJ) {
                baseSticker2 = null;
            } else {
                baseSticker2 = sticker;
            }
            interfaceC734430Skg.LJIILJJIL(baseSticker2);
        }
        C734800SlH c734800SlH = (C734800SlH) objectRef.element;
        float f10 = c734800SlH.LIZ;
        float f11 = c734800SlH.LIZIZ;
        ViewParent parent = sticker.LJJJJJL().getContentView().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        }
        Pair<Float, Float> pairLJIJJLI = LJIJJLI(sticker, f10, f11, viewGroup);
        float fFloatValue5 = pairLJIJJLI.getFirst().floatValue();
        float fFloatValue6 = pairLJIJJLI.getSecond().floatValue();
        int i = this.d;
        C734800SlH c734800SlH2 = (C734800SlH) objectRef.element;
        float f12 = c734800SlH2.LIZ;
        float f13 = c734800SlH2.LIZIZ;
        if (StickerHelpBoxBtnOpt.LIZ()) {
            f9 = ((C734800SlH) objectRef.element).LIZLLL;
        }
        sticker.LJLLLL(i, fFloatValue5, fFloatValue6, f12, f13, f9, f7, z);
        if (z) {
            this.d = -1;
        }
        return true;
    }
}
