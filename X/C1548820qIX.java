package X;

import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548820qIX {
    public static final String LIZ;

    static {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            numValueOf = Integer.valueOf(iHostContextDepend.getAppId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("://adx");
        LIZ = StringBuilderCache.release(sb);
    }
}
