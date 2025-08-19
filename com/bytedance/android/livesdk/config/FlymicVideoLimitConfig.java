package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class FlymicVideoLimitConfig {

    @SerializedName("roles")
    public List<String> roles = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"audience", "guest", "anchor"});

    public final List<String> getRoles() {
        return this.roles;
    }

    public final void setRoles(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.roles = list;
    }
}
