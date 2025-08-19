package com.bytedance.android.live.broadcast.api.model;

/* loaded from: classes25.dex */
public final class StartLiveVisibilityRange {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "all";
            }
            if (num.intValue() == 1) {
                return "private_fans";
            }
            if (num.intValue() == 6) {
                return "no_preview";
            }
            if (num.intValue() == 12) {
                return "visible";
            }
            if (num.intValue() == 15) {
                return "chat_group_live";
            }
            if (num.intValue() == 13) {
                return "invisible";
            }
            return "";
        }
        return "";
    }

    public static String LIZIZ(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "all";
            }
            if (num.intValue() == 1) {
                if (z) {
                    return "private_fans";
                }
                return "fans";
            }
            if (num.intValue() == 2) {
                return "friends";
            }
            if (num.intValue() == 5) {
                return "member";
            }
            if (num.intValue() == 11) {
                return "moke_live";
            }
            if (num.intValue() != 15 && num.intValue() != -2 && num.intValue() != 3) {
                if (num.intValue() == 4) {
                    return "invisible";
                }
                if (num.intValue() == 7 || num.intValue() == 6 || num.intValue() == 12 || num.intValue() == 13) {
                    return "paid";
                }
                return "";
            }
            return "visible";
        }
        return "";
    }
}
