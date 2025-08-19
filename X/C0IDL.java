package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IDL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IDL extends AbstractBinderC467200IDr {
    public volatile String a = "";

    @Override // X.InterfaceC467210IDs
    public final void LLIZ() {
    }

    @Override // X.InterfaceC467210IDs
    public final void handleResult(int i, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("honor# OAIDCallBack handleResult retCode= ");
        sb.append(i);
        sb.append(" retInfo= ");
        sb.append(bundle);
        C0I9Q.LIZ(StringBuilderCache.release(sb));
        if (i == 0 && bundle != null) {
            this.a = bundle.getString("oa_id_flag");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("honor# OAIDCallBack handleResult success ");
            sb2.append(this.a);
            C0I9Q.LIZ(StringBuilderCache.release(sb2));
        }
    }
}
