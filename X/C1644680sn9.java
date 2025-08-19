package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644680sn9 extends GiftStateMachineConfig.Event {
    public final long LIZIZ;
    public final String LIZJ;

    public C1644680sn9() {
        this(0L, 7);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return this.LIZJ;
    }

    public C1644680sn9(long j, int i) {
        String TAG;
        j = (i & 2) != 0 ? 0L : j;
        if ((i & 4) != 0) {
            TAG = "HideDialog";
        } else {
            TAG = null;
        }
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.LIZIZ = j;
        this.LIZJ = TAG;
    }
}
