package com.bytedance.android.ec.model.live;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class LiveRoomArgument {
    public final String anchorId;
    public final String anchorSecId;
    public final String authorReputationScore;
    public String entranceInfo;
    public final boolean forceEntranceInfoOpt;
    public final boolean isFromFlowPage;
    public final boolean isFromLive;
    public final boolean isFromPlayback;
    public final boolean isFromProductDetail;
    public final boolean isFromSearch;
    public final boolean isLogin;
    public final boolean isReportClickProduct;
    public final String liveChannel;
    public final String newSourceType;
    public final JSONObject queryEntranceInfo;
    public final String roomId;

    public final LiveRoomArgument copy(String roomId, String anchorId, String anchorSecId, String liveChannel, String authorReputationScore, boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, boolean z5, boolean z6, boolean z7, JSONObject jSONObject, boolean z8) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecId, "anchorSecId");
        Intrinsics.checkNotNullParameter(liveChannel, "liveChannel");
        Intrinsics.checkNotNullParameter(authorReputationScore, "authorReputationScore");
        return new LiveRoomArgument(roomId, anchorId, anchorSecId, liveChannel, authorReputationScore, z, z2, z3, str, str2, z4, z5, z6, z7, jSONObject, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveRoomArgument)) {
            return false;
        }
        LiveRoomArgument liveRoomArgument = (LiveRoomArgument) obj;
        return Intrinsics.areEqual(this.roomId, liveRoomArgument.roomId) && Intrinsics.areEqual(this.anchorId, liveRoomArgument.anchorId) && Intrinsics.areEqual(this.anchorSecId, liveRoomArgument.anchorSecId) && Intrinsics.areEqual(this.liveChannel, liveRoomArgument.liveChannel) && Intrinsics.areEqual(this.authorReputationScore, liveRoomArgument.authorReputationScore) && this.isFromPlayback == liveRoomArgument.isFromPlayback && this.isLogin == liveRoomArgument.isLogin && this.isFromProductDetail == liveRoomArgument.isFromProductDetail && Intrinsics.areEqual(this.entranceInfo, liveRoomArgument.entranceInfo) && Intrinsics.areEqual(this.newSourceType, liveRoomArgument.newSourceType) && this.isFromLive == liveRoomArgument.isFromLive && this.forceEntranceInfoOpt == liveRoomArgument.forceEntranceInfoOpt && this.isFromSearch == liveRoomArgument.isFromSearch && this.isFromFlowPage == liveRoomArgument.isFromFlowPage && Intrinsics.areEqual(this.queryEntranceInfo, liveRoomArgument.queryEntranceInfo) && this.isReportClickProduct == liveRoomArgument.isReportClickProduct;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.roomId.hashCode() * 31) + this.anchorId.hashCode()) * 31) + this.anchorSecId.hashCode()) * 31) + this.liveChannel.hashCode()) * 31) + this.authorReputationScore.hashCode()) * 31) + (this.isFromPlayback ? 1231 : 1237)) * 31) + (this.isLogin ? 1231 : 1237)) * 31) + (this.isFromProductDetail ? 1231 : 1237)) * 31;
        String str = this.entranceInfo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.newSourceType;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isFromLive ? 1231 : 1237)) * 31) + (this.forceEntranceInfoOpt ? 1231 : 1237)) * 31) + (this.isFromSearch ? 1231 : 1237)) * 31) + (this.isFromFlowPage ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.queryEntranceInfo;
        return ((iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31) + (this.isReportClickProduct ? 1231 : 1237);
    }

    public String toString() {
        return "LiveRoomArgument(roomId=" + this.roomId + ", anchorId=" + this.anchorId + ", anchorSecId=" + this.anchorSecId + ", liveChannel=" + this.liveChannel + ", authorReputationScore=" + this.authorReputationScore + ", isFromPlayback=" + this.isFromPlayback + ", isLogin=" + this.isLogin + ", isFromProductDetail=" + this.isFromProductDetail + ", entranceInfo=" + this.entranceInfo + ", newSourceType=" + this.newSourceType + ", isFromLive=" + this.isFromLive + ", forceEntranceInfoOpt=" + this.forceEntranceInfoOpt + ", isFromSearch=" + this.isFromSearch + ", isFromFlowPage=" + this.isFromFlowPage + ", queryEntranceInfo=" + this.queryEntranceInfo + ", isReportClickProduct=" + this.isReportClickProduct + ')';
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorSecId() {
        return this.anchorSecId;
    }

    public final String getAuthorReputationScore() {
        return this.authorReputationScore;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final boolean getForceEntranceInfoOpt() {
        return this.forceEntranceInfoOpt;
    }

    public final String getLiveChannel() {
        return this.liveChannel;
    }

    public final String getNewSourceType() {
        return this.newSourceType;
    }

    public final JSONObject getQueryEntranceInfo() {
        return this.queryEntranceInfo;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final boolean isFromFlowPage() {
        return this.isFromFlowPage;
    }

    public final boolean isFromLive() {
        return this.isFromLive;
    }

    public final boolean isFromPlayback() {
        return this.isFromPlayback;
    }

    public final boolean isFromProductDetail() {
        return this.isFromProductDetail;
    }

    public final boolean isFromSearch() {
        return this.isFromSearch;
    }

    public final boolean isLogin() {
        return this.isLogin;
    }

    public final boolean isReportClickProduct() {
        return this.isReportClickProduct;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public LiveRoomArgument(String roomId, String anchorId, String anchorSecId, String liveChannel, String authorReputationScore, boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, boolean z5, boolean z6, boolean z7, JSONObject jSONObject, boolean z8) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecId, "anchorSecId");
        Intrinsics.checkNotNullParameter(liveChannel, "liveChannel");
        Intrinsics.checkNotNullParameter(authorReputationScore, "authorReputationScore");
        this.roomId = roomId;
        this.anchorId = anchorId;
        this.anchorSecId = anchorSecId;
        this.liveChannel = liveChannel;
        this.authorReputationScore = authorReputationScore;
        this.isFromPlayback = z;
        this.isLogin = z2;
        this.isFromProductDetail = z3;
        this.entranceInfo = str;
        this.newSourceType = str2;
        this.isFromLive = z4;
        this.forceEntranceInfoOpt = z5;
        this.isFromSearch = z6;
        this.isFromFlowPage = z7;
        this.queryEntranceInfo = jSONObject;
        this.isReportClickProduct = z8;
    }
}
