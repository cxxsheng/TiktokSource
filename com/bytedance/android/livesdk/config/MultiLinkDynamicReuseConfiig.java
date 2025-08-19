package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class MultiLinkDynamicReuseConfiig {

    @SerializedName("live_logic_widget_reuse_feed")
    public boolean LIZJ;

    @SerializedName("live_render_widget_reuse_strategy")
    public int LJ;

    @SerializedName("live_render_widget_reuse")
    public boolean LIZ = true;

    @SerializedName("live_render_widget_reuse_feed")
    public boolean LIZIZ = true;

    @SerializedName("live_render_widget_pool_size")
    public int LIZLLL = 10;

    @SerializedName("live_render_widget_release_all")
    public boolean LJFF = true;

    @SerializedName("live_render_widget_release_time")
    public int LJI = 900;

    @SerializedName("live_main_widget_reuse")
    public boolean LJII = true;

    @SerializedName("live_render_widget_cache_size")
    public int LJIIIIZZ = 2;

    @SerializedName("live_main_widget_cache_size")
    public int LJIIIZ = 1;

    @SerializedName("live_main_widget_preload_delay")
    public long LJIIJ = 3;

    @SerializedName("live_render_widget_preload_delay")
    public long LJIIJJI = 5;

    @SerializedName("live_root_widget_release_all")
    public boolean LJIIL = true;

    @SerializedName("live_root_widget_release_time")
    public int LJIILIIL = 900;

    @SerializedName("context_reuse_fix")
    public boolean LJIILJJIL = true;

    @SerializedName("preload_not_send_list")
    public boolean LJIILL = true;

    public final boolean LIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public final long LIZLLL() {
        return this.LJIIJ;
    }

    public final boolean LJ() {
        return this.LJIILL;
    }

    public final int LJFF() {
        return this.LJIIIIZZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final long LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final boolean LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final boolean LJIIJJI() {
        return this.LIZ;
    }

    public final boolean LJIIL() {
        return this.LJIIL;
    }

    public final int LJIILIIL() {
        return this.LJIILIIL;
    }

    public final boolean LJIILJJIL() {
        return this.LJII;
    }
}
