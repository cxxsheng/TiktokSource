package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19724611zd {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(HostProxy.getHostService().getHostContext().hostAppId());
        sb.append("://gamecp_xplay_game/play");
        return StringBuilderCache.release(sb);
    }
}
