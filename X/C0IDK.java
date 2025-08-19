package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IDK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IDK extends AbstractBinderC467200IDr {
    public volatile boolean a;

    @Override // X.InterfaceC467210IDs
    public final void LLIZ() {
    }

    @Override // X.InterfaceC467210IDs
    public final void handleResult(int i, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("honor# OAIDLimitCallback handleResult retCode= ");
        sb.append(i);
        sb.append(" retInfo= ");
        sb.append(bundle);
        C0I9Q.LIZ(StringBuilderCache.release(sb));
        if (i == 0 && bundle != null) {
            this.a = bundle.getBoolean("oa_id_limit_state");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("honor# OAIDLimitCallback handleResult success isLimit? ");
            sb2.append(this.a);
            C0I9Q.LIZ(StringBuilderCache.release(sb2));
        }
    }
}
