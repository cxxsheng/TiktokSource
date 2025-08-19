package com.bytedance.android.gamecp.host_api.model.user;

/* loaded from: classes35.dex */
public interface IUser {

    /* loaded from: classes27.dex */
    public enum Status {
        Login,
        Logout,
        Update
    }

    String getId();

    String getNickName();

    String getRealNickName();

    String getSecUid();
}
