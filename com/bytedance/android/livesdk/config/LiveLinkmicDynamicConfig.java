package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes8.dex */
public final class LiveLinkmicDynamicConfig {

    @SerializedName("render_widget")
    public LiveLinkmicDynamicRootWidgetConfig LIZLLL;

    @SerializedName("enable_full_link_report")
    public boolean LJII;

    @SerializedName("debug")
    public boolean LJIIIIZZ;

    @SerializedName("star_wish_feed_open")
    public boolean LJIIL;

    @SerializedName("render_widget_open")
    public boolean LJIILIIL;

    @SerializedName("lynx_seat_min_version")
    public long LJIILL;

    @SerializedName("open")
    public boolean LIZ = true;

    @SerializedName("root_widget")
    public List<LiveLinkmicDynamicRootWidgetConfig> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("feed_root_widget")
    public List<LiveLinkmicDynamicRootWidgetConfig> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("guest_battle_open")
    public boolean LJ = true;

    @SerializedName("team_fight_open")
    public boolean LJFF = true;

    @SerializedName("room_battle_open")
    public boolean LJI = true;

    @SerializedName("debugHost")
    public String LJIIIZ = "";

    @SerializedName("keep_dynamic_offset")
    public boolean LJIIJ = true;

    @SerializedName("keep_dynamic_offset_block_layouts")
    public List<Integer> LJIIJJI = CollectionsKt__CollectionsJVMKt.listOf(51);

    @SerializedName("dynamic_seat_support_list")
    public List<String> LJIILJJIL = CollectionsKt__CollectionsJVMKt.listOf("");

    public final List<String> LIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LIZIZ() {
        return this.LJIIJ;
    }

    public final long LIZJ() {
        return this.LJIILL;
    }

    public final LiveLinkmicDynamicRootWidgetConfig LIZLLL() {
        return this.LIZLLL;
    }

    public final String getDebugHost() {
        return this.LJIIIZ;
    }

    public final boolean getDebugMode() {
        return this.LJIIIIZZ;
    }

    public final boolean getEnableFullLinkReport() {
        return this.LJII;
    }

    public final List<LiveLinkmicDynamicRootWidgetConfig> getFeedRootWidget() {
        return this.LIZJ;
    }

    public final boolean getOpenDynamic() {
        return this.LIZ;
    }

    public final boolean getRoomFightOpen() {
        return this.LJI;
    }

    public final List<LiveLinkmicDynamicRootWidgetConfig> getRootWidget() {
        return this.LIZIZ;
    }

    public final boolean getTeamFightOpen() {
        return this.LJFF;
    }
}
