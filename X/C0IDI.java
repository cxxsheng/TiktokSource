package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.cloudservice.oaid.IOAIDCallBack;

/* renamed from: X.0IDI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IDI extends IOAIDCallBack.Stub {
    public volatile boolean a;

    @Override // com.hihonor.cloudservice.oaid.IOAIDCallBack
    public final void basicTypes(int i, long j, boolean z, float f, double d, String str) {
    }

    @Override // com.hihonor.cloudservice.oaid.IOAIDCallBack
    public final void handleResult(int i, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("honor# OAIDLimitCallback handleResult retCode= ");
        sb.append(i);
        sb.append(" retInfo= ");
        sb.append(bundle);
        C21655719iK.LIZ(StringBuilderCache.release(sb));
        if (i == 0 && bundle != null) {
            this.a = bundle.getBoolean("oa_id_limit_state");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("honor# OAIDLimitCallback handleResult success isLimit? ");
            sb2.append(this.a);
            C21655719iK.LIZ(StringBuilderCache.release(sb2));
        }
    }
}
