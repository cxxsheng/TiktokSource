package com.bytedance.android.ec.core.imagex.transform;

import X.C1886840z5j;
import X.C317450CPs;
import X.C326430CkA;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ImageUrlTransformRules implements Serializable {
    public static final C317450CPs Companion = new Object() { // from class: X.0CPs
    };
    public static final long serialVersionUID = 1;

    @SerializedName("default_rules")
    public List<ImageUrlTransformRule> defaultRules;

    @SerializedName("filters")
    public TransformRuleFilter[] filters;

    @SerializedName("transform_rules")
    public Map<String, ? extends List<ImageUrlTransformRule>> transformRules;

    /* loaded from: classes32.dex */
    public static final class TransformRuleFilter implements Serializable {
        public static final C1886840z5j Companion = new Object() { // from class: X.0z5j
        };
        public static final long serialVersionUID = 1;

        @SerializedName("filter_type")
        public Integer filterType;

        @SerializedName("group_index")
        public Integer groupIndex;

        @SerializedName("pattern")
        public String pattern;

        @SerializedName("target_rule")
        public String targetRule;

        public final Integer getFilterType() {
            return this.filterType;
        }

        public final Integer getGroupIndex() {
            return this.groupIndex;
        }

        public final String getPattern() {
            return this.pattern;
        }

        public final String getTargetRule() {
            return this.targetRule;
        }

        public final void setFilterType(Integer num) {
            this.filterType = num;
        }

        public final void setGroupIndex(Integer num) {
            this.groupIndex = num;
        }

        public final void setPattern(String str) {
            this.pattern = str;
        }

        public final void setTargetRule(String str) {
            this.targetRule = str;
        }

        public final String keyOfRule(String origin) {
            String str;
            Integer num;
            Intrinsics.checkNotNullParameter(origin, "origin");
            if (!StringsKt__StringsKt.isBlank(origin) && (str = this.pattern) != null && !StringsKt__StringsKt.isBlank(str) && this.filterType != null) {
                String str2 = this.pattern;
                Intrinsics.checkNotNull(str2);
                MatchResult matchResultFind$default = Regex.find$default(new Regex(str2), origin, 0, 2, null);
                if (matchResultFind$default != null && (num = this.filterType) != null) {
                    if (num.intValue() == 0) {
                        Integer num2 = this.groupIndex;
                        if (num2 == null) {
                            return null;
                        }
                        int iIntValue = num2.intValue();
                        List<String> groupValues = matchResultFind$default.getGroupValues();
                        if (iIntValue < 0 || iIntValue >= groupValues.size()) {
                            return null;
                        }
                        return groupValues.get(iIntValue);
                    }
                    if (num.intValue() == 1) {
                        return StringUtilsKt.takeIfNotEmpty(this.targetRule);
                    }
                }
            }
            return null;
        }
    }

    public final List<ImageUrlTransformRule> getDefaultRules() {
        return this.defaultRules;
    }

    public final TransformRuleFilter[] getFilters() {
        return this.filters;
    }

    public final Map<String, List<ImageUrlTransformRule>> getTransformRules() {
        return this.transformRules;
    }

    public final void setDefaultRules(List<ImageUrlTransformRule> list) {
        this.defaultRules = list;
    }

    public final void setFilters(TransformRuleFilter[] transformRuleFilterArr) {
        this.filters = transformRuleFilterArr;
    }

    public final void setTransformRules(Map<String, ? extends List<ImageUrlTransformRule>> map) {
        this.transformRules = map;
    }

    public final String transform(String origin, C326430CkA c326430CkA) {
        boolean z;
        TransformRuleFilter[] transformRuleFilterArr;
        Map<String, ? extends List<ImageUrlTransformRule>> map;
        List<ImageUrlTransformRule> list;
        Intrinsics.checkNotNullParameter(origin, "origin");
        TransformRuleFilter[] transformRuleFilterArr2 = this.filters;
        if (transformRuleFilterArr2 != null && transformRuleFilterArr2.length != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            list = this.defaultRules;
        } else {
            Map<String, ? extends List<ImageUrlTransformRule>> map2 = this.transformRules;
            if (map2 != null && !map2.isEmpty() && (transformRuleFilterArr = this.filters) != null) {
                String str = null;
                for (TransformRuleFilter transformRuleFilter : transformRuleFilterArr) {
                    String strKeyOfRule = transformRuleFilter.keyOfRule(origin);
                    if (strKeyOfRule != null && !StringsKt__StringsKt.isBlank(strKeyOfRule)) {
                        str = strKeyOfRule;
                    }
                }
                if (str != null && !StringsKt__StringsKt.isBlank(str) && (map = this.transformRules) != null) {
                    list = map.get(str);
                }
            }
            return null;
        }
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            String str2 = null;
            while (it.hasNext()) {
                String strTransform = ((ImageUrlTransformRule) it.next()).transform(origin, c326430CkA);
                if (strTransform != null && !StringsKt__StringsKt.isBlank(strTransform)) {
                    str2 = strTransform;
                }
            }
            if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                return null;
            }
            return str2;
        }
        return null;
    }
}
