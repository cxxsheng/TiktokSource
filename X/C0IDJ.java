package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.cloudservice.oaid.IOAIDCallBack;

/* renamed from: X.0IDJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IDJ extends IOAIDCallBack.Stub {
    public volatile String a = "";

    @Override // com.hihonor.cloudservice.oaid.IOAIDCallBack
    public final void basicTypes(int i, long j, boolean z, float f, double d, String str) {
    }

    @Override // com.hihonor.cloudservice.oaid.IOAIDCallBack
    public final void handleResult(int i, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("honor# OAIDCallBack handleResult retCode= ");
        sb.append(i);
        sb.append(" retInfo= ");
        sb.append(bundle);
        C21655719iK.LIZ(StringBuilderCache.release(sb));
        if (i == 0 && bundle != null) {
            this.a = bundle.getString("oa_id_flag");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("honor# OAIDCallBack handleResult success ");
            sb2.append(this.a);
            C21655719iK.LIZ(StringBuilderCache.release(sb2));
        }
    }
}
