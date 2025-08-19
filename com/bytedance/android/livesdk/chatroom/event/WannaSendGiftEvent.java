package com.bytedance.android.livesdk.chatroom.event;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class WannaSendGiftEvent {
    public final long createTs;
    public Bundle mGiftLogExtra;
    public JSONObject mGiftSendExtra;
    public long mGroupId;
    public LocateGiftInfo mLocateGiftInfo;
    public int mPageType;
    public boolean mPreferUseUserId;
    public int mSource;
    public String mToUserId;
    public IBaseUser mUser;

    public Bundle getGiftLogExtra() {
        return this.mGiftLogExtra;
    }

    public JSONObject getGiftSendExtra() {
        return this.mGiftSendExtra;
    }

    public long getGroupId() {
        return this.mGroupId;
    }

    public LocateGiftInfo getLocateGiftInfo() {
        return this.mLocateGiftInfo;
    }

    public int getPageType() {
        return this.mPageType;
    }

    public int getSource() {
        return this.mSource;
    }

    public IBaseUser getUser() {
        return this.mUser;
    }

    public String getUserId() {
        return this.mToUserId;
    }

    public boolean isPreferUseUserId() {
        return this.mPreferUseUserId;
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        this.mLocateGiftInfo = LocateGiftInfo.getDefault(0);
        this.mUser = iBaseUser;
    }

    public WannaSendGiftEvent(int i) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        this.mLocateGiftInfo = LocateGiftInfo.getDefault(0);
        this.mPageType = i;
    }

    public void setGroupId(long j) {
        this.mGroupId = j;
    }

    public void setLocateGiftInfo(LocateGiftInfo locateGiftInfo) {
        this.mLocateGiftInfo = locateGiftInfo;
    }

    public void setSource(int i) {
        this.mSource = i;
    }

    public WannaSendGiftEvent(LocateGiftInfo locateGiftInfo) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        LocateGiftInfo.getDefault(0);
        this.mLocateGiftInfo = locateGiftInfo;
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser, Bundle bundle) {
        this(iBaseUser, LocateGiftInfo.getDefault(0), bundle, "", 1, (JSONObject) null);
    }

    public WannaSendGiftEvent(Bundle bundle, int i) {
        this((IBaseUser) null, LocateGiftInfo.getDefault(0), bundle, "", i, (JSONObject) null);
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser, int i) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        this.mLocateGiftInfo = LocateGiftInfo.getDefault(0);
        this.mUser = iBaseUser;
        this.mPageType = i;
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser, LocateGiftInfo locateGiftInfo, Bundle bundle, String str) {
        this(iBaseUser, locateGiftInfo, bundle, str, 1, (JSONObject) null);
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser, LocateGiftInfo locateGiftInfo, Bundle bundle, long j, int i, JSONObject jSONObject) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        LocateGiftInfo.getDefault(0);
        this.mLocateGiftInfo = locateGiftInfo;
        this.mUser = iBaseUser;
        this.mGiftLogExtra = bundle;
        this.mGiftSendExtra = jSONObject;
        this.mToUserId = Long.toString(j);
        this.mSource = i;
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser, LocateGiftInfo locateGiftInfo, Bundle bundle, String str, int i, JSONObject jSONObject) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        LocateGiftInfo.getDefault(0);
        this.mLocateGiftInfo = locateGiftInfo;
        this.mUser = iBaseUser;
        this.mGiftLogExtra = bundle;
        this.mGiftSendExtra = jSONObject;
        this.mToUserId = str;
        this.mSource = i;
    }

    public WannaSendGiftEvent(IBaseUser iBaseUser, LocateGiftInfo locateGiftInfo, Bundle bundle, String str, int i, JSONObject jSONObject, boolean z) {
        this.mPageType = 1;
        this.mSource = 1;
        this.createTs = System.currentTimeMillis();
        LocateGiftInfo.getDefault(0);
        this.mLocateGiftInfo = locateGiftInfo;
        this.mUser = iBaseUser;
        this.mGiftLogExtra = bundle;
        this.mGiftSendExtra = jSONObject;
        this.mToUserId = str;
        this.mSource = i;
        this.mPreferUseUserId = z;
    }
}
