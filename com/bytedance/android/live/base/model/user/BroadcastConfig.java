package com.bytedance.android.live.base.model.user;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.user.BroadcastConfig")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class BroadcastConfig extends FlexModelBase<IBroadcastConfig> implements IBroadcastConfig {

    @IgnoreProtoFieldCheck
    @SerializedName("appointment_id")
    public long appointmentId;

    @IgnoreProtoFieldCheck
    @SerializedName("next_scheduled_time")
    public long nextScheduledTime;

    @SerializedName("scheduled_days")
    public int scheduledDays;

    @SerializedName("scheduled_master_switch")
    public int scheduledMasterSwitch;

    @SerializedName("scheduled_notice_switch")
    public int scheduledNoticeSwitch;

    @SerializedName("scheduled_notice_switch_display")
    public int scheduledNoticeSwitchDisplay;

    @SerializedName("scheduled_profile_switch")
    public int scheduledProfileSwitch;

    @SerializedName("scheduled_time")
    public String scheduledTime;

    @SerializedName("scheduled_time_text")
    public String scheduledTimeText;

    @IgnoreProtoFieldCheck
    @SerializedName("scheduled_week_days")
    public List<Integer> scheduledWeekDays;

    @IgnoreProtoFieldCheck
    @SerializedName("subscribe_status")
    public boolean subscribeStatus;

    @Override // com.bytedance.android.live.base.model.user.IBroadcastConfig
    public int getScheduledMasterSwitch() {
        return this.scheduledMasterSwitch;
    }

    @Override // com.bytedance.android.live.base.model.user.IBroadcastConfig
    public String getScheduledTimeText() {
        return this.scheduledTimeText;
    }

    @Override // com.bytedance.android.live.base.model.user.IBroadcastConfig
    public List<Integer> getScheduledWeekDays() {
        return this.scheduledWeekDays;
    }

    public BroadcastConfig() {
        super(IBroadcastConfig.class);
    }

    @Override // com.bytedance.android.live.base.model.user.IBroadcastConfig
    public Long getAppointmentId() {
        return Long.valueOf(this.appointmentId);
    }

    @Override // com.bytedance.android.live.base.model.user.IBroadcastConfig
    public Long getNextScheduledTime() {
        return Long.valueOf(this.nextScheduledTime);
    }

    @Override // com.bytedance.android.live.base.model.user.IBroadcastConfig
    public Boolean getSubscribeStatus() {
        return Boolean.valueOf(this.subscribeStatus);
    }
}
