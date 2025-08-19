package com.bytedance.android.ec.store.repository.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes52.dex */
public final class ClickAction implements Serializable {

    @SerializedName("action_type")
    public Integer actionType;

    @SerializedName("jump_url")
    public String jumpUrl;
    public Map<String, ? extends Object> sliceData;

    @SerializedName("toast_text")
    public String toastText;

    public ClickAction() {
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final void setActionType(Integer num) {
        this.actionType = num;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }

    public ClickAction(Map<String, ? extends Object> map) {
        Integer numValueOf;
        String str;
        Number number;
        if (map == null) {
            return;
        }
        this.sliceData = map;
        Object obj = map.get("action_type");
        if ((obj instanceof Number) && (number = (Number) obj) != null) {
            numValueOf = Integer.valueOf(number.intValue());
        } else {
            numValueOf = null;
        }
        this.actionType = numValueOf;
        Object obj2 = map.get("jump_url");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        this.jumpUrl = str;
        Object obj3 = map.get("toast_text");
        this.toastText = obj3 instanceof String ? (String) obj3 : null;
    }
}
