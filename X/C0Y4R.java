package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.media.longvideov2.SearchLongVideoV2PlayCore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y4R, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y4R implements WeakHandler.IHandler, InterfaceC872110Y3a {
    public final InterfaceC873680Y9b a;
    public final C0Y4M b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 922));

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJJLI();
        }
    }

    public final WeakHandler LIZ() {
        return (WeakHandler) this.c.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.LJIIIZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(LIZ(), null);
        QmiHandler.removeMessages2(LIZ(), 16);
        InterfaceC873680Y9b interfaceC873680Y9b = this.a;
        if (interfaceC873680Y9b != null) {
            interfaceC873680Y9b.releaseMedia();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        Aweme aweme;
        QmiHandler.removeMessages2(LIZ(), 16);
        Message message = new Message();
        message.what = 16;
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            aweme = c0y4m.LJII;
        } else {
            aweme = null;
        }
        message.obj = aweme;
        LIZ().sendMessageDelayed(message, j);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        C0Y4M c0y4m;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 16) {
            Object obj = msg.obj;
            if ((obj instanceof Aweme) && (c0y4m = this.b) != null && (aweme = c0y4m.LJII) != null) {
                if (!(obj instanceof Aweme)) {
                    obj = null;
                }
                if (aweme.equals(obj)) {
                    Function0<Unit> function0 = this.b.LJIJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    InterfaceC873680Y9b interfaceC873680Y9b = this.a;
                    if (interfaceC873680Y9b != null) {
                        interfaceC873680Y9b.LJJLIIIJLJLI();
                    }
                }
            }
        }
    }

    public C0Y4R(SearchLongVideoV2PlayCore searchLongVideoV2PlayCore, C0Y4M c0y4m) {
        this.a = searchLongVideoV2PlayCore;
        this.b = c0y4m;
    }
}
