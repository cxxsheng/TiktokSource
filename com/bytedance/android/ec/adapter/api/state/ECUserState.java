package com.bytedance.android.ec.adapter.api.state;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECUserState {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE = "EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE";
    public static final String EXTRA_BOOL_HAS_LAST_ROOM = "EXTRA_BOOL_HAS_LAST_ROOM";
    public final String appName;
    public final String avatarUrl;
    public final String clientKey;
    public final Bundle extra;
    public final Function0<Boolean> isLoginFunc;
    public final Map<String, String> reportParams;
    public final String secUid;
    public final String uid;
    public final String userName;

    public static final class Companion {
        public final String getEXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE() {
            return ECUserState.EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE;
        }

        public final String getEXTRA_BOOL_HAS_LAST_ROOM() {
            return ECUserState.EXTRA_BOOL_HAS_LAST_ROOM;
        }
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final Map<String, String> getReportParams() {
        return this.reportParams;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final Function0<Boolean> isLoginFunc() {
        return this.isLoginFunc;
    }

    public final boolean isLogin() {
        return this.isLoginFunc.invoke().booleanValue();
    }

    public ECUserState(String str, String str2, String uid, String secUid, String clientKey, String appName, Function0<Boolean> isLoginFunc, Map<String, String> reportParams, Bundle extra) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(isLoginFunc, "isLoginFunc");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.userName = str;
        this.avatarUrl = str2;
        this.uid = uid;
        this.secUid = secUid;
        this.clientKey = clientKey;
        this.appName = appName;
        this.isLoginFunc = isLoginFunc;
        this.reportParams = reportParams;
        this.extra = extra;
    }
}
