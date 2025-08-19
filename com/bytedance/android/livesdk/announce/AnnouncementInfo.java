package com.bytedance.android.livesdk.announce;

import O.O;
import X.AnonymousClass1893;
import X.C182W;
import X.C182Z;
import com.GlobalProxyLancet;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.api.appointment.AnnouncementAnchorGetResponse.Data")
/* loaded from: classes39.dex */
public class AnnouncementInfo implements Serializable {

    @SerializedName("all_group_list")
    public List<AnnouncementFanGroupInfo> allFanGroupList;
    public List<Long> allGroupIdList;

    @SerializedName("announcement_id")
    public Long announcementId;

    @SerializedName("audit_status")
    public int auditStatus;

    @SerializedName("auto_publish_highlight")
    public Integer autoPublishSwitch;

    @SerializedName("available")
    public Boolean available;

    @SerializedName("ban_finish_time")
    public long banFinishTime;

    @SerializedName("ban_type")
    public int banType;

    @SerializedName("banned")
    public int bannedStatus;

    @SerializedName("group_id_list")
    public List<Long> checkedGroupIdList;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @IgnoreProtoFieldCheck
    public C182W dateInfo;
    public boolean editAutoPublishSwitch;
    public boolean editContent;
    public boolean editFanGroupList;
    public boolean editFanGroupRemindTime;
    public boolean editFanGroupSwitch;
    public boolean editTime;
    public boolean editVideoBind;

    @IgnoreProtoFieldCheck
    @SerializedName("expire_time")
    public Long expireTime;

    @SerializedName("faction_broker_id")
    public Long factionBrokerId;

    @SerializedName("group_remind_time")
    public Long groupRemindTime;

    @SerializedName("group_switch")
    public boolean groupSwitch;

    @IgnoreProtoFieldCheck
    @SerializedName("highest_priority")
    public Boolean highestPriority;

    @IgnoreProtoFieldCheck
    @SerializedName("hint")
    public AnonymousClass1893 hint;

    @SerializedName("appointment_container_open")
    public Boolean isHighlightOn;

    @IgnoreProtoFieldCheck
    @SerializedName("is_single")
    public Boolean isSingle;

    @SerializedName("update_limit")
    public int maxEditContentTime;

    @IgnoreProtoFieldCheck
    @SerializedName("next_live_start_time")
    public Long nextLiveStartTime;

    @IgnoreProtoFieldCheck
    @SerializedName("next_live_start_time_str")
    public String nextLiveStartTimeStr;

    @SerializedName("reach_update_limit")
    public boolean reachMaxUpdateLimit;

    @SerializedName("red_packets")
    public List<RedPacket> redPackets;

    @SerializedName("scheduled_date")
    public long scheduledDate;

    @SerializedName("scheduled_time")
    public long scheduledTime;

    @SerializedName("scheduled_time_text")
    public String scheduledTimeText;

    @SerializedName("scheduled_weekdays")
    public List<Integer> scheduledWeekDays;
    public List<Long> selectedVideoItemIds;

    @SerializedName("sticker_ban")
    public boolean stickerBan;

    @SerializedName("sticker_ban_toast")
    public String stickerBanToast;

    @SerializedName("subscribe_info")
    public AnnouncementSubscribeInfo subscribeInfo;

    @SerializedName("switch_can_open")
    public Boolean switchCanOpen;

    @SerializedName("switch")
    public Boolean switchStatus;
    public String tip;
    public String tipUrl;
    public String urlDesc;

    @SerializedName("video_item_ids")
    public List<Long> videoItemIds;

    public boolean containRedPackage() {
        List<RedPacket> list = this.redPackets;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public Integer getAutoPublishStatus() {
        if (this.autoPublishSwitch.intValue() != 1) {
            return 104;
        }
        return getPublishStatus();
    }

    public String getRedPacketOrderNo() {
        if (containRedPackage()) {
            return this.redPackets.get(0).orderNo;
        }
        return "";
    }

    public String getRedPacketPrompt() {
        if (containRedPackage()) {
            return this.redPackets.get(0).prompt;
        }
        return "";
    }

    public boolean hasValidAnnouncement() {
        if (this.auditStatus == 3 && isValid() && this.available.booleanValue()) {
            return true;
        }
        return false;
    }

    public void initDateInfo() {
        String str = this.scheduledTimeText;
        if (str != null && !str.isEmpty()) {
            this.dateInfo = generateDateInfo(this.scheduledTimeText);
        } else {
            this.dateInfo = new C182W();
        }
    }

    public boolean isValid() {
        if (this.scheduledWeekDays.isEmpty() && this.scheduledDate == 0) {
            return false;
        }
        return true;
    }

    public boolean isValidForPushDialog() {
        if (hasValidAnnouncement() && this.switchStatus.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean canPublish() {
        if (isValid() && this.switchStatus.booleanValue() && this.available.booleanValue() && this.auditStatus == 3 && !this.isHighlightOn.booleanValue()) {
            return true;
        }
        return false;
    }

    public void generateAllGroupIdList() {
        this.allGroupIdList.clear();
        for (int i = 0; i < this.allFanGroupList.size(); i++) {
            this.allGroupIdList.add(Long.valueOf(this.allFanGroupList.get(i).groupId));
        }
    }

    public Long toTimeMs() {
        new StringBuilder();
        try {
            return Long.valueOf(Long.parseLong(O.C(this.nextLiveStartTime.toString(), "000")));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann32", "ttims", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0L;
        }
    }

    public AnnouncementInfo copy() {
        AnnouncementInfo announcementInfo = new AnnouncementInfo();
        announcementInfo.content = this.content;
        announcementInfo.scheduledTimeText = this.scheduledTimeText;
        announcementInfo.groupSwitch = this.groupSwitch;
        announcementInfo.checkedGroupIdList = new ArrayList();
        Iterator<Long> it = this.checkedGroupIdList.iterator();
        while (it.hasNext()) {
            announcementInfo.checkedGroupIdList.add(Long.valueOf(it.next().longValue()));
        }
        announcementInfo.scheduledWeekDays = new ArrayList();
        Iterator<Integer> it2 = this.scheduledWeekDays.iterator();
        while (it2.hasNext()) {
            announcementInfo.scheduledWeekDays.add(Integer.valueOf(it2.next().intValue()));
        }
        announcementInfo.scheduledDate = this.scheduledDate;
        announcementInfo.scheduledTime = this.scheduledTime;
        announcementInfo.autoPublishSwitch = this.autoPublishSwitch;
        announcementInfo.expireTime = this.expireTime;
        announcementInfo.groupRemindTime = this.groupRemindTime;
        return announcementInfo;
    }

    public Integer getPublishStatus() {
        if (this.isHighlightOn.booleanValue()) {
            return 101;
        }
        if (!isValid()) {
            return 102;
        }
        if (!this.switchStatus.booleanValue()) {
            return 103;
        }
        if (!this.available.booleanValue()) {
            return 105;
        }
        if (this.auditStatus != 3) {
            return 106;
        }
        return 0;
    }

    public AnnouncementInfo() {
        Boolean bool = Boolean.FALSE;
        this.available = bool;
        this.switchStatus = bool;
        this.switchCanOpen = bool;
        this.bannedStatus = 0;
        this.banFinishTime = 0L;
        this.banType = 0;
        this.scheduledTime = 0L;
        this.scheduledDate = 0L;
        this.scheduledWeekDays = new ArrayList();
        this.scheduledTimeText = "";
        this.content = "";
        this.auditStatus = 3;
        this.maxEditContentTime = 3;
        this.reachMaxUpdateLimit = false;
        this.groupSwitch = false;
        this.checkedGroupIdList = new ArrayList();
        this.allFanGroupList = new ArrayList();
        this.redPackets = new ArrayList();
        this.groupRemindTime = -1L;
        this.factionBrokerId = 0L;
        this.isSingle = bool;
        this.highestPriority = bool;
        this.nextLiveStartTime = 0L;
        this.nextLiveStartTimeStr = "";
        this.hint = null;
        this.expireTime = 0L;
        this.subscribeInfo = new AnnouncementSubscribeInfo();
        this.isHighlightOn = bool;
        this.autoPublishSwitch = 1;
        this.announcementId = -1L;
        this.videoItemIds = new ArrayList();
        this.selectedVideoItemIds = new ArrayList();
        this.tip = "";
        this.tipUrl = "";
        this.urlDesc = "查看示例";
        this.allGroupIdList = new ArrayList();
        this.editContent = false;
        this.editTime = false;
        this.editFanGroupList = false;
        this.editFanGroupRemindTime = false;
        this.editFanGroupSwitch = false;
        this.editAutoPublishSwitch = false;
        this.editVideoBind = false;
    }

    public AnnouncementInfo copyOpt() {
        AnnouncementInfo announcementInfo = new AnnouncementInfo();
        announcementInfo.content = this.content;
        announcementInfo.scheduledTimeText = this.scheduledTimeText;
        announcementInfo.groupSwitch = this.groupSwitch;
        announcementInfo.checkedGroupIdList = new ArrayList();
        Iterator<Long> it = this.checkedGroupIdList.iterator();
        while (it.hasNext()) {
            announcementInfo.checkedGroupIdList.add(Long.valueOf(it.next().longValue()));
        }
        announcementInfo.scheduledWeekDays = new ArrayList();
        Iterator<Integer> it2 = this.scheduledWeekDays.iterator();
        while (it2.hasNext()) {
            announcementInfo.scheduledWeekDays.add(Integer.valueOf(it2.next().intValue()));
        }
        announcementInfo.scheduledDate = this.scheduledDate;
        announcementInfo.scheduledTime = this.scheduledTime;
        announcementInfo.autoPublishSwitch = this.autoPublishSwitch;
        announcementInfo.expireTime = this.expireTime;
        announcementInfo.groupRemindTime = this.groupRemindTime;
        announcementInfo.redPackets = new ArrayList();
        List<RedPacket> list = this.redPackets;
        if (list != null && !list.isEmpty()) {
            for (RedPacket redPacket : this.redPackets) {
                RedPacket redPacket2 = new RedPacket();
                redPacket2.prompt = redPacket.prompt;
                redPacket2.currency = redPacket.currency;
                redPacket2.orderNo = redPacket.orderNo;
                redPacket2.amount = redPacket.amount;
                announcementInfo.redPackets.add(redPacket2);
            }
        }
        return announcementInfo;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnouncementInfo{available=");
        sb.append(this.available);
        sb.append(", switchStatus=");
        sb.append(this.switchStatus);
        sb.append(", switchCanOpen=");
        sb.append(this.switchCanOpen);
        sb.append(", bannedStatus=");
        sb.append(this.bannedStatus);
        sb.append(", banFinishTime=");
        sb.append(this.banFinishTime);
        sb.append(", banType=");
        sb.append(this.banType);
        sb.append(", stickerBan=");
        sb.append(this.stickerBan);
        sb.append(", stickerBanToast='");
        sb.append(this.stickerBanToast);
        sb.append('\'');
        sb.append(", scheduledTime=");
        sb.append(this.scheduledTime);
        sb.append(", scheduledDate=");
        sb.append(this.scheduledDate);
        sb.append(", scheduledWeekDays=");
        sb.append(this.scheduledWeekDays);
        sb.append(", scheduledTimeText='");
        sb.append(this.scheduledTimeText);
        sb.append('\'');
        sb.append(", content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append(", auditStatus=");
        sb.append(this.auditStatus);
        sb.append(", maxEditContentTime=");
        sb.append(this.maxEditContentTime);
        sb.append(", reachMaxUpdateLimit=");
        sb.append(this.reachMaxUpdateLimit);
        sb.append(", groupSwitch=");
        sb.append(this.groupSwitch);
        sb.append(", checkedGroupIdList=");
        sb.append(this.checkedGroupIdList);
        sb.append(", allFanGroupList=");
        sb.append(this.allFanGroupList);
        sb.append(", groupRemindTime=");
        sb.append(this.groupRemindTime);
        sb.append(", subscribeInfo=");
        sb.append(this.subscribeInfo);
        sb.append(", isHighlightOn=");
        sb.append(this.isHighlightOn);
        sb.append(", tip='");
        sb.append(this.tip);
        sb.append('\'');
        sb.append(", tipUrl='");
        sb.append(this.tipUrl);
        sb.append('\'');
        sb.append(", urlDesc='");
        sb.append(this.urlDesc);
        sb.append('\'');
        sb.append(", editContent=");
        sb.append(this.editContent);
        sb.append(", editTime=");
        sb.append(this.editTime);
        sb.append(", editFanGroupList=");
        sb.append(this.editFanGroupList);
        sb.append(", editFanGroupRemindTime=");
        sb.append(this.editFanGroupRemindTime);
        sb.append(", editFanGroupSwitch=");
        sb.append(this.editFanGroupSwitch);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean redPacketChanged(AnnouncementInfo announcementInfo) {
        int size;
        int size2;
        List<RedPacket> list = this.redPackets;
        if (list != null && !list.isEmpty()) {
            size = this.redPackets.size();
        } else {
            size = 0;
        }
        List<RedPacket> list2 = announcementInfo.redPackets;
        if (list2 != null && !list2.isEmpty()) {
            size2 = announcementInfo.redPackets.size();
        } else {
            size2 = 0;
        }
        if (size != size2) {
            return true;
        }
        if (size == 1) {
            if (size2 == 1) {
                return !this.redPackets.get(0).orderNo.equals(announcementInfo.redPackets.get(0).orderNo);
            }
        } else if (size == 0 && size2 == 0) {
            return false;
        }
        return true;
    }

    public C182W generateDateInfo(String str) {
        Date date = null;
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HHmm");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.scheduledTime);
            sb.append("");
            String strRelease = StringBuilderCache.release(sb);
            int length = 4 - strRelease.length();
            for (int i = 0; i < length; i++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("0");
                sb2.append(strRelease);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (this.scheduledDate != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.scheduledDate);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append(strRelease);
                date = simpleDateFormat.parse(StringBuilderCache.release(sb3));
            } else {
                List<Integer> list = this.scheduledWeekDays;
                if (list != null && !list.isEmpty()) {
                    String str2 = new SimpleDateFormat("yyyyMMdd").format(new Date());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str2);
                    sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb4.append(strRelease);
                    date = simpleDateFormat.parse(StringBuilderCache.release(sb4));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann4.ann32", "gedai", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.scheduledWeekDays.iterator();
        while (it.hasNext()) {
            String str3 = AnnouncementTimeHelper.LIZ.getNameMap().get(it.next());
            if (str3 != null && !str3.isEmpty()) {
                arrayList.add(new C182Z(str3, true));
            }
        }
        return new C182W(date, arrayList, str, this.scheduledWeekDays);
    }
}
