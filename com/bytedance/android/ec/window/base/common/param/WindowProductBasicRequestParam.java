package com.bytedance.android.ec.window.base.common.param;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class WindowProductBasicRequestParam implements Serializable {
    public long cursor;
    public Integer customIdType;
    public String customIds;
    public String entrances;
    public boolean isCustom;
    public String materialId;
    public String tmpId;
    public String token;

    public final long getCursor() {
        return this.cursor;
    }

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final String getEntrances() {
        return this.entrances;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setCustom(boolean z) {
        this.isCustom = z;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setEntrances(String str) {
        this.entrances = str;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
