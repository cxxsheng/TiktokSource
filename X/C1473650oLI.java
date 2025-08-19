package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473650oLI extends AbstractC1473690oLM implements Observer<KVData> {
    @Override // X.InterfaceC1473590oLC
    public final String type() {
        return "comment_count";
    }

    @Override // X.InterfaceC1473590oLC
    public final void init() {
        DataCenter dataCenter = this.a.c;
        if (dataCenter != null) {
            dataCenter.observe("data_self_send_chat_count", this);
        }
    }

    @Override // X.InterfaceC1473590oLC
    public final boolean LIZ() {
        long jLIZIZ;
        C1473560oL9 c1473560oL9LIZIZ = this.d.LIZIZ("comment_count_records", String.valueOf(this.a.f));
        if (c1473560oL9LIZIZ != null) {
            jLIZIZ = c1473560oL9LIZIZ.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        if (jLIZIZ >= this.b.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        long jIntValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && Intrinsics.areEqual(key, "data_self_send_chat_count")) {
            C1473520oL5 c1473520oL5 = this.d;
            Integer num = (Integer) kVData.getData(0);
            if (num != null) {
                jIntValue = num.intValue();
            } else {
                jIntValue = 0;
            }
            c1473520oL5.LIZJ(jIntValue, "comment_count_records", String.valueOf(this.a.f));
            this.c.LIZJ("comment_count");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1473650oLI(OpenPlatformContext openPlatformContext, C0IR0 condition, InterfaceC1473630oLG callback, C1473520oL5 prefHelper) {
        super(openPlatformContext, condition, callback, prefHelper);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
    }
}
