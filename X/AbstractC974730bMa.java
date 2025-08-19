package X;

import android.content.Context;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC974730bMa {
    public boolean LIZ;
    public boolean LIZIZ;
    public volatile boolean LIZJ;

    public void LIZ(Context context, NearbyPageType nearbyPageType, TriggerAction triggerAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
    }

    public abstract InterfaceC973870bLC LIZIZ(Context context, NearbyPageType nearbyPageType, TriggerAction triggerAction, String str, int i);

    public final void LIZJ(Context context, NearbyPageType nearbyPageType, TriggerAction triggerAction, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        synchronized (this) {
            if (this.LIZJ) {
                return;
            }
            this.LIZJ = true;
            this.LIZIZ = z;
            this.LIZ = z2;
            LIZ(context, nearbyPageType, triggerAction);
        }
    }
}
