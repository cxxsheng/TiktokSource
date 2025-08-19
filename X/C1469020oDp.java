package X;

import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469020oDp {
    public final IMessageManager LIZ;
    public final ArrayList<AbstractC1469030oDq<?>> LIZIZ = new ArrayList<>();

    public C1469020oDp(IMessageManager iMessageManager) {
        this.LIZ = iMessageManager;
    }

    public final void LIZ(AbstractC1469030oDq<?> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.LIZ;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(listener.LIZ().getIntType(), listener.LIZJ);
        }
        this.LIZIZ.add(listener);
    }
}
