package com.alibaba.gaiax.render.view.basic.richtext;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class RangeInfo {
    public static final Companion Companion = new Companion();
    public final Integer end;
    public final String font_family;
    public final Float font_size;
    public final String font_weight;
    public final String left_space_symbols;
    public final Integer letter_spacing;
    public final Boolean opt_symbol;
    public final String right_space_symbols;
    public final String schema;
    public final Integer start;
    public final Boolean strike;
    public final TagInfo tagInfo;
    public final String text_color;
    public final Boolean underline;

    private Object[] getObjects() {
        return new Object[]{this.start, this.end, this.underline, this.letter_spacing, this.font_size, this.font_weight, this.font_family, this.strike, this.text_color, this.tagInfo, this.schema, this.opt_symbol, this.left_space_symbols, this.right_space_symbols};
    }

    public final RangeInfo copy(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3, TagInfo tagInfo, String str4, Boolean bool3, String str5, String str6) {
        return new RangeInfo(num, num2, bool, num3, f, str, str2, bool2, str3, tagInfo, str4, bool3, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RangeInfo) {
            return CheckNpe.checkEqual(((RangeInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RangeInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Integer getEnd() {
        return this.end;
    }

    public final String getFont_family() {
        return this.font_family;
    }

    public final Float getFont_size() {
        return this.font_size;
    }

    public final String getFont_weight() {
        return this.font_weight;
    }

    public final String getLeft_space_symbols() {
        return this.left_space_symbols;
    }

    public final Integer getLetter_spacing() {
        return this.letter_spacing;
    }

    public final Boolean getOpt_symbol() {
        return this.opt_symbol;
    }

    public final String getRight_space_symbols() {
        return this.right_space_symbols;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final Boolean getStrike() {
        return this.strike;
    }

    public final TagInfo getTagInfo() {
        return this.tagInfo;
    }

    public final String getText_color() {
        return this.text_color;
    }

    public final Boolean getUnderline() {
        return this.underline;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str) {
        this(num, num2, bool, num3, f, str, "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2) {
        this(num, num2, bool, num3, f, str, str2, Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2) {
        this(num, num2, bool, num3, f, str, str2, bool2, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3) {
        this(num, num2, bool, num3, f, str, str2, bool2, str3, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3, TagInfo tagInfo) {
        this(num, num2, bool, num3, f, str, str2, bool2, str3, tagInfo, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3, TagInfo tagInfo, String str4) {
        this(num, num2, bool, num3, f, str, str2, bool2, str3, tagInfo, str4, Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3, TagInfo tagInfo, String str4, Boolean bool3) {
        this(num, num2, bool, num3, f, str, str2, bool2, str3, tagInfo, str4, bool3, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3, TagInfo tagInfo, String str4, Boolean bool3, String str5) {
        this(num, num2, bool, num3, f, str, str2, bool2, str3, tagInfo, str4, bool3, str5, null);
        Integer.valueOf(-1);
    }

    public RangeInfo() {
        this(-1, -1, Boolean.FALSE, 0, Float.valueOf(0.0f), "", "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
    }

    public static final class Companion {
        public final RangeInfo createByExtend(JSONObject textModel) {
            Intrinsics.checkNotNullParameter(textModel, "textModel");
            Integer numValueOf = Integer.valueOf(textModel.optInt("start", 0));
            Integer numValueOf2 = Integer.valueOf(textModel.optInt("end", 0));
            Float fValueOf = Float.valueOf((float) textModel.optDouble("font_size", 0.0d));
            String strOptString = textModel.optString("font_weight", null);
            String strOptString2 = textModel.optString("font_family", null);
            String strOptString3 = textModel.optString("text_color", null);
            return new RangeInfo(numValueOf, numValueOf2, Boolean.valueOf(textModel.optBoolean("underline", false)), Integer.valueOf(textModel.optInt("letter_spacing", 0)), fValueOf, strOptString, strOptString2, Boolean.valueOf(textModel.optBoolean("strike", false)), strOptString3, TagInfo.Companion.createByExtend(textModel.optJSONObject("tag")), textModel.optString("schema", null), Boolean.valueOf(textModel.optBoolean("opt_symbol", false)), textModel.optString("left_space_symbols", null), textModel.optString("right_space_symbols", null));
        }
    }

    public RangeInfo(Integer num) {
        this(num, -1, Boolean.FALSE, 0, Float.valueOf(0.0f), "", "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2) {
        this(num, num2, Boolean.FALSE, 0, Float.valueOf(0.0f), "", "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool) {
        this(num, num2, bool, 0, Float.valueOf(0.0f), "", "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3) {
        this(num, num2, bool, num3, Float.valueOf(0.0f), "", "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f) {
        this(num, num2, bool, num3, f, "", "", Boolean.FALSE, null, null, "", Boolean.FALSE, null, null);
        Integer.valueOf(-1);
    }

    public RangeInfo(Integer num, Integer num2, Boolean bool, Integer num3, Float f, String str, String str2, Boolean bool2, String str3, TagInfo tagInfo, String str4, Boolean bool3, String str5, String str6) {
        this.start = num;
        this.end = num2;
        this.underline = bool;
        this.letter_spacing = num3;
        this.font_size = f;
        this.font_weight = str;
        this.font_family = str2;
        this.strike = bool2;
        this.text_color = str3;
        this.tagInfo = tagInfo;
        this.schema = str4;
        this.opt_symbol = bool3;
        this.left_space_symbols = str5;
        this.right_space_symbols = str6;
    }
}
