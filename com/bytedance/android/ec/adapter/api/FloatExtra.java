package com.bytedance.android.ec.adapter.api;

import X.C332690CuG;
import android.widget.RelativeLayout;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FloatExtra {
    public static final C332690CuG Companion = new Object() { // from class: X.0CuG
    };
    public boolean enableChangePosition;
    public String enterFromMerge;
    public String enterMethod;
    public Long enterRoomId;
    public HashMap<String, String> extraParams;
    public boolean forceNewActivityWhenJumpRoom;
    public boolean forceNotSharedLiveClient;
    public Boolean forceResumeWhenStop;
    public HashMap<String, String> mobParams;
    public boolean mute;
    public RelativeLayout.LayoutParams params;
    public boolean reportFloatRoomReturnFull;
    public String requestPage = "";
    public UserCustomJump userCustomJump;

    public final boolean getEnableChangePosition() {
        return this.enableChangePosition;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Long getEnterRoomId() {
        return this.enterRoomId;
    }

    public final HashMap<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final boolean getForceNewActivityWhenJumpRoom() {
        return this.forceNewActivityWhenJumpRoom;
    }

    public final boolean getForceNotSharedLiveClient() {
        return this.forceNotSharedLiveClient;
    }

    public final Boolean getForceResumeWhenStop() {
        return this.forceResumeWhenStop;
    }

    public final HashMap<String, String> getMobParams() {
        return this.mobParams;
    }

    public final boolean getMute() {
        return this.mute;
    }

    public final RelativeLayout.LayoutParams getParams() {
        return this.params;
    }

    public final boolean getReportFloatRoomReturnFull() {
        return this.reportFloatRoomReturnFull;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final UserCustomJump getUserCustomJump() {
        return this.userCustomJump;
    }

    public final void clear() {
        this.enterRoomId = null;
        this.mobParams = null;
    }

    public final void setEnableChangePosition(boolean z) {
        this.enableChangePosition = z;
    }

    public final void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterRoomId(Long l) {
        this.enterRoomId = l;
    }

    public final void setExtraParams(HashMap<String, String> map) {
        this.extraParams = map;
    }

    public final void setForceNewActivityWhenJumpRoom(boolean z) {
        this.forceNewActivityWhenJumpRoom = z;
    }

    public final void setForceNotSharedLiveClient(boolean z) {
        this.forceNotSharedLiveClient = z;
    }

    public final void setForceResumeWhenStop(Boolean bool) {
        this.forceResumeWhenStop = bool;
    }

    public final void setMobParams(HashMap<String, String> map) {
        this.mobParams = map;
    }

    public final void setMute(boolean z) {
        this.mute = z;
    }

    public final void setParams(RelativeLayout.LayoutParams layoutParams) {
        this.params = layoutParams;
    }

    public final void setReportFloatRoomReturnFull(boolean z) {
        this.reportFloatRoomReturnFull = z;
    }

    public final void setUserCustomJump(UserCustomJump userCustomJump) {
        this.userCustomJump = userCustomJump;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }
}
