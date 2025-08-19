package com.bytedance.android.bst.api;

import X.InterfaceC588980Mwf;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;

/* loaded from: classes38.dex */
public final class BstItemBuilder {
    public BtmItemBuilder LIZIZ;
    public String LIZJ;
    public Object LIZLLL;
    public String LJ;
    public InterfaceC588980Mwf LJI;
    public IBstReporter LJII;
    public final View LJIIIIZZ;
    public String LIZ = "";
    public int LJFF = -1;

    public final String getBtm() {
        return this.LIZ;
    }

    public final BstItem build() {
        if (this.LIZ.length() == 0 && this.LIZIZ == null) {
            ExtKt.bstLog("BstItemCreate", "btm is empty!");
        }
        BstItem bstItem = new BstItem(this.LJIIIIZZ);
        bstItem.LIZ = this.LIZ;
        String str = this.LIZJ;
        if (str != null) {
            bstItem.LIZJ = str;
            bstItem.LIZIZ = this.LIZIZ;
            bstItem.LIZLLL = this.LIZLLL;
            bstItem.LJ = this.LJ;
            bstItem.LJI = this.LJFF;
            IBstReporter iBstReporter = this.LJII;
            if (iBstReporter != null) {
                bstItem.LJII = iBstReporter;
                bstItem.LJFF = this.LJI;
                return bstItem;
            }
            throw new AndroidRuntimeException("reporter is null");
        }
        throw new AndroidRuntimeException("event is empty");
    }

    public final void setBtm(String str) {
        this.LIZ = str;
    }

    public final void setBtmItemBuilder(BtmItemBuilder btmItemBuilder) {
        this.LIZIZ = btmItemBuilder;
    }

    public final void setBusinessTagId(int i) {
        this.LJFF = i;
    }

    public final void setEvent(String str) {
        this.LIZJ = str;
    }

    public final void setReporter(IBstReporter iBstReporter) {
        this.LJII = iBstReporter;
    }

    public final void setRuleKey(String str) {
        this.LJ = str;
    }

    public final void setUniqueKey(Object obj) {
        this.LIZLLL = obj;
    }

    public BstItemBuilder(View view) {
        this.LJIIIIZZ = view;
    }
}
