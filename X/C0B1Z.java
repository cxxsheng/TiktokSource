package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B1Z, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B1Z {
    public static final String LIZ;

    static {
        String str;
        if (LiveFlavorUtils.isDylite) {
            str = "ad_28001_live";
        } else {
            str = "ad_40001_live";
        }
        LIZ = str;
    }

    public static String LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int iHashCode = from.hashCode();
        if (iHashCode != 993236629) {
            if (iHashCode != 993512319) {
                if (iHashCode == 1050044054 && from.equals("mg_detail")) {
                    if (C279960ArP.LIZIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LIZ);
                        sb.append("_detail_dou+");
                        return StringBuilderCache.release(sb);
                    }
                    if (C279960ArP.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(LIZ);
                        sb2.append("_detail");
                        return StringBuilderCache.release(sb2);
                    }
                    return "live_mg_detail";
                }
                return "live_mg_link";
            }
            if (from.equals("mg_link")) {
                if (C279960ArP.LIZIZ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(LIZ);
                    sb3.append("_link_dou+");
                    return StringBuilderCache.release(sb3);
                }
                if (C279960ArP.LIZ()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(LIZ);
                    sb4.append("_link");
                    return StringBuilderCache.release(sb4);
                }
                return "live_mg_link";
            }
            return "live_mg_link";
        }
        if (from.equals("mg_card")) {
            if (C279960ArP.LIZIZ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(LIZ);
                sb5.append("_card_dou+");
                return StringBuilderCache.release(sb5);
            }
            if (C279960ArP.LIZ()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(LIZ);
                sb6.append("_card");
                return StringBuilderCache.release(sb6);
            }
            return "live_mg_card";
        }
        return "live_mg_link";
    }
}
