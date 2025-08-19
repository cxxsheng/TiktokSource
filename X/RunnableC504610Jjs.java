package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC504610Jjs implements Runnable {
    public CallbackRunnable _d_p;
    public final Function0<Boolean> a;
    public final Function2<Aweme, String, Unit> b;
    public Aweme c;
    public String d;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c == null) {
            return;
        }
        if (!this.a.invoke().booleanValue()) {
            CommentContainerCallback.LJIILLIIL.post(this);
        } else {
            this.b.invoke(this.c, this.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC504610Jjs(Function0<Boolean> checkState, Function2<? super Aweme, ? super String, Unit> block) {
        Intrinsics.checkNotNullParameter(checkState, "checkState");
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = checkState;
        this.b = block;
    }

    public final void LIZ(final Aweme aweme, final String str) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            CommentContainerCallback.LJIILLIIL.post(new Runnable() { // from class: X.0Jjt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(aweme, str);
                }
            });
            return;
        }
        this.c = aweme;
        this.d = str;
        TransmitHandler transmitHandler = CommentContainerCallback.LJIILLIIL;
        QmiHandler.removeCallbacks2(transmitHandler, this);
        transmitHandler.postDelayed(this, 300L);
    }
}
