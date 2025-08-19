package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0xWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826750xWo extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ IStickerIconLoad LIZ;
    public final /* synthetic */ InterfaceC1826760xWp LIZIZ;

    public C1826750xWo(IStickerIconLoad iStickerIconLoad, InterfaceC1826760xWp interfaceC1826760xWp) {
        this.LIZ = iStickerIconLoad;
        this.LIZIZ = interfaceC1826760xWp;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        float fCurrentTimeMillis;
        super.onFinalImageSet(str, obj, animatable);
        IStickerIconLoad iStickerIconLoad = this.LIZ;
        if (iStickerIconLoad != null) {
            iStickerIconLoad.LJIILLIIL(iStickerIconLoad.LJIJI() - 1);
            if (this.LIZ.LJIJI() <= 0) {
                InterfaceC1826760xWp interfaceC1826760xWp = this.LIZIZ;
                if (interfaceC1826760xWp != null) {
                    StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                    long effectIconClickTime = this.LIZ.getEffectIconClickTime();
                    stickerIconLoadListener.getClass();
                    if (StickerIconLoadListener.LIZJ == 0) {
                        fCurrentTimeMillis = 0.0f;
                    } else {
                        Map<String, Pair<Boolean, Long>> map = StickerIconLoadListener.LIZLLL;
                        if (map != null && !map.isEmpty()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                if (((Boolean) ((Pair) entry.getValue()).getFirst()).booleanValue()) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            Iterator it = linkedHashMap.entrySet().iterator();
                            long jLongValue = 0;
                            while (it.hasNext()) {
                                jLongValue += ((Number) ((Pair) ((Map.Entry) it.next()).getValue()).getSecond()).longValue();
                            }
                            fCurrentTimeMillis = jLongValue / StickerIconLoadListener.LIZLLL.size();
                        } else {
                            fCurrentTimeMillis = (System.currentTimeMillis() - effectIconClickTime) / StickerIconLoadListener.LIZJ;
                        }
                    }
                    interfaceC1826760xWp.LIZ(fCurrentTimeMillis);
                }
                StickerIconLoadListener stickerIconLoadListener2 = StickerIconLoadListener.LIZ;
                IStickerIconLoad iStickerIconLoad2 = this.LIZ;
                stickerIconLoadListener2.getClass();
                ((LinkedHashMap) StickerIconLoadListener.LIZLLL).clear();
                if (iStickerIconLoad2.LJIJI() <= 0) {
                    iStickerIconLoad2.LJIILLIIL(StickerIconLoadListener.LIZJ);
                }
            }
        }
    }
}
