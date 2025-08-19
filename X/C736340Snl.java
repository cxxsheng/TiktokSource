package X;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.gesture.GestureDispatcher;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736340Snl implements InterfaceC733950Sju {
    public final StickerContainer LIZ;
    public final int LIZIZ;
    public final C736360Snn LIZJ;
    public final C734710Sl8 LIZLLL;
    public C736370Sno LJ;
    public final Set<InterfaceC736600SoB> LJFF;
    public GestureDispatcher LJI;

    @Override // X.InterfaceC733950Sju
    public final C733920Sjr LIZ() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final Boolean LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final Boolean LIZJ() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final C733910Sjq LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final C733920Sjr LJ() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final Boolean LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIILJJIL(InterfaceC734850SlM scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIJJLI() {
        return true;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIL(boolean z) {
    }

    @Override // X.InterfaceC733950Sju
    public final InterfaceC734850SlM LJJIFFI() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIIZ(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJIIJI(boolean z) {
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJLIJ(boolean z) {
    }

    @Override // X.InterfaceC733950Sju
    public final BaseSticker LJJJI() {
        return null;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJIZL() {
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJJJJ() {
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJJL(boolean z) {
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJLL() {
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJZI(boolean z) {
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC733950Sju
    public final C736360Snn LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC733950Sju
    public final C734710Sl8 LJJIIZI() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC733950Sju
    public final C736370Sno getConfig() {
        return this.LJ;
    }

    @Override // X.InterfaceC733950Sju
    public final StickerContainer getContainer() {
        return this.LIZ;
    }

    @Override // X.InterfaceC733950Sju
    public final List<InterfaceC734450Ski> LJFF() {
        return new ArrayList();
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJII() {
        return Ed(null);
    }

    @Override // X.InterfaceC733950Sju
    public final ViewGroup LJIJJ() {
        return this.LIZ.getMStickerLayer();
    }

    @Override // X.InterfaceC733950Sju
    public final MutableLiveData LJJJJL() {
        return new MutableLiveData();
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJZ() {
        this.LIZJ.LJ();
    }

    @Override // X.InterfaceC733950Sju
    public final List<BaseSticker> LJLLI() {
        return this.LIZJ.LIZLLL.LIZJ;
    }

    @Override // X.InterfaceC733950Sju
    public final InterfaceC2312851FYi LJJIZ() {
        GestureDispatcher gestureDispatcher = this.LJI;
        if (gestureDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDispatcher");
            return null;
        }
        return gestureDispatcher;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean Qe() {
        GestureDispatcher gestureDispatcher = this.LJI;
        if (gestureDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDispatcher");
            gestureDispatcher = null;
        }
        return gestureDispatcher.k;
    }

    @Override // X.InterfaceC733950Sju
    public final void destroy() {
        FrameLayout mStickerLayer = this.LIZ.getMStickerLayer();
        C736350Snm.LIZ.getClass();
        C736350Snm.LJIIZILJ(mStickerLayer);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJLIIL() {
        Iterator it = ((ArrayList) this.LIZJ.LIZLLL.LIZJ).iterator();
        while (it.hasNext()) {
            ((BaseSticker) it.next()).LLF(1.0f);
        }
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJIILL() {
        List<BaseSticker> list = this.LIZJ.LIZLLL.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (true ^ ((BaseSticker) next).LJJIJIIJIL()) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() < this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final C736210SnY LJJ() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ.getMStickerLayer(), iArr);
        return new C736210SnY(this.LIZ.getMStickerLayer().getWidth(), this.LIZ.getMStickerLayer().getHeight(), iArr);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIJI() {
        int iIntValue;
        boolean z;
        boolean z2;
        Function0<Integer> function0 = this.LJ.LJI;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        List<BaseSticker> list = this.LIZJ.LIZLLL.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            BaseSticker baseSticker = (BaseSticker) next;
            if ((!baseSticker.LJJJJL() && baseSticker.w) || (baseSticker.v && baseSticker.LJLIL())) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BaseSticker baseSticker2 = (BaseSticker) it2.next();
            if (baseSticker2.LJJIIZI() == 0 || (baseSticker2.LJJJLZIJ() <= iIntValue && baseSticker2.LJJIIZI() + 1 >= iIntValue)) {
                z2 = true;
            } else {
                z2 = false;
            }
            baseSticker2.LLIIIZ(z2);
        }
        if (this.LJ.LJIILJJIL) {
            Iterator it3 = ((ArrayList) this.LIZJ.LIZLLL.LIZJ).iterator();
            while (it3.hasNext()) {
                BaseSticker baseSticker3 = (BaseSticker) it3.next();
                if (baseSticker3.LJJIIZI() == 0 || (baseSticker3.LJJJLZIJ() <= iIntValue && baseSticker3.LJJIIZI() + 1 >= iIntValue)) {
                    z = true;
                } else {
                    z = false;
                }
                baseSticker3.LLIFFJFJJ(Boolean.valueOf(z));
            }
        }
    }

    public /* synthetic */ C736340Snl(StickerContainer stickerContainer) {
        this(stickerContainer, 30);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIILIIL(BaseSticker baseSticker) {
        this.LIZJ.LJI(baseSticker);
    }

    @Override // X.InterfaceC733950Sju
    public final List<BaseSticker> LJJIIJZLJL(int i) {
        return this.LIZJ.LIZLLL(i);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJ(BaseSticker baseSticker) {
        this.LIZJ.LJIIIZ(baseSticker);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJI(InterfaceC736600SoB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((HashSet) this.LJFF).add(listener);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIIJJI(InterfaceC736600SoB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((HashSet) this.LJFF).remove(listener);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIJ(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZJ.LIZ(sticker, null, null);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIII(boolean z) {
        GestureDispatcher gestureDispatcher = this.LJI;
        if (gestureDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDispatcher");
            gestureDispatcher = null;
        }
        gestureDispatcher.g = z;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJ(Function0<? extends RectF> canvasRect) {
        Intrinsics.checkNotNullParameter(canvasRect, "canvasRect");
        this.LIZ.LJ(canvasRect);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJIL(boolean z) {
        GestureDispatcher gestureDispatcher = this.LJI;
        if (gestureDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDispatcher");
            gestureDispatcher = null;
        }
        gestureDispatcher.h = z;
        LJII();
    }

    @Override // X.InterfaceC733950Sju
    public final boolean Ed(BaseSticker baseSticker) {
        boolean zLJIILJJIL = this.LIZJ.LJIILJJIL(baseSticker);
        Iterator it = ((HashSet) this.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC736600SoB) it.next()).LJLLLLLL();
        }
        return zLJIILJJIL;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJL(int i) {
        Iterator<BaseSticker> it = this.LIZJ.LIZLLL(i).iterator();
        while (it.hasNext()) {
            LJIIZILJ(it.next());
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJI(InterfaceC734450Ski listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C736360Snn c736360Snn = this.LIZJ;
        c736360Snn.getClass();
        ((ArrayList) c736360Snn.LJ).remove(listener);
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJJLI(InterfaceC734450Ski listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C736360Snn c736360Snn = this.LIZJ;
        c736360Snn.getClass();
        if (!((ArrayList) c736360Snn.LJ).contains(listener)) {
            ((ArrayList) c736360Snn.LJ).add(listener);
        }
    }

    public final void LJJJZ(C0SEH interceptor) {
        C0SEH c0seh;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        C736360Snn c736360Snn = this.LIZJ;
        c736360Snn.getClass();
        C736640SoF c736640SoF = c736360Snn.LIZIZ;
        c736640SoF.getClass();
        C0SEH c0seh2 = c736640SoF.LIZIZ;
        if (c0seh2 != null) {
            c0seh2.LIZ = interceptor;
            c0seh = c0seh2.LIZ;
        } else {
            c0seh = null;
        }
        c736640SoF.LIZIZ = c0seh;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJIIZILJ(BaseSticker baseSticker) {
        this.LIZJ.LJI(baseSticker);
        Iterator it = ((HashSet) this.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC736600SoB) it.next()).LJZL(0, baseSticker, "");
        }
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJI(List<Integer> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        List<BaseSticker> list = this.LIZJ.LIZLLL.LIZJ;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (types.contains(Integer.valueOf(((BaseSticker) it.next()).LJJLI()))) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final boolean LJJII(int i) {
        List<BaseSticker> list = this.LIZJ.LIZLLL.LIZJ;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((BaseSticker) it.next()).LJJLI() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC733950Sju
    public final List<BaseSticker> LJJJJ(Set<Integer> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        List<BaseSticker> list = this.LIZJ.LIZLLL.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (types.contains(Integer.valueOf(((BaseSticker) next).LJJLI()))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJJLZIJ(BaseSticker baseSticker) {
        Iterator it = ((ArrayList) this.LIZJ.LIZLLL.LIZJ).iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker2 = (BaseSticker) it.next();
            if (Intrinsics.areEqual(baseSticker2, baseSticker)) {
                baseSticker2.LLF(1.0f);
            } else {
                baseSticker2.LLF(0.5f);
            }
        }
    }

    public final void LJJL(Pair<Integer, Integer> containerWH) {
        Intrinsics.checkNotNullParameter(containerWH, "containerWH");
        FrameLayout mStickerLayer = this.LIZ.getMStickerLayer();
        mStickerLayer.measure(View.MeasureSpec.makeMeasureSpec(containerWH.getFirst().intValue(), 1073741824), View.MeasureSpec.makeMeasureSpec(containerWH.getSecond().intValue(), 1073741824));
        mStickerLayer.layout(0, 0, containerWH.getFirst().intValue(), containerWH.getSecond().intValue());
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIL(BaseSticker baseSticker, int i) {
        this.LIZJ.LJI(baseSticker);
        Iterator it = ((HashSet) this.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC736600SoB) it.next()).LJZL(i, baseSticker, "");
        }
    }

    @Override // X.InterfaceC733950Sju
    public final void LJJIJIIJIL(C736370Sno config, StickerContainer stickerContainer) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = config;
        this.LIZ.LIZ(this.LIZJ, config);
        C736360Snn c736360Snn = this.LIZJ;
        ViewGroup viewGroup = config.LIZLLL;
        if (viewGroup == null) {
            viewGroup = this.LIZ;
        }
        GestureDispatcher gestureDispatcher = new GestureDispatcher(c736360Snn, config, viewGroup);
        this.LJI = gestureDispatcher;
        gestureDispatcher.i = config.LIZJ;
        this.LIZ.LIZJ(this.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C736340Snl(StickerContainer stickerContainer, int i) {
        Intrinsics.checkNotNullParameter(stickerContainer, "stickerContainer");
        this.LIZ = stickerContainer;
        this.LIZIZ = i;
        this.LIZJ = new C736360Snn("");
        this.LIZLLL = new C734710Sl8(stickerContainer);
        boolean z = false;
        this.LJ = new C736370Sno(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 524287);
        this.LJFF = new HashSet();
    }
}
