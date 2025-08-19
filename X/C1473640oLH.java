package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oLH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473640oLH extends AbstractC1473690oLM implements Observer<KVData> {
    @Override // X.InterfaceC1473590oLC
    public final String type() {
        return "comment_high_intention";
    }

    @Override // X.InterfaceC1473590oLC
    public final void init() {
        DataCenter dataCenter = this.a.c;
        if (dataCenter != null) {
            dataCenter.observe("open_platform_high_value_comment_user", this);
        }
    }

    @Override // X.InterfaceC1473590oLC
    public final boolean LIZ() {
        long jLIZIZ;
        C1473560oL9 c1473560oL9LIZIZ = this.d.LIZIZ("comment_high_intention_records", String.valueOf(this.a.f));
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
        long j;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && Intrinsics.areEqual(key, "open_platform_high_value_comment_user")) {
            C1473520oL5 c1473520oL5 = this.d;
            if (Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE)) {
                j = 1;
            } else {
                j = 0;
            }
            c1473520oL5.LIZJ(j, "comment_high_intention_records", String.valueOf(this.a.f));
            this.c.LIZJ("comment_high_intention");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1473640oLH(OpenPlatformContext openPlatformContext, C0IR0 condition, InterfaceC1473630oLG callback, C1473520oL5 prefHelper) {
        super(openPlatformContext, condition, callback, prefHelper);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
    }
}
