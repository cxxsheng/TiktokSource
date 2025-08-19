package com.bytedance.android.ec.model.playback;

import X.C620650OFw;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SearchExplainReplayParams implements Serializable {
    public static final C620650OFw Companion = new Object() { // from class: X.0OFw
    };
    public static final long serialVersionUID = 1;
    public final Serializable aweme;
    public final String commentaryInfo;
    public final String followStatus;
    public final LogExtraData logExtraData;
    public final PlaybackEventExtraData playbackExtraData;
    public final Integer replayVideoStartTime;
    public final String secAuthorId;
    public String tracker;
    public final String uid;
    public final Serializable userInfo;

    public final SearchExplainReplayParams copy(String str, Serializable serializable, String str2, String str3, String str4, LogExtraData logExtraData, String str5, PlaybackEventExtraData playbackEventExtraData, Serializable serializable2, Integer num) {
        return new SearchExplainReplayParams(str, serializable, str2, str3, str4, logExtraData, str5, playbackEventExtraData, serializable2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchExplainReplayParams)) {
            return false;
        }
        SearchExplainReplayParams searchExplainReplayParams = (SearchExplainReplayParams) obj;
        return Intrinsics.areEqual(this.commentaryInfo, searchExplainReplayParams.commentaryInfo) && Intrinsics.areEqual(this.userInfo, searchExplainReplayParams.userInfo) && Intrinsics.areEqual(this.uid, searchExplainReplayParams.uid) && Intrinsics.areEqual(this.secAuthorId, searchExplainReplayParams.secAuthorId) && Intrinsics.areEqual(this.followStatus, searchExplainReplayParams.followStatus) && Intrinsics.areEqual(this.logExtraData, searchExplainReplayParams.logExtraData) && Intrinsics.areEqual(this.tracker, searchExplainReplayParams.tracker) && Intrinsics.areEqual(this.playbackExtraData, searchExplainReplayParams.playbackExtraData) && Intrinsics.areEqual(this.aweme, searchExplainReplayParams.aweme) && Intrinsics.areEqual(this.replayVideoStartTime, searchExplainReplayParams.replayVideoStartTime);
    }

    public int hashCode() {
        String str = this.commentaryInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Serializable serializable = this.userInfo;
        int iHashCode2 = (iHashCode + (serializable == null ? 0 : serializable.hashCode())) * 31;
        String str2 = this.uid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secAuthorId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.followStatus;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LogExtraData logExtraData = this.logExtraData;
        int iHashCode6 = (iHashCode5 + (logExtraData == null ? 0 : logExtraData.hashCode())) * 31;
        String str5 = this.tracker;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PlaybackEventExtraData playbackEventExtraData = this.playbackExtraData;
        int iHashCode8 = (iHashCode7 + (playbackEventExtraData == null ? 0 : playbackEventExtraData.hashCode())) * 31;
        Serializable serializable2 = this.aweme;
        int iHashCode9 = (iHashCode8 + (serializable2 == null ? 0 : serializable2.hashCode())) * 31;
        Integer num = this.replayVideoStartTime;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchExplainReplayParams(commentaryInfo=");
        sb.append(this.commentaryInfo);
        sb.append(", userInfo=");
        sb.append(this.userInfo);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", secAuthorId=");
        sb.append(this.secAuthorId);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", logExtraData=");
        sb.append(this.logExtraData);
        sb.append(", tracker=");
        sb.append(this.tracker);
        sb.append(", playbackExtraData=");
        sb.append(this.playbackExtraData);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", replayVideoStartTime=");
        sb.append(this.replayVideoStartTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Serializable getAweme() {
        return this.aweme;
    }

    public final String getCommentaryInfo() {
        return this.commentaryInfo;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final LogExtraData getLogExtraData() {
        return this.logExtraData;
    }

    public final PlaybackEventExtraData getPlaybackExtraData() {
        return this.playbackExtraData;
    }

    public final Integer getReplayVideoStartTime() {
        return this.replayVideoStartTime;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getTracker() {
        return this.tracker;
    }

    public final String getUid() {
        return this.uid;
    }

    public final Serializable getUserInfo() {
        return this.userInfo;
    }

    public SearchExplainReplayParams() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setTracker(String str) {
        this.tracker = str;
    }

    public SearchExplainReplayParams(String str, Serializable serializable, String str2, String str3, String str4, LogExtraData logExtraData, String str5, PlaybackEventExtraData playbackEventExtraData, Serializable serializable2, Integer num) {
        this.commentaryInfo = str;
        this.userInfo = serializable;
        this.uid = str2;
        this.secAuthorId = str3;
        this.followStatus = str4;
        this.logExtraData = logExtraData;
        this.tracker = str5;
        this.playbackExtraData = playbackEventExtraData;
        this.aweme = serializable2;
        this.replayVideoStartTime = num;
    }
}
