package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveLinkOptConfig {

    @SerializedName("link_dynamic_window_open_ab")
    public int LIZ;

    @SerializedName("link_dynamic_float_empty_seat_open_ab")
    public int LIZIZ;

    @SerializedName("link_guest_special_effect_enable")
    public int LIZJ;

    public final boolean isTest1(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iHashCode = key.hashCode();
        if (iHashCode != -858350337) {
            if (iHashCode != 461605398) {
                if (iHashCode != 1305755340 || !key.equals("link_dynamic_window_open_ab") || this.LIZ != 1) {
                    return false;
                }
                return true;
            }
            if (!key.equals("link_dynamic_float_empty_seat_open_ab") || this.LIZIZ != 1) {
                return false;
            }
            return true;
        }
        if (!key.equals("link_guest_special_effect_enable") || this.LIZJ != 1) {
            return false;
        }
        return true;
        return false;
    }
}
