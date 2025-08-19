package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* renamed from: X.13Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20044513Oe {
    public static <T> T LIZ(String str, InterfaceC20044413Od<T> interfaceC20044413Od) {
        if (PlayerSettingCenter.isEnablePortraitParseOpt().booleanValue()) {
            return interfaceC20044413Od.execute();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        T tExecute = interfaceC20044413Od.execute();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time cost too mush! ");
            sb.append(str);
            sb.append(", time:");
            sb.append(jCurrentTimeMillis2);
            StringBuilderCache.release(sb);
        }
        return tExecute;
    }
}
