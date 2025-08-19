package X;

import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441060HBd {
    public static String LIZ;

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        if (LIZ == null) {
            synchronized (C441060HBd.class) {
                if (LIZ == null) {
                    LIZ = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mHost;
                }
            }
        }
        sb.append(LIZ);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
