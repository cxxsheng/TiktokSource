package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes51.dex */
public final class InteractCommonWindowConfig$LayoutConfig {

    @SerializedName("canvas")
    public Canvas canvas = new Canvas();

    @SerializedName("slots")
    public ArrayList<Slot> slots = new ArrayList<>();

    public static final class Canvas {

        @SerializedName("height")
        public int height;

        @SerializedName("width")
        public int width;
    }

    public static final class Slot {

        @SerializedName("p")
        public int LIZ;

        @SerializedName("x")
        public float LIZIZ;

        @SerializedName("y")
        public float LIZJ;

        @SerializedName("w")
        public float LIZLLL;

        @SerializedName("h")
        public float LJ;

        @SerializedName("need_UI")
        public boolean need_UI;

        public final float getH(Integer num) {
            if (num != null && num.intValue() != 0) {
                num.intValue();
                return this.LJ / num.intValue();
            }
            return this.LJ / 640.0f;
        }

        public final float getW(Integer num) {
            if (num != null && num.intValue() != 0) {
                num.intValue();
                return this.LIZLLL / num.intValue();
            }
            return this.LIZLLL / 360.0f;
        }

        public final float getX(Integer num) {
            if (num != null && num.intValue() != 0) {
                num.intValue();
                return this.LIZIZ / num.intValue();
            }
            return this.LIZIZ / 360.0f;
        }

        public final float getY(Integer num) {
            if (num != null && num.intValue() != 0) {
                num.intValue();
                return this.LIZJ / num.intValue();
            }
            return this.LIZJ / 640.0f;
        }
    }
}
