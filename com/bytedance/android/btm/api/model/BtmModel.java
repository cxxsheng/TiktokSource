package com.bytedance.android.btm.api.model;

import com.bytedance.android.bcm.api.model.BcmParams;

/* loaded from: classes7.dex */
public final class BtmModel implements IBtmModel {
    public BcmParams bcm;
    public String btm = "";
    public PageFinder pageFinder = new PageFinder();
    public boolean useTopPageWhenNotFindPage;

    public final BcmParams getBcm() {
        return this.bcm;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final PageFinder getPageFinder() {
        return this.pageFinder;
    }

    public final boolean getUseTopPageWhenNotFindPage() {
        return this.useTopPageWhenNotFindPage;
    }

    public final void setBcm(BcmParams bcmParams) {
        this.bcm = bcmParams;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public final void setPageFinder(PageFinder pageFinder) {
        this.pageFinder = pageFinder;
    }

    public final void setUseTopPageWhenNotFindPage(boolean z) {
        this.useTopPageWhenNotFindPage = z;
    }
}
