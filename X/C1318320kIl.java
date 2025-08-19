package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0kIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318320kIl {
    public static final /* synthetic */ C1318320kIl LIZ = new C1318320kIl();

    public static String LIZ(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(i);
        sb.append(']');
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    switch (i) {
                        case 9:
                            str = "TIME_MANAGER_DAY_PUSH";
                            break;
                        case 10:
                            str = "TIME_MANAGER_DAY_DIALOG";
                            break;
                        case 11:
                            str = "TIME_MANAGER_WEEK_DIALOG";
                            break;
                        default:
                            str = "unknown";
                            break;
                    }
                } else {
                    str = "BLOCK_PAGE";
                }
            } else {
                str = "CANCELABLE_PAGE";
            }
        } else {
            str = "PUSH";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
