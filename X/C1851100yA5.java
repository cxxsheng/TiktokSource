package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1851100yA5 {
    public final InterfaceC1851070yA2 LIZ;

    public void LIZ() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public C1851100yA5(InterfaceC1851070yA2 iListHandler) {
        Intrinsics.checkNotNullParameter(iListHandler, "iListHandler");
        this.LIZ = iListHandler;
    }
}
