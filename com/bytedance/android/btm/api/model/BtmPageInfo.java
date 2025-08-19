package com.bytedance.android.btm.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes47.dex */
public final class BtmPageInfo {
    public final String btmShowId;
    public final String instanceId;
    public final boolean jumpWithToken;
    public final String lastBtmShowId;
    public final String nodeId;
    public final String pageBtm;
    public final String pageId;
    public final int step;
    public final String treeId;

    private Object[] getObjects() {
        return new Object[]{this.btmShowId, this.pageBtm, this.pageId, this.instanceId, this.lastBtmShowId, Boolean.valueOf(this.jumpWithToken), Integer.valueOf(this.step), this.nodeId, this.treeId};
    }

    public final BtmPageInfo copy(String str, String str2, String str3, String str4, String str5, boolean z, int i, String str6, String str7) {
        return new BtmPageInfo(str, str2, str3, str4, str5, z, i, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BtmPageInfo) {
            return CheckNpe.checkEqual(((BtmPageInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BtmPageInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBtmShowId() {
        return this.btmShowId;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final boolean getJumpWithToken() {
        return this.jumpWithToken;
    }

    public final String getLastBtmShowId() {
        return this.lastBtmShowId;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final String getPageBtm() {
        return this.pageBtm;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getTreeId() {
        return this.treeId;
    }

    public BtmPageInfo() {
        this("", "", "", "", "", false, 1, null, null);
    }

    public BtmPageInfo(String str, String str2, String str3, String str4, String str5, boolean z, int i, String str6, String str7) {
        this.btmShowId = str;
        this.pageBtm = str2;
        this.pageId = str3;
        this.instanceId = str4;
        this.lastBtmShowId = str5;
        this.jumpWithToken = z;
        this.step = i;
        this.nodeId = str6;
        this.treeId = str7;
    }
}
