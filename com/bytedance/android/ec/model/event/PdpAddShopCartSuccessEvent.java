package com.bytedance.android.ec.model.event;

import X.C336180Czt;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import java.util.List;

/* loaded from: classes53.dex */
public final class PdpAddShopCartSuccessEvent {
    public final PdpAddShopCartEventScene LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final List<CartNumWithBusinessLine> LIZLLL;
    public final boolean LJ;
    public final ICartAnimationListener LJFF;
    public final boolean LJI;
    public final Integer LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public PdpAddShopCartSuccessEvent() {
        throw null;
    }

    public final Integer getBusinessLineId() {
        return this.LJII;
    }

    public final ICartAnimationListener getCartAnimListener() {
        return this.LJFF;
    }

    public final List<CartNumWithBusinessLine> getCartNumWithBusinessLine() {
        return this.LIZLLL;
    }

    public final int getCount() {
        return this.LIZIZ;
    }

    public final boolean getEnableAnimation() {
        return this.LJ;
    }

    public final boolean getEnableCartNumAnimation() {
        return this.LJI;
    }

    public final PdpAddShopCartEventScene getSceneType() {
        return this.LIZ;
    }

    public final String getSkuImage() {
        return this.LIZJ;
    }

    public final boolean isAutoAddCart() {
        return this.LJIIIIZZ;
    }

    public PdpAddShopCartSuccessEvent(PdpAddShopCartEventScene pdpAddShopCartEventScene, int i, String str, List list, boolean z, C336180Czt c336180Czt, boolean z2, boolean z3, String str2, String str3, int i2) {
        str = (i2 & 4) != 0 ? null : str;
        list = (i2 & 16) != 0 ? null : list;
        z = (i2 & 32) != 0 ? false : z;
        c336180Czt = (i2 & 64) != 0 ? null : c336180Czt;
        z2 = (i2 & 128) != 0 ? false : z2;
        z3 = (i2 & 512) != 0 ? false : z3;
        str2 = (i2 & 1024) != 0 ? null : str2;
        str3 = (i2 & 2048) != 0 ? null : str3;
        this.LIZ = pdpAddShopCartEventScene;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = list;
        this.LJ = z;
        this.LJFF = c336180Czt;
        this.LJI = z2;
        this.LJII = null;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
    }
}
