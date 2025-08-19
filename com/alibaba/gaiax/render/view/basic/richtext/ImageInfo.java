package com.alibaba.gaiax.render.view.basic.richtext;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ImageInfo {
    public static final Companion Companion = new Companion();
    public final String align;
    public final Float corner_radius;
    public final Float height;
    public final Float left_offset;
    public final Float offset;
    public final Float right_offset;
    public int start;
    public final String url;
    public final Float width;

    public final String getAlign() {
        return this.align;
    }

    public final Float getCorner_radius() {
        return this.corner_radius;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Float getLeft_offset() {
        return this.left_offset;
    }

    public final Float getOffset() {
        return this.offset;
    }

    public final Float getRight_offset() {
        return this.right_offset;
    }

    public final int getStart() {
        return this.start;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Float getWidth() {
        return this.width;
    }

    public ImageInfo() {
        this("", 0, Float.valueOf(0.0f), Float.valueOf(0.0f), "", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str) {
        this(str, 0, Float.valueOf(0.0f), Float.valueOf(0.0f), "", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i) {
        this(str, i, Float.valueOf(0.0f), Float.valueOf(0.0f), "", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public static final class Companion {
        public final ImageInfo createByExtend(JSONObject textModel) {
            Intrinsics.checkNotNullParameter(textModel, "textModel");
            String strOptString = textModel.optString("url", null);
            int iOptInt = textModel.optInt("start", 0);
            if (iOptInt < 0) {
                iOptInt = 0;
            }
            return new ImageInfo(strOptString, iOptInt, Float.valueOf((float) textModel.optDouble("width", 0.0d)), Float.valueOf((float) textModel.optDouble("height", 0.0d)), textModel.optString("align", null), Float.valueOf((float) textModel.optDouble("offset", 0.0d)), Float.valueOf((float) textModel.optDouble("left_offset", 0.0d)), Float.valueOf((float) textModel.optDouble("right_offset", 0.0d)), Float.valueOf((float) textModel.optDouble("corner_radius", 0.0d)));
        }
    }

    public ImageInfo(String str, int i, Float f) {
        this(str, i, f, Float.valueOf(0.0f), "", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i, Float f, Float f2) {
        this(str, i, f, f2, "", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i, Float f, Float f2, String str2) {
        this(str, i, f, f2, str2, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i, Float f, Float f2, String str2, Float f3) {
        this(str, i, f, f2, str2, f3, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i, Float f, Float f2, String str2, Float f3, Float f4) {
        this(str, i, f, f2, str2, f3, f4, Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i, Float f, Float f2, String str2, Float f3, Float f4, Float f5) {
        this(str, i, f, f2, str2, f3, f4, f5, Float.valueOf(0.0f));
    }

    public ImageInfo(String str, int i, Float f, Float f2, String str2, Float f3, Float f4, Float f5, Float f6) {
        this.url = str;
        this.start = i;
        this.width = f;
        this.height = f2;
        this.align = str2;
        this.offset = f3;
        this.left_offset = f4;
        this.right_offset = f5;
        this.corner_radius = f6;
    }
}
