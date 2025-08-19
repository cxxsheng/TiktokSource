package X;

import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0VeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806890VeG extends AbstractC806900VeH<Boolean> implements C0UKH {
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveSkyShowEvent(C0UOT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(Boolean.valueOf(event.LIZ));
    }
}
