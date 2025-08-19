package com.bytedance.android.livehostapi.business.multitask;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes52.dex */
public final class LiveIndependentConfig {

    @SerializedName("style")
    public final int LIZ;

    @SerializedName("delay_time")
    public final int LIZIZ = 150;

    @SerializedName("abort_list")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("allowing_list")
    public final List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("can_open_package")
    public final boolean LJ = true;

    public final boolean getCanOpenPackage() {
        return this.LJ;
    }

    public final int getDelayTime() {
        return this.LIZIZ;
    }
}
