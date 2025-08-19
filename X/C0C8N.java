package X;

import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8N, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C8N implements Observer<KVData> {
    public final C0CBI a;

    public C0C8N(C0CBI c0cbi) {
        this.a = c0cbi;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String str;
        C0CBI c0cbi;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_interact_anchor_param_change") && kVData != null && (str = (String) kVData.getData()) != null && (c0cbi = this.a) != null) {
            c0cbi.LJJLIIIJL(str);
        }
    }
}
