package com.bytedance.android.btm.impl.page.unknown;

import X.C1F0X;
import X.C2302871EyI;
import java.io.Serializable;

/* loaded from: classes47.dex */
public class UnionData implements Serializable {
    public static final C2302871EyI Companion = new Object() { // from class: X.1EyI
    };
    public static final long serialVersionUID = 20221017;
    public String className;
    public String pageBtm;
    public String pageId = C1F0X.LIZJ();
    public String unionPre;
    public int unionStep;

    public final String getClassName() {
        return this.className;
    }

    public final String getPageBtm() {
        return this.pageBtm;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getUnionPre() {
        return this.unionPre;
    }

    public final int getUnionStep() {
        return this.unionStep;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setPageBtm(String str) {
        this.pageBtm = str;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setUnionPre(String str) {
        this.unionPre = str;
    }

    public final void setUnionStep(int i) {
        this.unionStep = i;
    }
}
