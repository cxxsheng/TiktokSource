package X;

import android.content.Context;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465030o7O {
    public final Context LIZ;
    public final long LIZIZ;
    public volatile int LIZJ;
    public volatile IMessageManager LIZLLL;

    public final synchronized void LIZIZ() {
        if (this.LIZJ > 0) {
            this.LIZJ--;
            if (this.LIZJ == 0) {
                C1465310o7q.LJI("停止接收游戏IM", "");
                IMessageManager iMessageManager = this.LIZLLL;
                if (iMessageManager != null) {
                    iMessageManager.stopMessage(true);
                }
            }
        }
    }

    public final synchronized IMessageManager LIZ(boolean z) {
        IMessageManager iMessageManager;
        if (this.LIZLLL == null) {
            IMessageManager iMessageManagerLIZ = C1407700mcv.LIZ(this.LIZIZ, z, this.LIZ);
            C1465310o7q.LJI("游戏IM通道创建", "");
            this.LIZLLL = iMessageManagerLIZ;
        }
        iMessageManager = this.LIZLLL;
        Intrinsics.checkNotNull(iMessageManager);
        return iMessageManager;
    }

    public C1465030o7O(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = j;
    }
}
