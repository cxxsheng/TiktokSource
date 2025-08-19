package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.helper.LayoutState;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class HandlerC1375070lmI extends TransmitHandler {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f3282t = 0;
    public final int r;
    public final /* synthetic */ C1375050lmG s;

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == this.r) {
                C1375050lmG c1375050lmG = this.s;
                if (c1375050lmG.LJIJI == LayoutState.SHOW) {
                    c1375050lmG.LJ();
                }
            }
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1375070lmI(C1375050lmG c1375050lmG, Looper looper) {
        super(looper);
        this.s = c1375050lmG;
        this.r = 1;
    }
}
