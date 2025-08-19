package com.bytedance.android.livesdk.config.ai;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes16.dex */
public final class LiveGiftAsyncSortConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_pk")
    public boolean LIZIZ;

    @SerializedName("enable_pk_reset")
    public boolean LIZJ;

    @SerializedName("show_toast_enable")
    public boolean LJ;

    @SerializedName("pk_time_to_end")
    public List<Long> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf(30000L);

    @SerializedName("enable_client_trigger")
    public boolean LJFF = true;

    @SerializedName("gift_list_enable")
    public boolean LJI = true;

    @SerializedName("gift_asset_download")
    public boolean LJII = true;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean getGiftListPreloadEnable() {
        return this.LJI;
    }
}
