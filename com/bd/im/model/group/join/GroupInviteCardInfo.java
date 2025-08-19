package com.bd.im.model.group.join;

import X.C579060Mgf;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class GroupInviteCardInfo implements Serializable {
    public static final C579060Mgf Companion = new Object() { // from class: X.0Mgf
    };
    public transient Boolean a;
    public transient Boolean b;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_short_id")
    public String conversationShortId;

    @SerializedName("from_uid")
    public String fromUserId;

    @SerializedName("sec_from_uid")
    public String fromUserSecId;

    @SerializedName("group_create_type")
    public String groupCreateType;

    @SerializedName("group_icon")
    public UrlModel groupIcon;

    @SerializedName("group_name")
    public String groupName;

    @SerializedName("group_owner_nickname")
    public String groupOwnerNickname;

    @SerializedName("group_owner_uid")
    public String groupOwnerUid;

    @SerializedName("is_in")
    public Integer isInGroup;

    @SerializedName("need_cut_icon")
    public Integer needCutIcon;

    @SerializedName("sec_group_owner_uid")
    public String secGroupOwnerUid;

    @SerializedName("source")
    public Integer source;

    @SerializedName("ticket")
    public String ticket;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer scene = 0;

    @SerializedName("card_type")
    public Integer cardType = 0;

    @SerializedName("group_member_count")
    public Integer groupMemberCount = 0;

    public final Integer getCardType() {
        return this.cardType;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationShortId() {
        return this.conversationShortId;
    }

    public final String getFromUserId() {
        return this.fromUserId;
    }

    public final String getFromUserSecId() {
        return this.fromUserSecId;
    }

    public final String getGroupCreateType() {
        return this.groupCreateType;
    }

    public final UrlModel getGroupIcon() {
        return this.groupIcon;
    }

    public final Integer getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getGroupOwnerNickname() {
        return this.groupOwnerNickname;
    }

    public final String getGroupOwnerUid() {
        return this.groupOwnerUid;
    }

    public final Integer getNeedCutIcon() {
        return this.needCutIcon;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final String getSecGroupOwnerUid() {
        return this.secGroupOwnerUid;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final Integer isInGroup() {
        return this.isInGroup;
    }

    public final Boolean isInterestGroup() {
        return this.a;
    }

    public final Boolean isVipGroup() {
        return this.b;
    }

    public final boolean isInGroupChat() {
        Integer num = this.isInGroup;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isNeedCropGroupIcon() {
        Integer num = this.needCutIcon;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void setCardType(Integer num) {
        this.cardType = num;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(String str) {
        this.conversationShortId = str;
    }

    public final void setFromUserId(String str) {
        this.fromUserId = str;
    }

    public final void setFromUserSecId(String str) {
        this.fromUserSecId = str;
    }

    public final void setGroupCreateType(String str) {
        this.groupCreateType = str;
    }

    public final void setGroupIcon(UrlModel urlModel) {
        this.groupIcon = urlModel;
    }

    public final void setGroupMemberCount(Integer num) {
        this.groupMemberCount = num;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final void setGroupOwnerNickname(String str) {
        this.groupOwnerNickname = str;
    }

    public final void setGroupOwnerUid(String str) {
        this.groupOwnerUid = str;
    }

    public final void setInGroup(Integer num) {
        this.isInGroup = num;
    }

    public final void setInterestGroup(Boolean bool) {
        this.a = bool;
    }

    public final void setNeedCutIcon(Integer num) {
        this.needCutIcon = num;
    }

    public final void setScene(Integer num) {
        this.scene = num;
    }

    public final void setSecGroupOwnerUid(String str) {
        this.secGroupOwnerUid = str;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public final void setVipGroup(Boolean bool) {
        this.b = bool;
    }

    public final void copyFrom(GroupInviteCardInfo groupInviteCardInfo) {
        if (groupInviteCardInfo == null) {
            return;
        }
        this.groupIcon = groupInviteCardInfo.groupIcon;
        this.groupName = groupInviteCardInfo.groupName;
        this.fromUserId = groupInviteCardInfo.fromUserId;
        this.fromUserSecId = groupInviteCardInfo.fromUserSecId;
        this.conversationId = groupInviteCardInfo.conversationId;
        this.conversationShortId = groupInviteCardInfo.conversationShortId;
        this.groupCreateType = groupInviteCardInfo.groupCreateType;
        this.ticket = groupInviteCardInfo.ticket;
        this.source = groupInviteCardInfo.source;
        this.scene = groupInviteCardInfo.scene;
        this.cardType = groupInviteCardInfo.cardType;
        this.groupMemberCount = groupInviteCardInfo.groupMemberCount;
        this.groupOwnerUid = groupInviteCardInfo.groupOwnerUid;
        this.secGroupOwnerUid = groupInviteCardInfo.secGroupOwnerUid;
        this.groupOwnerNickname = groupInviteCardInfo.groupOwnerNickname;
        this.isInGroup = groupInviteCardInfo.isInGroup;
        this.needCutIcon = groupInviteCardInfo.needCutIcon;
    }
}
