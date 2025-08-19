package X;

import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459850nz2 {
    public final IMessageManager LIZ;
    public final ArrayList<AbstractC1459950nzC<?>> LIZIZ = new ArrayList<>();

    public C1459850nz2(IMessageManager iMessageManager) {
        this.LIZ = iMessageManager;
    }

    public final void LIZ(AbstractC1459950nzC<?> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.LIZ;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(listener.LIZ().getIntType(), listener.LIZ);
        }
        this.LIZIZ.add(listener);
    }
}
