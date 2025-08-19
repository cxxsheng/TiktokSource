package com.bytedance.android.live.broadcast.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RunPlugin {

    @SerializedName(Constants.APP_ID)
    public final String app_id;

    @SerializedName("app_type")
    public final int app_type;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    private Object[] getObjects() {
        return new Object[]{this.app_id, Integer.valueOf(this.app_type), this.extra};
    }

    public final RunPlugin copy(String app_id, int i, String extra) {
        Intrinsics.checkNotNullParameter(app_id, "app_id");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new RunPlugin(app_id, i, extra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RunPlugin) {
            return CheckNpe.checkEqual(((RunPlugin) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RunPlugin:%s,%s,%s", getObjects());
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final int getApp_type() {
        return this.app_type;
    }

    public final String getExtra() {
        return this.extra;
    }

    public RunPlugin(String app_id, int i, String extra) {
        Intrinsics.checkNotNullParameter(app_id, "app_id");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.app_id = app_id;
        this.app_type = i;
        this.extra = extra;
    }
}
