package com.bd.im.model.group.join;

import X.C1843890xyS;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes31.dex */
public final class GetGroupNormalRecommendResponse extends BaseResponse {

    @SerializedName("recommend_group_list")
    public List<RecommendNormalGroupStruct> a;
    public transient boolean b;

    public static final class RecommendNormalGroupStruct implements Serializable {
        public static final C1843890xyS Companion = new Object() { // from class: X.0xyS
        };

        @SerializedName("action_schema")
        public final String actionSchema;

        @SerializedName("action_type")
        public final Integer actionType;

        @SerializedName("create_group_info")
        public final RecommendCreateGroupInfo createGroupInfo;

        @SerializedName("cut_icon_type")
        public final Integer cutIconType;

        @SerializedName("extra_info")
        public final Map<String, String> extraInfo;

        @SerializedName("group_icon")
        public final String groupIcon;

        @SerializedName("group_id")
        public final Long groupId;

        @SerializedName("group_member_count")
        public final Integer groupMemberCount;

        @SerializedName("group_name")
        public final String groupName;

        @SerializedName("group_owner_id")
        public final Long groupOwnerId;

        @SerializedName("group_owner_nickname")
        public final String groupOwnerNickname;

        @SerializedName("group_owner_sec_uid")
        public final Boolean groupOwnerSecUid;

        @SerializedName("join_group_info")
        public final JoinGroupInfo joinGroupInfo;

        @SerializedName("need_cut_icon")
        public final Boolean needCutIcon;

        @SerializedName("need_default_invitee_selected")
        public final Boolean needDefaultInviteeSelected;

        @SerializedName("recommend_hint")
        public final String recommendHint;

        @SerializedName("recommend_hint_template")
        public final String recommendHintTemplate;

        @SerializedName("recommend_hint_template_values")
        public final List<TemplateValue> recommendHintTemplateValues;

        @SerializedName("recommend_icon_user_ids")
        public final List<Long> recommendIconUserIds;

        @SerializedName("recommend_id")
        public final String recommendId;

        @SerializedName("recommend_reason_user_map")
        public final Map<String, List<String>> recommendReasonUserMap;

        @SerializedName("recommend_tag")
        public final String recommendTag;

        @SerializedName("recommend_time")
        public final Long recommendTime;

        @SerializedName("recommend_type")
        public final Integer recommendType;

        @SerializedName("recommend_user_ids")
        public final List<Long> recommendUserIds;

        @SerializedName("selected_invitee_number")
        public final Integer selectedInviteeNumber;

        @SerializedName("show_time_on_cell")
        public final boolean showTimestamp;

        @SerializedName("trace_params")
        public final Map<String, String> traceParams;

        @SerializedName("unread_count")
        public Integer unReadCount;

        /* loaded from: classes26.dex */
        public static final class JoinGroupInfo implements Serializable {

            @SerializedName("join_group_ext")
            public final HashMap<String, String> ext;

            @SerializedName("secret_type")
            public final Integer secretType;

            public final HashMap<String, String> getExt() {
                return this.ext;
            }

            public final Integer getSecretType() {
                return this.secretType;
            }
        }

        /* loaded from: classes26.dex */
        public static final class RecommendCreateGroupInfo implements Serializable {

            @SerializedName("create_group_ext")
            public final HashMap<String, String> createGroupExt;

            public final HashMap<String, String> getCreateGroupExt() {
                return this.createGroupExt;
            }
        }

        public static final class TemplateValue implements Serializable {

            @SerializedName("value")
            public final String value;

            @SerializedName("value_type")
            public final Integer valueType;

            public final String getValue() {
                return this.value;
            }

            public final Integer getValueType() {
                return this.valueType;
            }
        }

        public final String getActionSchema() {
            return this.actionSchema;
        }

        public final Integer getActionType() {
            return this.actionType;
        }

        public final RecommendCreateGroupInfo getCreateGroupInfo() {
            return this.createGroupInfo;
        }

        public final Integer getCutIconType() {
            return this.cutIconType;
        }

        public final Map<String, String> getExtraInfo() {
            return this.extraInfo;
        }

        public final String getGroupIcon() {
            return this.groupIcon;
        }

        public final Long getGroupId() {
            return this.groupId;
        }

        public final Integer getGroupMemberCount() {
            return this.groupMemberCount;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final Long getGroupOwnerId() {
            return this.groupOwnerId;
        }

        public final String getGroupOwnerNickname() {
            return this.groupOwnerNickname;
        }

        public final Boolean getGroupOwnerSecUid() {
            return this.groupOwnerSecUid;
        }

        public final JoinGroupInfo getJoinGroupInfo() {
            return this.joinGroupInfo;
        }

        public final Boolean getNeedCutIcon() {
            return this.needCutIcon;
        }

        public final Boolean getNeedDefaultInviteeSelected() {
            return this.needDefaultInviteeSelected;
        }

        public final String getRecommendHint() {
            return this.recommendHint;
        }

        public final String getRecommendHintTemplate() {
            return this.recommendHintTemplate;
        }

        public final List<TemplateValue> getRecommendHintTemplateValues() {
            return this.recommendHintTemplateValues;
        }

        public final List<Long> getRecommendIconUserIds() {
            return this.recommendIconUserIds;
        }

        public final String getRecommendId() {
            return this.recommendId;
        }

        public final Map<String, List<String>> getRecommendReasonUserMap() {
            return this.recommendReasonUserMap;
        }

        public final String getRecommendTag() {
            return this.recommendTag;
        }

        public final Long getRecommendTime() {
            return this.recommendTime;
        }

        public final Integer getRecommendType() {
            return this.recommendType;
        }

        public final List<Long> getRecommendUserIds() {
            return this.recommendUserIds;
        }

        public final Integer getSelectedInviteeNumber() {
            return this.selectedInviteeNumber;
        }

        public final boolean getShowTimestamp() {
            return this.showTimestamp;
        }

        public final Map<String, String> getTraceParams() {
            return this.traceParams;
        }

        public final Integer getUnReadCount() {
            return this.unReadCount;
        }

        public final boolean avatarNormal() {
            Integer num = this.cutIconType;
            int value = GenerateIconType.NORMAL.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final String getRecommendReasonMob() {
            if (isGuideCreateFirstGroup()) {
                return "create_first_group";
            }
            if (isMentionRecommendCreateGroup()) {
                return "mention_multiple_friends";
            }
            return "";
        }

        public final long getRecommendTimeMs() {
            Long l = this.recommendTime;
            if (l != null) {
                return l.longValue() * 1000;
            }
            return System.currentTimeMillis();
        }

        public final String getUniqueIdentifier() {
            if (!TextUtils.isEmpty(this.recommendId)) {
                return this.recommendId;
            }
            if (!TextUtils.isEmpty(String.valueOf(this.groupId))) {
                return String.valueOf(this.groupId);
            }
            return null;
        }

        public final boolean isCreateGroup() {
            Integer num = this.actionType;
            int value = ActionTypeEnum.CREATE_GROUP.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final boolean isGuideCreateFirstGroup() {
            Integer num = this.recommendType;
            int value = RecommendTypeEnum.GUIDE_CREATE_FIRST_GROUP_RECOMMEND.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final boolean isJoinGroup() {
            Integer num = this.actionType;
            int value = ActionTypeEnum.JOIN_GROUP.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final boolean isMentionRecommendCreateGroup() {
            Integer num = this.recommendType;
            int value = RecommendTypeEnum.MENTION_RECOMMEND_CREATE_GROUP.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final boolean isRecommendCreateSchoolGroup() {
            Integer num = this.recommendType;
            int value = RecommendTypeEnum.RECOMMEND_CREATE_SCHOOL_GROUP.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final boolean isRecommendSchoolGroup() {
            Integer num = this.recommendType;
            int value = RecommendTypeEnum.SCHOOL_RECOMMEND.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final boolean openSchema() {
            Integer num = this.actionType;
            int value = ActionTypeEnum.SCHEMA.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }

        public final void setUnReadCount(Integer num) {
            this.unReadCount = num;
        }
    }

    public final List<RecommendNormalGroupStruct> LJJLIIIJLJLI() {
        return this.a;
    }

    public final void LJJLIIIJLLLLLLLZ(List<RecommendNormalGroupStruct> list) {
        this.a = list;
    }
}
