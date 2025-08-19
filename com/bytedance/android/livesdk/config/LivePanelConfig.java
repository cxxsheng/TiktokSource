package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LivePanelConfig {

    @SerializedName("panel_block_list")
    public List<String> panelBlockList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("listener_block_list")
    public List<String> listenerBlockList = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> getListenerBlockList() {
        return this.listenerBlockList;
    }

    public final List<String> getPanelBlockList() {
        return this.panelBlockList;
    }

    public final void setListenerBlockList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listenerBlockList = list;
    }

    public final void setPanelBlockList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.panelBlockList = list;
    }
}
