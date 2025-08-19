package com.bytedance.android.ec.model.response;

import X.C0NCB;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECFloatWindowColumnInfo implements Serializable {
    public static final C0NCB Companion = new Object() { // from class: X.0NCB
    };
    public static final long serialVersionUID = 1;

    @SerializedName("elements")
    public List<String> elements;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final List<String> getElements() {
        return this.elements;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setElements(List<String> list) {
        this.elements = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
