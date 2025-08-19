package com.bytedance.android.ec.model.event;

import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import java.util.List;

/* loaded from: classes53.dex */
public final class EditShopCartSuccessEvent {
    public final String LIZ;
    public final List<CartNumWithBusinessLine> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final String getAction() {
        return this.LJ;
    }

    public final String getComboId() {
        return this.LIZJ;
    }

    public final String getComboNum() {
        return this.LIZLLL;
    }

    public final String getFrom() {
        return this.LJFF;
    }

    public final String getProductId() {
        return this.LIZ;
    }

    public EditShopCartSuccessEvent(int i, String str, Integer num, String str2, List<CartNumWithBusinessLine> list, String str3, String str4, String str5, String str6) {
        this.LIZ = str2;
        this.LIZIZ = list;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
