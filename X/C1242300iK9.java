package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iK9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242300iK9 {
    public static final String LIZ(InterfaceC1242780iKv<?> interfaceC1242780iKv) {
        String host = interfaceC1242780iKv.getHost();
        String str = "";
        if (host == null) {
            host = "";
        }
        String path = interfaceC1242780iKv.getPath();
        if (path != null) {
            str = path;
        }
        if (str.length() != 0 && !Intrinsics.areEqual(str, "/")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return host;
    }
}
