package X;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950350ajG extends C522860KVt {
    public final Context LJI;

    @Override // X.C522860KVt, com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final Activity getOwnerActivity() {
        Context context = this.LJI;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C950350ajG(C1508310pFC bridgeCall, Context context) {
        super(bridgeCall);
        Intrinsics.checkNotNullParameter(bridgeCall, "bridgeCall");
        this.LJI = context;
    }
}
