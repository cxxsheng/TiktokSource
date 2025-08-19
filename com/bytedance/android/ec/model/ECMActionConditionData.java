package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECMActionConditionData implements Serializable {

    @SerializedName("action_tracker_condition")
    public List<RuleData> ruleDataList;

    public static final class RuleData {

        @SerializedName("action")
        public String LIZ;

        @SerializedName("life")
        public Integer LIZIZ;

        @SerializedName("rules")
        public final List<Rule> LIZJ;

        @SerializedName("is_auto_trigger")
        public final Integer LIZLLL;

        /* loaded from: classes35.dex */
        public static final class Rule {

            @SerializedName("condition")
            public int LIZ;

            @SerializedName("rule_id")
            public String LIZIZ;

            @SerializedName("is_cycle")
            public boolean LIZJ;

            @SerializedName("probability")
            public int LIZLLL = 100;

            public final int getCondition() {
                return this.LIZ;
            }

            public final int getProbability() {
                return this.LIZLLL;
            }

            public final String getRuleId() {
                return this.LIZIZ;
            }

            public final boolean isCycle() {
                return this.LIZJ;
            }
        }

        public final String getAction() {
            return this.LIZ;
        }

        public final Integer getLife() {
            return this.LIZIZ;
        }

        public final List<Rule> getRules() {
            return this.LIZJ;
        }

        public final Integer isAutoTrigger() {
            return this.LIZLLL;
        }
    }

    public final List<RuleData> getRuleDataList() {
        return this.ruleDataList;
    }

    public final void setRuleDataList(List<RuleData> list) {
        this.ruleDataList = list;
    }
}
