package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.xsearch.music.SearchMusicForLynx;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873700Y9d implements WeakHandler.IHandler, InterfaceC872110Y3a {
    public final InterfaceC873680Y9b a;
    public final Lazy b;

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        this.a.LJJLI();
    }

    public final WeakHandler LIZ() {
        return (WeakHandler) this.b.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        QmiHandler.removeMessages2(LIZ(), 16);
        this.a.LJIIIIZZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        QmiHandler.removeMessages2(LIZ(), 16);
        this.a.LJIIIZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(LIZ(), null);
        QmiHandler.removeMessages2(LIZ(), 16);
        this.a.releaseMedia();
    }

    public C873700Y9d(SearchMusicForLynx mediaView) {
        Intrinsics.checkNotNullParameter(mediaView, "mediaView");
        this.a = mediaView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 923));
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        QmiHandler.removeMessages2(LIZ(), 16);
        Message message = new Message();
        message.what = 16;
        LIZ().sendMessageDelayed(message, j);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 16) {
            this.a.LJJLIIIJLJLI();
        }
    }
}
