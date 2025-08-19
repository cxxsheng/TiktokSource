package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736380Snp {
    public final String LIZ;
    public InterfaceC736630SoE LIZIZ;
    public final List<BaseSticker> LIZJ;

    public final void LIZIZ() {
        if (!C734750SlC.LIZ) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[StickerLayerController:printStickerLayer] layer: ");
            sb.append(baseSticker.LJJJ());
            sb.append(", subLayer: ");
            sb.append(baseSticker.r);
            sb.append(", view: ");
            sb.append(baseSticker.LJJI());
            sb.append(", sticker: ");
            sb.append(baseSticker);
            C737430SpW.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public C736380Snp(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.LIZ = packUuid;
        this.LIZJ = new ArrayList();
    }

    public final int LIZ(int i) {
        int i2;
        List<BaseSticker> list = this.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((BaseSticker) next).LJJJ() == i) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                BaseSticker baseSticker = (BaseSticker) it2.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[StickerLayerController:getTopSubLayerByLayer] subLayer: ");
                sb.append(baseSticker.r);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                i2 = baseSticker.r;
                while (it2.hasNext()) {
                    BaseSticker baseSticker2 = (BaseSticker) it2.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[StickerLayerController:getTopSubLayerByLayer] subLayer: ");
                    sb2.append(baseSticker2.r);
                    C737430SpW.LIZ(StringBuilderCache.release(sb2));
                    int i3 = baseSticker2.r;
                    if (i2 < i3) {
                        i2 = i3;
                    }
                }
            } else {
                throw new NoSuchElementException();
            }
        } else {
            i2 = -1;
        }
        C737430SpW.LIZ("[StickerLayerController:getTopSubLayerByLayer] result: " + i2);
        return i2;
    }

    public static void LIZJ(BaseSticker baseSticker, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerLayerController:setStickerSubLayerToLayerTop] subLayer: ");
        sb.append(baseSticker.r);
        sb.append(", targetSubLayer: ");
        sb.append(i);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        int i2 = baseSticker.r;
        if (i2 > 0 && i2 == i) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[StickerLayerController:setStickerSubLayerToLayerTop] changeLayer targetSubLayer: ");
        sb2.append(i);
        sb2.append(", view: ");
        sb2.append(baseSticker.LJJI());
        sb2.append(", sticker: ");
        sb2.append(baseSticker);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        baseSticker.r = i;
        baseSticker.LJLZ();
    }
}
