package X;

import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1640150sfq<T> implements InterfaceC1640190sfu<T> {
    public final List<InterfaceC1640260sg1> LIZ = new ArrayList();
    public String LIZIZ = "BaseMsgQueue";

    public final void LIZLLL() {
        if (((ArrayList) this.LIZ).size() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" triggerNewMessageArrived mListeners.size = 0");
            String strRelease = StringBuilderCache.release(sb);
            ErrorNo errorNo = ErrorNo.NO_CONSUMER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZIZ);
            sb2.append(" no consumer");
            C1640380sgD.LIZ("110", strRelease, GeckoXAdapter.INVALID_BUCKET_ID, new C1640400sgF(errorNo, StringBuilderCache.release(sb2)));
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1640260sg1) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC1640190sfu
    public final void LIZ(AbstractC1640110sfm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LIZ).contains(listener)) {
            ((ArrayList) this.LIZ).add(listener);
        }
    }
}
