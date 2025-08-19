package cn.ever.cloud.sdk.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EpUserInfo {
    public final String token;
    public final EpUser user;

    public final String getToken() {
        return this.token;
    }

    public final EpUser getUser() {
        return this.user;
    }

    public EpUserInfo(EpUser user, String token) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(token, "token");
        this.user = user;
        this.token = token;
    }
}
