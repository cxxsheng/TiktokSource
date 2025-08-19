package X;

import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sD9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1622360sD9 implements InterfaceC1622660sDd {
    public final Identity LIZ;

    @Override // X.InterfaceC1622660sDd
    public final Identity getId() {
        return this.LIZ;
    }

    public AbstractC1622360sD9(Identity id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin-");
        sb.append(id.name());
        StringBuilderCache.release(sb);
    }
}
