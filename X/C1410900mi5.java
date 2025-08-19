package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;

/* renamed from: X.0mi5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410900mi5 {
    public final JsBridge2 LIZ;
    public final IHybridComponent LIZIZ;
    public IMessageManager LIZJ;

    public final void LIZ() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release message: ");
        IMessageManager iMessageManager = this.LIZJ;
        if (iMessageManager != null) {
            numValueOf = Integer.valueOf(iMessageManager.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LIZIZ(StringBuilderCache.release(sb));
        IMessageManager iMessageManager2 = this.LIZJ;
        if (iMessageManager2 != null) {
            iMessageManager2.release();
        }
        this.LIZJ = null;
    }

    public static void LIZIZ(String str) {
        ALogger.i("VenueMessageMethods", str);
    }

    public C1410900mi5(JsBridge2 jsBridge2, IHybridComponent iHybridComponent) {
        this.LIZ = jsBridge2;
        this.LIZIZ = iHybridComponent;
    }
}
