package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13WW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13WW {
    public static String LIZ = "";

    public static void LIZ(String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        LIZ = str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeRemainCntMonitor setWatch aid");
        sb.append(str);
        C13WO.LIZ(StringBuilderCache.release(sb));
    }
}
