package com.bytedance.android.live.broadcast.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AnchorInteractionData {

    @SerializedName(Constants.APP_ID)
    public final String appId;

    @SerializedName("app_type")
    public final Long appType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("interaction_type")
    public final Long interactionType;

    public final AnchorInteractionData copy(String appId, Long l, Long l2, String extra) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new AnchorInteractionData(appId, l, l2, extra);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInteractionData(appId=");
        sb.append(this.appId);
        sb.append(", appType=");
        sb.append(this.appType);
        sb.append(", interactionType=");
        sb.append(this.interactionType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Long getAppType() {
        return this.appType;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Long getInteractionType() {
        return this.interactionType;
    }

    public AnchorInteractionData() {
        this("", null, null, "");
    }

    public int hashCode() {
        return AnchorInteractionData.class.hashCode();
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AnchorInteractionData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.AnchorInteractionData");
        AnchorInteractionData anchorInteractionData = (AnchorInteractionData) obj;
        if (Intrinsics.areEqual(this.appType, anchorInteractionData.appType) && Intrinsics.areEqual(this.appId, anchorInteractionData.appId) && Intrinsics.areEqual(this.interactionType, anchorInteractionData.interactionType)) {
            return true;
        }
        return false;
    }

    public AnchorInteractionData(String appId, Long l, Long l2, String extra) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.appId = appId;
        this.appType = l;
        this.interactionType = l2;
        this.extra = extra;
    }
}
