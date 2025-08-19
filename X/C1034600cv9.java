package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;

/* renamed from: X.0cv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034600cv9 {
    public static final HashSet<String> LIZ = new HashSet<>();

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostProxy.getHostService().getUserService().user().getCurrentUserId());
        sb.append('#');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
