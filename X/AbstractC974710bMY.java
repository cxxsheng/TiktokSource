package X;

import android.content.Context;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC974710bMY {
    public boolean LIZ;
    public volatile boolean LIZIZ;

    public abstract C1001150c3C LIZ(Context context, NearbyPageType nearbyPageType, TriggerAction triggerAction, String str);

    public final void LIZIZ(Context context, NearbyPageType nearbyPageType, TriggerAction triggerAction, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        synchronized (this) {
            if (this.LIZIZ) {
                return;
            }
            this.LIZIZ = true;
            this.LIZ = z;
        }
    }
}
