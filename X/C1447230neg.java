package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0neg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447230neg {
    @JvmStatic
    public static final String LIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 6) {
                        if (i != 7) {
                            switch (i) {
                                case 100:
                                    return "anchor/ping 30001";
                                case 101:
                                    return "anchor/ping_30003";
                                case 102:
                                    return "control message room end";
                                case 103:
                                    return "control message room ban";
                                case 104:
                                    return "receive member message kick out";
                                case 105:
                                    return "receive notice message block";
                                case 106:
                                    return "receive notice message elderly remind";
                                case 107:
                                    return "receive notice message elderly block";
                                case 108:
                                    return "receive notice message emergency end";
                                case 109:
                                    return "receive notice message review rejected";
                                case 110:
                                    return "background over time";
                                case 111:
                                    return "anchor pause over time";
                                default:
                                    return String.valueOf(i);
                            }
                        }
                        return "pause ping time out";
                    }
                    return "push stream error";
                }
                return "ban by operator";
            }
            return " other device enter live";
        }
        return "close normal";
    }
}
