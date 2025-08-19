package com.bytedance.android.ec.model.promotion;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes54.dex */
public final class ECResourceConfig implements Serializable {

    @SerializedName("colors")
    public Map<String, ? extends List<String>> colors;

    @SerializedName("files")
    public Map<String, String> files;

    @SerializedName("font_size")
    public Map<String, Integer> fontSize;

    @SerializedName("radius")
    public Map<String, Float> radius;

    @SerializedName("size")
    public Map<String, ? extends List<Integer>> size;

    public final Map<String, List<String>> getColors() {
        return this.colors;
    }

    public final Map<String, String> getFiles() {
        return this.files;
    }

    public final Map<String, Integer> getFontSize() {
        return this.fontSize;
    }

    public final Map<String, Float> getRadius() {
        return this.radius;
    }

    public final Map<String, List<Integer>> getSize() {
        return this.size;
    }

    public final void setColors(Map<String, ? extends List<String>> map) {
        this.colors = map;
    }

    public final void setFiles(Map<String, String> map) {
        this.files = map;
    }

    public final void setFontSize(Map<String, Integer> map) {
        this.fontSize = map;
    }

    public final void setRadius(Map<String, Float> map) {
        this.radius = map;
    }

    public final void setSize(Map<String, ? extends List<Integer>> map) {
        this.size = map;
    }
}
