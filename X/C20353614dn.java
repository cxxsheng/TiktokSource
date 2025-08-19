package X;

import com.ss.android.ad.lynx.api.ILynxEventListener;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20353614dn extends AbstractC20343414c9 {
    public static final /* synthetic */ int LJI = 0;
    public volatile ILynxEventListener LIZIZ;
    public final ConcurrentLinkedQueue<Pair<String, JSONObject>> LIZJ;
    public final AtomicBoolean LIZLLL;
    public final AtomicBoolean LJ;
    public final AtomicBoolean LJFF;

    public final boolean LIZ() {
        if (this.LJ.get() && this.LIZLLL.get()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        ILynxEventListener iLynxEventListener;
        if (LIZ()) {
            if (this.LJFF.compareAndSet(false, true)) {
                try {
                    if (LIZ() && (iLynxEventListener = this.LIZIZ) != null) {
                        while (true) {
                            Pair<String, JSONObject> pairPoll = this.LIZJ.poll();
                            if (pairPoll == null) {
                                break;
                            } else {
                                iLynxEventListener.sendGlobalEvent(pairPoll.getFirst(), pairPoll.getSecond());
                            }
                        }
                    }
                } finally {
                    this.LJFF.set(false);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20353614dn(String receiverId) {
        super(receiverId);
        Intrinsics.checkNotNullParameter(receiverId, "receiverId");
        this.LIZJ = new ConcurrentLinkedQueue<>();
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new AtomicBoolean(false);
        this.LJFF = new AtomicBoolean(false);
    }

    @Override // com.bytedance.android.ad.rewarded.api.OnJsEventListener
    public void onEvent(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZ()) {
            ILynxEventListener iLynxEventListener = this.LIZIZ;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent(event, jSONObject);
                return;
            }
            return;
        }
        this.LIZJ.add(TuplesKt.to(event, jSONObject));
    }
}
