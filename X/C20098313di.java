package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playereventreporter.service.PlayerStateManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20098313di {
    public final String LIZ;
    public final String LIZIZ;
    public final PlayerStateManager LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key ");
        sb.append(this.LIZIZ);
        sb.append(", ssid ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C20098313di(String ssid, String str, PlayerStateManager psm) {
        Intrinsics.checkNotNullParameter(ssid, "ssid");
        Intrinsics.checkNotNullParameter(psm, "psm");
        this.LIZ = ssid;
        this.LIZIZ = str;
        this.LIZJ = psm;
    }
}
