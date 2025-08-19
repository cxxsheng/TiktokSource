package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736360Snn implements InterfaceC734430Skg {
    public final String LIZ;
    public final C736640SoF LIZIZ;
    public InterfaceC736630SoE LIZJ;
    public final C736380Snp LIZLLL;
    public final List<InterfaceC734450Ski> LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC734430Skg
    public final boolean LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC734430Skg
    public final boolean LIZJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC734430Skg
    public final List<InterfaceC734450Ski> LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC734430Skg
    public final boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC734430Skg
    public final boolean LJIIL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC734430Skg
    public final boolean LJIILL() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC734430Skg
    public final List<BaseSticker> LJLLI() {
        return this.LIZLLL.LIZJ;
    }

    public final void LJ() {
        C736380Snp c736380Snp = this.LIZLLL;
        Iterator it = ((ArrayList) c736380Snp.LIZJ).iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            InterfaceC736630SoE interfaceC736630SoE = c736380Snp.LIZIZ;
            if (interfaceC736630SoE != null) {
                interfaceC736630SoE.LJ(baseSticker, c736380Snp.LIZ);
            }
        }
        ((ArrayList) c736380Snp.LIZJ).clear();
    }

    public final void LJII(InterfaceC736630SoE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        C736380Snp c736380Snp = this.LIZLLL;
        c736380Snp.getClass();
        c736380Snp.LIZIZ = listener;
    }

    public C736360Snn(String packUuid) {
        C0SEH c0seh;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.LIZ = packUuid;
        C736640SoF c736640SoF = new C736640SoF();
        this.LIZIZ = c736640SoF;
        this.LIZLLL = new C736380Snp(packUuid);
        this.LJ = new ArrayList();
        C0SEH c0seh2 = new C0SEH() { // from class: X.0SEK
            @Override // X.C0SEH
            public final int LIZ(BaseSticker sticker, List<? extends BaseSticker> stickers) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickers, "stickers");
                int iLIZ = super.LIZ(sticker, stickers);
                if (iLIZ == -2) {
                    return iLIZ;
                }
                int i = 0;
                for (BaseSticker baseSticker : stickers) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (baseSticker.LJJJ() > sticker.LJJJ()) {
                        return i;
                    }
                    i = i2;
                }
                return ((ArrayList) stickers).size();
            }
        };
        C0SEH c0seh3 = c736640SoF.LIZIZ;
        if (c0seh3 != null) {
            c0seh3.LIZ = c0seh2;
            c0seh = c0seh3.LIZ;
        } else {
            c0seh = null;
        }
        c736640SoF.LIZIZ = c0seh;
    }

    public final List<BaseSticker> LIZLLL(int i) {
        List<BaseSticker> list = this.LIZLLL.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (BaseSticker baseSticker : list) {
            if (baseSticker.LJJLI() == i) {
                arrayList.add(baseSticker);
            }
        }
        return arrayList;
    }

    public final boolean LJI(BaseSticker baseSticker) {
        boolean zRemove = false;
        if (baseSticker == null) {
            return false;
        }
        C736380Snp c736380Snp = this.LIZLLL;
        c736380Snp.getClass();
        if (((ArrayList) c736380Snp.LIZJ).contains(baseSticker)) {
            zRemove = ((ArrayList) c736380Snp.LIZJ).remove(baseSticker);
        }
        InterfaceC736630SoE interfaceC736630SoE = this.LIZJ;
        if (interfaceC736630SoE != null) {
            interfaceC736630SoE.LJ(baseSticker, this.LIZ);
        }
        return zRemove;
    }

    public final void LJIIIZ(BaseSticker baseSticker) {
        if (!C0S4R.LIZ()) {
            List<BaseSticker> list = this.LIZLLL.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (BaseSticker baseSticker2 : list) {
                if (Intrinsics.areEqual(baseSticker2, baseSticker)) {
                    arrayList.add(baseSticker2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((BaseSticker) it.next()).LJJJJJL().LJJ();
            }
        }
    }

    @Override // X.InterfaceC734430Skg
    public final boolean LJIILJJIL(BaseSticker baseSticker) {
        if (C0S4R.LIZ()) {
            return false;
        }
        List<BaseSticker> list = this.LIZLLL.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (BaseSticker baseSticker2 : list) {
            if (true ^ Intrinsics.areEqual(baseSticker2, baseSticker)) {
                arrayList.add(baseSticker2);
            }
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            BaseSticker baseSticker3 = (BaseSticker) it.next();
            if (baseSticker3.LJLIL() || baseSticker3.LJJJJJL().LJIIJ()) {
                baseSticker3.LLFF(false);
                z = true;
            }
            baseSticker3.LJJJJJL().hideBubble();
            baseSticker3.LJLIIL();
        }
        return z;
    }

    public final void LJIIJ(BaseSticker sticker) {
        int iLIZJ;
        int iNextIndex;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C736380Snp c736380Snp = this.LIZLLL;
        c736380Snp.getClass();
        int iLIZ = c736380Snp.LIZ(sticker.LJJJ());
        c736380Snp.LIZIZ();
        int iIndexOf = ((ArrayList) c736380Snp.LIZJ).indexOf(sticker);
        ArrayList arrayList = (ArrayList) c736380Snp.LIZJ;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            iLIZJ = -1;
            if (listIterator.hasPrevious()) {
                if (sticker.LJJJ() == ((BaseSticker) listIterator.previous()).LJJJ()) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerLayerController:moveStickerToLayerTop] originIndex: ");
        sb.append(iIndexOf);
        sb.append(", targetIndex: ");
        sb.append(iNextIndex);
        sb.append(", curStickerTopLayer: ");
        sb.append(iLIZ);
        sb.append(", stickerSubLayer: ");
        sb.append(sticker.r);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        InterfaceC736630SoE interfaceC736630SoE = c736380Snp.LIZIZ;
        if (interfaceC736630SoE != null) {
            iLIZJ = interfaceC736630SoE.LIZJ((BaseSticker) ((ArrayList) c736380Snp.LIZJ).get(iNextIndex), c736380Snp.LIZ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[StickerLayerController:moveStickerToLayerTop] targetViewIndex: ");
        sb2.append(iLIZJ);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        ((ArrayList) c736380Snp.LIZJ).remove(sticker);
        ((ArrayList) c736380Snp.LIZJ).add(iNextIndex, sticker);
        InterfaceC736630SoE interfaceC736630SoE2 = c736380Snp.LIZIZ;
        if (interfaceC736630SoE2 != null) {
            interfaceC736630SoE2.LIZLLL(iLIZJ, sticker, c736380Snp.LIZ);
        }
        C736380Snp.LIZJ(sticker, iLIZ + 1);
    }

    @Override // X.InterfaceC734430Skg
    public final void LJIILIIL(BaseSticker sticker) {
        int iLIZJ;
        int iNextIndex;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C736380Snp c736380Snp = this.LIZLLL;
        c736380Snp.getClass();
        int iLIZ = c736380Snp.LIZ(sticker.LJJJ());
        c736380Snp.LIZIZ();
        int iIndexOf = ((ArrayList) c736380Snp.LIZJ).indexOf(sticker);
        ArrayList arrayList = (ArrayList) c736380Snp.LIZJ;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            iLIZJ = -1;
            if (listIterator.hasPrevious()) {
                if (sticker.LJJJ() == ((BaseSticker) listIterator.previous()).LJJJ()) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerLayerController:moveStickerToLayerTop] originIndex: ");
        sb.append(iIndexOf);
        sb.append(", targetIndex: ");
        sb.append(iNextIndex);
        sb.append(", curStickerTopLayer: ");
        sb.append(iLIZ);
        sb.append(", stickerSubLayer: ");
        sb.append(sticker.r);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (iNextIndex >= 0 && iIndexOf >= 0) {
            if (iNextIndex == iIndexOf && iLIZ == sticker.r) {
                return;
            }
            InterfaceC736630SoE interfaceC736630SoE = c736380Snp.LIZIZ;
            if (interfaceC736630SoE != null) {
                iLIZJ = interfaceC736630SoE.LIZJ((BaseSticker) ((ArrayList) c736380Snp.LIZJ).get(iNextIndex), c736380Snp.LIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[StickerLayerController:moveStickerToLayerTop] targetViewIndex: ");
            sb2.append(iLIZJ);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
            ((ArrayList) c736380Snp.LIZJ).remove(sticker);
            ((ArrayList) c736380Snp.LIZJ).add(iNextIndex, sticker);
            InterfaceC736630SoE interfaceC736630SoE2 = c736380Snp.LIZIZ;
            if (interfaceC736630SoE2 != null) {
                interfaceC736630SoE2.LIZLLL(iLIZJ, sticker, c736380Snp.LIZ);
            }
            C736380Snp.LIZJ(sticker, iLIZ + 1);
        }
    }

    public final void LIZ(BaseSticker sticker, Function2<? super BaseSticker, ? super String, Unit> function2, Function2<? super BaseSticker, ? super String, Unit> function22) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C736640SoF c736640SoF = this.LIZIZ;
        List<BaseSticker> stickers = this.LIZLLL.LIZJ;
        c736640SoF.getClass();
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        if (c736640SoF.LIZ.LIZ(sticker, stickers) == -2) {
            InterfaceC736630SoE interfaceC736630SoE = this.LIZJ;
            if (interfaceC736630SoE != null) {
                interfaceC736630SoE.LIZ(sticker, this.LIZ);
            }
            if (function22 != null) {
                function22.invoke(sticker, this.LIZ);
                return;
            }
            return;
        }
        C736380Snp c736380Snp = this.LIZLLL;
        c736380Snp.getClass();
        c736380Snp.LIZIZ();
        Iterator it = ((ArrayList) c736380Snp.LIZJ).iterator();
        int i = 0;
        while (true) {
            iLIZJ = -1;
            if (it.hasNext()) {
                if (sticker.LJJJ() < ((BaseSticker) it.next()).LJJJ()) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int iLIZ = c736380Snp.LIZ(sticker.LJJJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerManager:insertSticker] insertIndex: ");
        sb.append(i);
        sb.append(", stickerSize: ");
        sb.append(((ArrayList) c736380Snp.LIZJ).size());
        sb.append(", curStickerTopLayer: ");
        sb.append(iLIZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (i >= 0) {
            InterfaceC736630SoE interfaceC736630SoE2 = c736380Snp.LIZIZ;
            if (interfaceC736630SoE2 != null) {
                iLIZJ = interfaceC736630SoE2.LIZJ((BaseSticker) ((ArrayList) c736380Snp.LIZJ).get(i), c736380Snp.LIZ);
            }
            ((ArrayList) c736380Snp.LIZJ).add(i, sticker);
        } else {
            ((ArrayList) c736380Snp.LIZJ).add(sticker);
        }
        InterfaceC736630SoE interfaceC736630SoE3 = c736380Snp.LIZIZ;
        if (interfaceC736630SoE3 != null) {
            interfaceC736630SoE3.LIZIZ(iLIZJ, sticker, c736380Snp.LIZ);
        }
        C736380Snp.LIZJ(sticker, iLIZ + 1);
        if (function2 == null) {
            return;
        }
        function2.invoke(sticker, this.LIZ);
    }
}
