package X;

import com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZX5, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZX5 {
    public static final String LIZ(LivePlayerReadOnlyContext livePlayerReadOnlyContext) {
        if (livePlayerReadOnlyContext == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("播放器id：");
        sb.append(livePlayerReadOnlyContext.getClientCode());
        sb.append(" createScene：");
        sb.append(livePlayerReadOnlyContext.getCreateScene());
        sb.append(" useScene：");
        sb.append(livePlayerReadOnlyContext.getUseScene());
        return StringBuilderCache.release(sb);
    }
}
