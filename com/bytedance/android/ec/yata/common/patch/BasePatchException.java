package com.bytedance.android.ec.yata.common.patch;

/* loaded from: classes47.dex */
public class BasePatchException extends Exception {
    public final String detail;
    public PatchInfo patchInfo;

    public final String getDetail() {
        return this.detail;
    }

    public final PatchInfo getPatchInfo() {
        return this.patchInfo;
    }

    public final void setPatchInfo(PatchInfo patchInfo) {
        this.patchInfo = patchInfo;
    }

    public BasePatchException(String str, String str2) {
        super(str2);
        this.detail = str;
    }
}
