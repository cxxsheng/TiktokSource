package com.alibaba.gaiax.render.view.basic.richtext;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class TagInfo {
    public static final Companion Companion = new Companion();
    public final String align;
    public final String background_color;
    public final Float corner_radius;
    public final Float height;
    public final Float left_offset;
    public final Float left_padding;
    public final Float offset;
    public final Float right_offset;
    public final Float right_padding;
    public final String stroke_color;
    public final Float stroke_width;

    private Object[] getObjects() {
        return new Object[]{this.height, this.align, this.offset, this.left_offset, this.right_offset, this.left_padding, this.right_padding, this.background_color, this.stroke_width, this.stroke_color, this.corner_radius};
    }

    public final TagInfo copy(Float f, String str, Float f2, Float f3, Float f4, Float f5, Float f6, String str2, Float f7, String str3, Float f8) {
        return new TagInfo(f, str, f2, f3, f4, f5, f6, str2, f7, str3, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TagInfo) {
            return CheckNpe.checkEqual(((TagInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TagInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAlign() {
        return this.align;
    }

    public final String getBackground_color() {
        return this.background_color;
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

    public final Float getLeft_padding() {
        return this.left_padding;
    }

    public final Float getOffset() {
        return this.offset;
    }

    public final Float getRight_offset() {
        return this.right_offset;
    }

    public final Float getRight_padding() {
        return this.right_padding;
    }

    public final String getStroke_color() {
        return this.stroke_color;
    }

    public final Float getStroke_width() {
        return this.stroke_width;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo() {
        Float fValueOf = Float.valueOf(0.0f);
        this(fValueOf, "center", fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, "center", fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str, Float f2) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, f2, fValueOf, fValueOf, fValueOf, fValueOf, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str, Float f2, Float f3) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, f2, f3, fValueOf, fValueOf, fValueOf, null, fValueOf, null, fValueOf);
    }

    public static final class Companion {
        public final TagInfo createByExtend(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new TagInfo(Float.valueOf((float) jSONObject.optDouble("height", 0.0d)), jSONObject.optString("align", "center"), Float.valueOf((float) jSONObject.optDouble("offset", 0.0d)), Float.valueOf((float) jSONObject.optDouble("left_offset", 0.0d)), Float.valueOf((float) jSONObject.optDouble("right_offset", 0.0d)), Float.valueOf((float) jSONObject.optDouble("left_padding", 0.0d)), Float.valueOf((float) jSONObject.optDouble("right_padding", 0.0d)), jSONObject.optString("background_color", null), Float.valueOf((float) jSONObject.optDouble("stroke_width", 0.0d)), jSONObject.optString("stroke_color", null), Float.valueOf((float) jSONObject.optDouble("corner_radius", 0.0d)));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str, Float f2, Float f3, Float f4) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, f2, f3, f4, fValueOf, fValueOf, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str, Float f2, Float f3, Float f4, Float f5) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, f2, f3, f4, f5, fValueOf, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str, Float f2, Float f3, Float f4, Float f5, Float f6) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, f2, f3, f4, f5, f6, null, fValueOf, null, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagInfo(Float f, String str, Float f2, Float f3, Float f4, Float f5, Float f6, String str2) {
        Float fValueOf = Float.valueOf(0.0f);
        this(f, str, f2, f3, f4, f5, f6, str2, fValueOf, null, fValueOf);
    }

    public TagInfo(Float f, String str, Float f2, Float f3, Float f4, Float f5, Float f6, String str2, Float f7) {
        this(f, str, f2, f3, f4, f5, f6, str2, f7, null, Float.valueOf(0.0f));
    }

    public TagInfo(Float f, String str, Float f2, Float f3, Float f4, Float f5, Float f6, String str2, Float f7, String str3) {
        this(f, str, f2, f3, f4, f5, f6, str2, f7, str3, Float.valueOf(0.0f));
    }

    public TagInfo(Float f, String str, Float f2, Float f3, Float f4, Float f5, Float f6, String str2, Float f7, String str3, Float f8) {
        this.height = f;
        this.align = str;
        this.offset = f2;
        this.left_offset = f3;
        this.right_offset = f4;
        this.left_padding = f5;
        this.right_padding = f6;
        this.background_color = str2;
        this.stroke_width = f7;
        this.stroke_color = str3;
        this.corner_radius = f8;
    }
}
