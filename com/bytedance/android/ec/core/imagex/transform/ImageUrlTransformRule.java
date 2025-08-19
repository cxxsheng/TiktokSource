package com.bytedance.android.ec.core.imagex.transform;

import X.C317430CPq;
import X.C317440CPr;
import X.C326430CkA;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class ImageUrlTransformRule implements Serializable {
    public static final C317440CPr Companion = new Object() { // from class: X.0CPr
    };
    public static final long serialVersionUID = 1;

    @SerializedName("pattern")
    public String pattern;

    @SerializedName("remake_type")
    public Integer remakeType;

    @SerializedName("size_option")
    public Integer sizeOption;

    @SerializedName("template_format")
    public TemplateFormat templateFormat;

    @SerializedName("template_group_format")
    public Map<String, TemplateFormat> templateGroupFormat;

    /* loaded from: classes53.dex */
    public static final class TemplateFormat implements Serializable {
        public static final C317430CPq Companion = new Object() { // from class: X.0CPq
        };
        public static int density = -1;
        public static final long serialVersionUID = 1;

        @SerializedName("fixed_width_options")
        public int[] fixedWidthOptions;

        @SerializedName("replace_format")
        public String replaceFormat;

        @SerializedName("replace_type")
        public Integer replaceType;

        @SerializedName("resize_type")
        public Integer resizeType;

        @SerializedName("scale_height")
        public Integer scaleHeight;

        @SerializedName("scale_width")
        public Integer scaleWidth;

        @SerializedName("specific_scale")
        public Integer specificScale;

        public final int[] getFixedWidthOptions() {
            return this.fixedWidthOptions;
        }

        public final String getReplaceFormat() {
            return this.replaceFormat;
        }

        public final Integer getReplaceType() {
            return this.replaceType;
        }

        public final Integer getResizeType() {
            return this.resizeType;
        }

        public final Integer getScaleHeight() {
            return this.scaleHeight;
        }

        public final Integer getScaleWidth() {
            return this.scaleWidth;
        }

        public final Integer getSpecificScale() {
            return this.specificScale;
        }

        public final String LIZ() {
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            String str;
            String strReplace$default;
            Resources resources;
            DisplayMetrics displayMetrics;
            Integer num = this.scaleWidth;
            int iCoerceAtMost = -1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            Integer num2 = this.scaleHeight;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = -1;
            }
            if (iIntValue < 0 || iIntValue2 < 0 || iIntValue + iIntValue2 <= 0) {
                return null;
            }
            if (density <= 0) {
                Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                if (applicationContext != null && (resources = applicationContext.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    Float fValueOf = Float.valueOf(displayMetrics.density);
                    if (fValueOf.floatValue() > 0.0f) {
                        iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((int) (fValueOf.floatValue() + 0.5f), 2), 3);
                    }
                }
                density = iCoerceAtMost;
            }
            Integer num3 = this.specificScale;
            if (num3 != null && num3.intValue() > 0) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = density;
            }
            if (iIntValue3 < 1 || (str = this.replaceFormat) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "#{resize_width}", String.valueOf(RangesKt___RangesKt.coerceAtLeast(iIntValue * iIntValue3, 0)), false, 4, (Object) null)) == null) {
                return null;
            }
            return StringsKt__StringsJVMKt.replace$default(strReplace$default, "#{resize_height}", String.valueOf(RangesKt___RangesKt.coerceAtLeast(iIntValue2 * iIntValue3, 0)), false, 4, (Object) null);
        }

        public final void setFixedWidthOptions(int[] iArr) {
            this.fixedWidthOptions = iArr;
        }

        public final void setReplaceFormat(String str) {
            this.replaceFormat = str;
        }

        public final void setReplaceType(Integer num) {
            this.replaceType = num;
        }

        public final void setResizeType(Integer num) {
            this.resizeType = num;
        }

        public final void setScaleHeight(Integer num) {
            this.scaleHeight = num;
        }

        public final void setScaleWidth(Integer num) {
            this.scaleWidth = num;
        }

        public final void setSpecificScale(Integer num) {
            this.specificScale = num;
        }

        public final String replace(String matched, C326430CkA c326430CkA) {
            String str;
            String strLIZ;
            int iLast;
            String strReplace$default;
            Integer num;
            Intrinsics.checkNotNullParameter(matched, "matched");
            if (!StringsKt__StringsKt.isBlank(matched) && this.replaceType != null && (str = this.replaceFormat) != null && !StringsKt__StringsKt.isBlank(str)) {
                Integer num2 = this.resizeType;
                if (num2 != null && num2.intValue() == 0) {
                    strLIZ = this.replaceFormat;
                } else {
                    Integer num3 = this.resizeType;
                    if (num3 != null) {
                        if (num3.intValue() == 1) {
                            strLIZ = LIZ();
                        } else if (num3.intValue() == 2) {
                            if (c326430CkA != null && (c326430CkA.LIZ > 0 || c326430CkA.LIZIZ > 0)) {
                                int[] iArr = this.fixedWidthOptions;
                                if (iArr == null || iArr.length == 0) {
                                    ImageUrlTransformRulesConfigCenter.LIZ.getClass();
                                    iArr = (int[]) ImageUrlTransformRulesConfigCenter.LIZIZ.getValue();
                                    if (iArr != null) {
                                    }
                                }
                                if (iArr.length != 0) {
                                    int length = iArr.length;
                                    int i = 0;
                                    while (true) {
                                        if (i >= length) {
                                            break;
                                        }
                                        int i2 = iArr[i];
                                        if (i2 >= c326430CkA.LIZ) {
                                            Integer numValueOf = Integer.valueOf(i2);
                                            if (numValueOf != null) {
                                                iLast = numValueOf.intValue();
                                            }
                                        } else {
                                            i++;
                                        }
                                    }
                                    iLast = ArraysKt___ArraysKt.last(iArr);
                                    String str2 = this.replaceFormat;
                                    if (str2 != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "#{resize_width}", String.valueOf(RangesKt___RangesKt.coerceAtLeast(iLast, 0)), false, 4, (Object) null)) != null) {
                                        strLIZ = StringsKt__StringsJVMKt.replace$default(strReplace$default, "#{resize_height}", "0", false, 4, (Object) null);
                                    }
                                }
                            } else {
                                strLIZ = LIZ();
                            }
                        }
                    }
                    return null;
                }
                if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ) && (num = this.replaceType) != null) {
                    if (num.intValue() == 0) {
                        return strLIZ;
                    }
                    if (num.intValue() == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(matched);
                        sb.append(strLIZ);
                        return StringBuilderCache.release(sb);
                    }
                    if (num.intValue() == 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZ);
                        sb2.append(matched);
                        return StringBuilderCache.release(sb2);
                    }
                }
            }
            return null;
        }
    }

    public final String getPattern() {
        return this.pattern;
    }

    public final Integer getRemakeType() {
        return this.remakeType;
    }

    public final Integer getSizeOption() {
        return this.sizeOption;
    }

    public final TemplateFormat getTemplateFormat() {
        return this.templateFormat;
    }

    public final Map<String, TemplateFormat> getTemplateGroupFormat() {
        return this.templateGroupFormat;
    }

    public final void setPattern(String str) {
        this.pattern = str;
    }

    public final void setRemakeType(Integer num) {
        this.remakeType = num;
    }

    public final void setSizeOption(Integer num) {
        this.sizeOption = num;
    }

    public final void setTemplateFormat(TemplateFormat templateFormat) {
        this.templateFormat = templateFormat;
    }

    public final void setTemplateGroupFormat(Map<String, TemplateFormat> map) {
        this.templateGroupFormat = map;
    }

    public final String LIZ(MatchResult matchResult, C326430CkA c326430CkA) {
        Map<String, TemplateFormat> map;
        String value;
        Map<String, TemplateFormat> map2;
        TemplateFormat templateFormat;
        Integer num = this.remakeType;
        if (num != null) {
            if (num.intValue() == 0) {
                TemplateFormat templateFormat2 = this.templateFormat;
                if (templateFormat2 == null) {
                    return null;
                }
                return templateFormat2.replace(matchResult.getValue(), c326430CkA);
            }
            if (num.intValue() != 1 || (map = this.templateGroupFormat) == null || map.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            MatchGroupCollection groups = matchResult.getGroups();
            int size = groups.size();
            for (int i = 1; i < size; i++) {
                MatchGroup matchGroup = groups.get(i);
                if (matchGroup != null && (value = matchGroup.getValue()) != null && !StringsKt__StringsKt.isBlank(value) && (map2 = this.templateGroupFormat) != null && (templateFormat = map2.get(String.valueOf(i))) != null) {
                    Intrinsics.checkNotNull(value);
                    String strReplace = templateFormat.replace(value, c326430CkA);
                    if (strReplace != null && !StringsKt__StringsKt.isBlank(strReplace)) {
                        Intrinsics.checkNotNull(matchGroup);
                        Intrinsics.checkNotNull(strReplace);
                        arrayList.add(0, new Pair(matchGroup, strReplace));
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            String value2 = matchResult.getValue();
            int first = matchResult.getRange().getFirst();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                value2 = StringsKt__StringsKt.replaceRange((CharSequence) value2, new IntRange(((MatchGroup) pair.getFirst()).getRange().getFirst() - first, ((MatchGroup) pair.getFirst()).getRange().getLast() - first), (CharSequence) pair.getSecond()).toString();
            }
            return value2;
        }
        return null;
    }

    public final String transform(String origin, C326430CkA c326430CkA) {
        boolean z;
        Integer num;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (!StringsKt__StringsKt.isBlank(origin)) {
            String str = this.pattern;
            boolean z3 = false;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (num = this.sizeOption) != null && this.remakeType != null) {
                if (num.intValue() != 0) {
                    Integer num2 = this.sizeOption;
                    if (num2 != null && num2.intValue() == 1 && c326430CkA == null) {
                        return null;
                    }
                    Integer num3 = this.sizeOption;
                    if (num3 != null && num3.intValue() == 2 && c326430CkA != null) {
                        return null;
                    }
                }
                String str2 = this.pattern;
                Intrinsics.checkNotNull(str2);
                Regex regex = new Regex(str2);
                MatchResult matchResultFind$default = Regex.find$default(regex, origin, 0, 2, null);
                if (matchResultFind$default == null) {
                    return null;
                }
                try {
                    String strLIZ = LIZ(matchResultFind$default, c326430CkA);
                    if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Object obj2 = strLIZ;
                    if (!(!z2)) {
                        obj2 = null;
                    }
                    Result.m1866constructorimpl(obj2);
                    obj = obj2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.tra5.ImageUrlTransformRule", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj3 = obj;
                if (zM1872isFailureimpl) {
                    obj3 = null;
                }
                String str3 = (String) obj3;
                if (str3 == null) {
                    return null;
                }
                String strReplace = regex.replace(origin, str3);
                if (!StringsKt__StringsKt.isBlank(strReplace) && !Intrinsics.areEqual(strReplace, origin)) {
                    z3 = true;
                }
                if (z3) {
                    return strReplace;
                }
            }
        }
        return null;
    }
}
