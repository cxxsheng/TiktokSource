package com.bytedance.android.ec.yata.common.protocol;

/* loaded from: classes53.dex */
public abstract class Strategy {
    public final String LIZ;

    public final String getMode() {
        return this.LIZ;
    }

    public static final class Adjust extends Strategy {
        public static final Adjust INSTANCE = new Adjust();

        public Adjust() {
            super("adjust");
        }
    }

    public Strategy(String str) {
        this.LIZ = str;
    }
}
