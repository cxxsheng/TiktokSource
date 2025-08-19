package X;

import Y.AObjectS323S0100000_32;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593090rRw {
    public final Handler LIZ;
    public final Function1<IMemberMessage, BaseEnterUserMessage> LIZIZ;
    public final Function1<BaseEnterUserMessage, Unit> LIZJ;
    public final WeakHandler.IHandler LIZLLL;
    public WeakHandler LJ;
    public HandlerThread LJFF;

    public C1593090rRw(Handler uiHandler, AObjectS323S0100000_32 processFunc, AObjectS323S0100000_32 rendFunc) {
        Intrinsics.checkNotNullParameter(uiHandler, "uiHandler");
        Intrinsics.checkNotNullParameter(processFunc, "processFunc");
        Intrinsics.checkNotNullParameter(rendFunc, "rendFunc");
        this.LIZ = uiHandler;
        this.LIZIZ = processFunc;
        this.LIZJ = rendFunc;
        this.LIZLLL = new WeakHandler.IHandler() { // from class: X.0rRx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                if (message != null && message.what == 12345) {
                    Object obj = message.obj;
                    if ((obj instanceof IMemberMessage) && obj != null) {
                        final BaseEnterUserMessage baseEnterUserMessage = (BaseEnterUserMessage) this.a.LIZIZ.invoke(obj);
                        final C1593090rRw c1593090rRw = this.a;
                        c1593090rRw.LIZ.post(new Runnable() { // from class: X.0rS1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1593090rRw.LIZJ.invoke(baseEnterUserMessage);
                            }
                        });
                    }
                }
            }
        };
    }
}
