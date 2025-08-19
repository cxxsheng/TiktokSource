package com.bytedance.android.ec.adapter.api.state;

import X.C0NC6;
import android.os.Bundle;
import com.bytedance.android.ec.model.ECUrlModel;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECRoomState {
    public static final C0NC6 Companion = new Object() { // from class: X.0NC6
    };
    public final ECUrlModel cartIcon;
    public final boolean enterFromSpecialAd;
    public final Map<String, String> enterRoomParams;
    public long episodeId;
    public final Bundle extra;
    public final int instantType;
    public final boolean isAnchor;
    public final boolean isFollowed;
    public final boolean isInInteractionGame;
    public final Function0<Boolean> isInInteractionGameFun;
    public final Function0<Boolean> isKtvFun;
    public final Function0<Boolean> isLoginFunc;
    public final boolean isPortrait;
    public final boolean isReplayOpen;
    public boolean isVerticalVideo;
    public final int itemType;
    public final ECUrlModel landscapeCartIcon;
    public final int liveSdkVersion;
    public final Function0<Integer> panelHeight;
    public final Map<String, String> reportParams;
    public final String roomAnchorId;
    public final String roomAnchorSecId;
    public final String roomId;
    public final String roomUniqueKey;
    public final String routeRule;
    public final int streamType;

    public final ECUrlModel getCartIcon() {
        return this.cartIcon;
    }

    public final boolean getEnterFromSpecialAd() {
        return this.enterFromSpecialAd;
    }

    public final Map<String, String> getEnterRoomParams() {
        return this.enterRoomParams;
    }

    public final long getEpisodeId() {
        return this.episodeId;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final int getInstantType() {
        return this.instantType;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final ECUrlModel getLandscapeCartIcon() {
        return this.landscapeCartIcon;
    }

    public final int getLiveSdkVersion() {
        return this.liveSdkVersion;
    }

    public final Function0<Integer> getPanelHeight() {
        return this.panelHeight;
    }

    public final Map<String, String> getReportParams() {
        return this.reportParams;
    }

    public final String getRoomAnchorId() {
        return this.roomAnchorId;
    }

    public final String getRoomAnchorSecId() {
        return this.roomAnchorSecId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getRoomUniqueKey() {
        return this.roomUniqueKey;
    }

    public final String getRouteRule() {
        return this.routeRule;
    }

    public final int getStreamType() {
        return this.streamType;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final boolean isFollowed() {
        return this.isFollowed;
    }

    public final boolean isInInteractionGame() {
        return this.isInInteractionGame;
    }

    public final Function0<Boolean> isInInteractionGameFun() {
        return this.isInInteractionGameFun;
    }

    public final Function0<Boolean> isKtvFun() {
        return this.isKtvFun;
    }

    public final Function0<Boolean> isLoginFunc() {
        return this.isLoginFunc;
    }

    public final boolean isPortrait() {
        return this.isPortrait;
    }

    public final boolean isReplayOpen() {
        return this.isReplayOpen;
    }

    public final boolean isVerticalVideo() {
        return this.isVerticalVideo;
    }

    public final boolean isKtv() {
        return this.isKtvFun.invoke().booleanValue();
    }

    public final boolean isLogin() {
        return this.isLoginFunc.invoke().booleanValue();
    }

    public final void setEpisodeId(long j) {
        this.episodeId = j;
    }

    public final void setVerticalVideo(boolean z) {
        this.isVerticalVideo = z;
    }

    public ECRoomState(int i, boolean z, boolean z2, String roomUniqueKey, String roomId, String roomAnchorId, String roomAnchorSecId, boolean z3, boolean z4, Function0<Boolean> isLoginFunc, int i2, Map<String, String> reportParams, Bundle extra, int i3, Map<String, String> enterRoomParams, Function0<Boolean> isKtvFun, Function0<Boolean> isInInteractionGameFun, Function0<Integer> panelHeight, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, boolean z5, int i4, String str) {
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomAnchorId, "roomAnchorId");
        Intrinsics.checkNotNullParameter(roomAnchorSecId, "roomAnchorSecId");
        Intrinsics.checkNotNullParameter(isLoginFunc, "isLoginFunc");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
        Intrinsics.checkNotNullParameter(isKtvFun, "isKtvFun");
        Intrinsics.checkNotNullParameter(isInInteractionGameFun, "isInInteractionGameFun");
        Intrinsics.checkNotNullParameter(panelHeight, "panelHeight");
        this.itemType = i;
        this.isAnchor = z;
        this.isPortrait = z2;
        this.roomUniqueKey = roomUniqueKey;
        this.roomId = roomId;
        this.roomAnchorId = roomAnchorId;
        this.roomAnchorSecId = roomAnchorSecId;
        this.isFollowed = z3;
        this.isReplayOpen = z4;
        this.isLoginFunc = isLoginFunc;
        this.streamType = i2;
        this.reportParams = reportParams;
        this.extra = extra;
        this.liveSdkVersion = i3;
        this.enterRoomParams = enterRoomParams;
        this.isKtvFun = isKtvFun;
        this.isInInteractionGameFun = isInInteractionGameFun;
        this.panelHeight = panelHeight;
        this.cartIcon = eCUrlModel;
        this.landscapeCartIcon = eCUrlModel2;
        this.enterFromSpecialAd = z5;
        this.instantType = i4;
        this.routeRule = str;
        this.isInInteractionGame = isInInteractionGameFun.invoke().booleanValue();
    }
}
