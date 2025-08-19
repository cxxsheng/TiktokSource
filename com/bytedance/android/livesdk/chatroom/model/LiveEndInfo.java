package com.bytedance.android.livesdk.chatroom.model;

import X.C0B27;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.EndingPageScheduleButton;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveEndInfo {

    @SerializedName("anchor_info")
    public final EndingPageAnchorInfo anchorInfo;

    @SerializedName("appointment_list")
    public final List<Appointment> appointmentList;

    @SerializedName("ending_page_card")
    public final EndingPageCardInfo endCardInfo;

    @SerializedName("ending_replay_info")
    public final LiveEndingReplayInfo endReplayInfo;

    @SerializedName("guide_card_info")
    public final EndingPageGuideCardInfo guideCardInfo;

    @SerializedName("next_wait_seconds")
    public final Long nextWaitSeconds;

    @SerializedName("live_preview_video")
    public final EndLivePreviewVideo previewVideo;

    @SerializedName("recommend_room")
    public final RecommendedRooms recommendedRooms;

    @SerializedName("decoration_reservation")
    public final EndingPageReservation reservation;

    @SerializedName("schedule_button")
    public final EndingPageScheduleButton scheduleButton;
    public C0B27 tabliveGuideData;

    public final LiveEndInfo copy(EndingPageAnchorInfo endingPageAnchorInfo, Long l, RecommendedRooms recommendedRooms, List<? extends Appointment> list, EndingPageReservation endingPageReservation, LiveEndingReplayInfo liveEndingReplayInfo, EndingPageCardInfo endingPageCardInfo, EndLivePreviewVideo endLivePreviewVideo, EndingPageGuideCardInfo endingPageGuideCardInfo, EndingPageScheduleButton endingPageScheduleButton) {
        return new LiveEndInfo(endingPageAnchorInfo, l, recommendedRooms, list, endingPageReservation, liveEndingReplayInfo, endingPageCardInfo, endLivePreviewVideo, endingPageGuideCardInfo, endingPageScheduleButton);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveEndInfo)) {
            return false;
        }
        LiveEndInfo liveEndInfo = (LiveEndInfo) obj;
        return Intrinsics.areEqual(this.anchorInfo, liveEndInfo.anchorInfo) && Intrinsics.areEqual(this.nextWaitSeconds, liveEndInfo.nextWaitSeconds) && Intrinsics.areEqual(this.recommendedRooms, liveEndInfo.recommendedRooms) && Intrinsics.areEqual(this.appointmentList, liveEndInfo.appointmentList) && Intrinsics.areEqual(this.reservation, liveEndInfo.reservation) && Intrinsics.areEqual(this.endReplayInfo, liveEndInfo.endReplayInfo) && Intrinsics.areEqual(this.endCardInfo, liveEndInfo.endCardInfo) && Intrinsics.areEqual(this.previewVideo, liveEndInfo.previewVideo) && Intrinsics.areEqual(this.guideCardInfo, liveEndInfo.guideCardInfo) && Intrinsics.areEqual(this.scheduleButton, liveEndInfo.scheduleButton);
    }

    public int hashCode() {
        EndingPageAnchorInfo endingPageAnchorInfo = this.anchorInfo;
        int iHashCode = (endingPageAnchorInfo == null ? 0 : endingPageAnchorInfo.hashCode()) * 31;
        Long l = this.nextWaitSeconds;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        RecommendedRooms recommendedRooms = this.recommendedRooms;
        int iHashCode3 = (iHashCode2 + (recommendedRooms == null ? 0 : recommendedRooms.hashCode())) * 31;
        List<Appointment> list = this.appointmentList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        EndingPageReservation endingPageReservation = this.reservation;
        int iHashCode5 = (iHashCode4 + (endingPageReservation == null ? 0 : endingPageReservation.hashCode())) * 31;
        LiveEndingReplayInfo liveEndingReplayInfo = this.endReplayInfo;
        int iHashCode6 = (iHashCode5 + (liveEndingReplayInfo == null ? 0 : liveEndingReplayInfo.hashCode())) * 31;
        EndingPageCardInfo endingPageCardInfo = this.endCardInfo;
        int iHashCode7 = (iHashCode6 + (endingPageCardInfo == null ? 0 : endingPageCardInfo.hashCode())) * 31;
        EndLivePreviewVideo endLivePreviewVideo = this.previewVideo;
        int iHashCode8 = (iHashCode7 + (endLivePreviewVideo == null ? 0 : endLivePreviewVideo.hashCode())) * 31;
        EndingPageGuideCardInfo endingPageGuideCardInfo = this.guideCardInfo;
        int iHashCode9 = (iHashCode8 + (endingPageGuideCardInfo == null ? 0 : endingPageGuideCardInfo.hashCode())) * 31;
        EndingPageScheduleButton endingPageScheduleButton = this.scheduleButton;
        return iHashCode9 + (endingPageScheduleButton != null ? endingPageScheduleButton.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEndInfo(anchorInfo=");
        sb.append(this.anchorInfo);
        sb.append(", nextWaitSeconds=");
        sb.append(this.nextWaitSeconds);
        sb.append(", recommendedRooms=");
        sb.append(this.recommendedRooms);
        sb.append(", appointmentList=");
        sb.append(this.appointmentList);
        sb.append(", reservation=");
        sb.append(this.reservation);
        sb.append(", endReplayInfo=");
        sb.append(this.endReplayInfo);
        sb.append(", endCardInfo=");
        sb.append(this.endCardInfo);
        sb.append(", previewVideo=");
        sb.append(this.previewVideo);
        sb.append(", guideCardInfo=");
        sb.append(this.guideCardInfo);
        sb.append(", scheduleButton=");
        sb.append(this.scheduleButton);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EndingPageAnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public final List<Appointment> getAppointmentList() {
        return this.appointmentList;
    }

    public final EndingPageCardInfo getEndCardInfo() {
        return this.endCardInfo;
    }

    public final LiveEndingReplayInfo getEndReplayInfo() {
        return this.endReplayInfo;
    }

    public final EndingPageGuideCardInfo getGuideCardInfo() {
        return this.guideCardInfo;
    }

    public final Long getNextWaitSeconds() {
        return this.nextWaitSeconds;
    }

    public final EndLivePreviewVideo getPreviewVideo() {
        return this.previewVideo;
    }

    public final RecommendedRooms getRecommendedRooms() {
        return this.recommendedRooms;
    }

    public final EndingPageReservation getReservation() {
        return this.reservation;
    }

    public final EndingPageScheduleButton getScheduleButton() {
        return this.scheduleButton;
    }

    public final C0B27 getTabliveGuideData() {
        return this.tabliveGuideData;
    }

    public LiveEndInfo() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean canShowTabliveGuideView() {
        List<Room> listLIZJ;
        C0B27 c0b27 = this.tabliveGuideData;
        if (c0b27 != null && (listLIZJ = c0b27.LIZJ()) != null) {
            return !listLIZJ.isEmpty();
        }
        return false;
    }

    public final String hasSpecialInsertedRoom() {
        Map<Long, Long> sources;
        List<IRoom> rooms;
        RecommendedRooms recommendedRooms = this.recommendedRooms;
        if (recommendedRooms == null || (sources = recommendedRooms.getSources()) == null || (rooms = this.recommendedRooms.getRooms()) == null) {
            return "0";
        }
        Iterator<T> it = rooms.iterator();
        while (it.hasNext()) {
            Long l = sources.get(Long.valueOf(((IRoom) it.next()).getId()));
            if (l != null && l.longValue() == 1) {
                return ProfileManager.VERSION;
            }
        }
        return "0";
    }

    public final void setTabliveGuideData(C0B27 c0b27) {
        this.tabliveGuideData = c0b27;
    }

    public final boolean roomInInsertList(long j) {
        Map<Long, Long> sources;
        Set<Map.Entry<Long, Long>> setEntrySet;
        RecommendedRooms recommendedRooms = this.recommendedRooms;
        if (recommendedRooms != null && (sources = recommendedRooms.getSources()) != null && (setEntrySet = sources.entrySet()) != null) {
            for (Object obj : setEntrySet) {
                Map.Entry entry = (Map.Entry) obj;
                if (((Number) entry.getKey()).longValue() == j && ((Number) entry.getValue()).longValue() == 1) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveEndInfo(EndingPageAnchorInfo endingPageAnchorInfo, Long l, RecommendedRooms recommendedRooms, List<? extends Appointment> list, EndingPageReservation endingPageReservation, LiveEndingReplayInfo liveEndingReplayInfo, EndingPageCardInfo endingPageCardInfo, EndLivePreviewVideo endLivePreviewVideo, EndingPageGuideCardInfo endingPageGuideCardInfo, EndingPageScheduleButton endingPageScheduleButton) {
        this.anchorInfo = endingPageAnchorInfo;
        this.nextWaitSeconds = l;
        this.recommendedRooms = recommendedRooms;
        this.appointmentList = list;
        this.reservation = endingPageReservation;
        this.endReplayInfo = liveEndingReplayInfo;
        this.endCardInfo = endingPageCardInfo;
        this.previewVideo = endLivePreviewVideo;
        this.guideCardInfo = endingPageGuideCardInfo;
        this.scheduleButton = endingPageScheduleButton;
    }
}
