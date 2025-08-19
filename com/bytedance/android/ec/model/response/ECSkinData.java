package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECSkinData implements Serializable {

    @SerializedName("themes")
    public List<String> themes;

    public final List<String> getThemes() {
        return this.themes;
    }

    public final void setThemes(List<String> list) {
        this.themes = list;
    }
}
