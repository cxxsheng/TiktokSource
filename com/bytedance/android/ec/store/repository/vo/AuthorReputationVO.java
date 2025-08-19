package com.bytedance.android.ec.store.repository.vo;

import X.C600790Nac;
import com.bytedance.android.ec.model.ECUrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class AuthorReputationVO implements Serializable {
    public static final C600790Nac Companion = new C600790Nac();
    public List<? extends ECUrlModel> brandImgList;
    public String sales;
    public Double score;
    public String scoreNormalText;
    public String shopTypeDescription;
    public boolean isStore = true;
    public boolean showSales = true;

    public final List<ECUrlModel> getBrandImgList() {
        return this.brandImgList;
    }

    public final String getSales() {
        return this.sales;
    }

    public final Double getScore() {
        return this.score;
    }

    public final String getScoreNormalText() {
        return this.scoreNormalText;
    }

    public final String getShopTypeDescription() {
        return this.shopTypeDescription;
    }

    public final boolean getShowSales() {
        return this.showSales;
    }

    public final boolean isStore() {
        return this.isStore;
    }

    public final void setBrandImgList(List<? extends ECUrlModel> list) {
        this.brandImgList = list;
    }

    public final void setSales(String str) {
        this.sales = str;
    }

    public final void setScore(Double d) {
        this.score = d;
    }

    public final void setScoreNormalText(String str) {
        this.scoreNormalText = str;
    }

    public final void setShopTypeDescription(String str) {
        this.shopTypeDescription = str;
    }

    public final void setShowSales(boolean z) {
        this.showSales = z;
    }

    public final void setStore(boolean z) {
        this.isStore = z;
    }
}
