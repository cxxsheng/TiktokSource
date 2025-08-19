package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes48.dex */
public final class CartCustomConfig {

    @SerializedName("icons")
    public List<IconItem> LIZ;

    public final List<IconItem> getIcons() {
        return this.LIZ;
    }
}
