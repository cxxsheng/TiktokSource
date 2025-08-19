package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0vm9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759380vm9 {
    public final HashMap<Integer, C1759360vm7> LIZ;

    public C1759380vm9() {
        HashMap<Integer, C1759360vm7> map = new HashMap<>();
        map.put(0, new C1759360vm7("page_root", false));
        map.put(1, new C1759360vm7("page_feed", false));
        this.LIZ = map;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BootLandingStatus(nodeLevelMap=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(0);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
