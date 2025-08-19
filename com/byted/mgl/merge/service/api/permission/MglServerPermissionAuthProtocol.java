package com.byted.mgl.merge.service.api.permission;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MglServerPermissionAuthProtocol {

    @SerializedName("can_be_checked")
    public boolean canBeChecked;

    @SerializedName("protocols")
    public Map<String, String> protocols = MapsKt__MapsKt.emptyMap();

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final boolean getCanBeChecked() {
        return this.canBeChecked;
    }

    public final Map<String, String> getProtocols() {
        return this.protocols;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCanBeChecked(boolean z) {
        this.canBeChecked = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setProtocols(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.protocols = map;
    }
}
