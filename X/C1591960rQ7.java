package X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591960rQ7 {
    public final InterfaceC1588880rL9 LIZ;
    public final Handler LIZIZ;
    public final InterfaceC1589230rLi LIZJ;
    public final Function1<List<? extends AbstractC1587520rIx<? extends IBaseLiveMessage>>, Unit> LIZLLL;
    public final List<AbstractC1587520rIx<? extends IBaseLiveMessage>> LJ;
    public boolean LJFF;
    public final WeakHandler.IHandler LJI;
    public WeakHandler LJII;
    public HandlerThread LJIIIIZZ;

    public final void LIZ() {
        HandlerThread handlerThread;
        if (this.LJ.isEmpty() && new SettingKey<C1591980rQ9>() { // from class: X.0rQ8
            {
                new C1591980rQ9();
                new C1591980rQ9();
            }
        }.getValue().LIZ) {
            return;
        }
        if (this.LJFF) {
            Iterator<AbstractC1587520rIx<? extends IBaseLiveMessage>> it = this.LJ.iterator();
            while (it.hasNext()) {
                it.next().LJIILLIIL = Long.valueOf(System.currentTimeMillis());
            }
        }
        if (this.LJII == null || (handlerThread = this.LJIIIIZZ) == null || !ThreadMethodProxy.isAlive(handlerThread)) {
            HandlerThread handlerThreadLIZ = C1593250rSC.LIZ();
            this.LJIIIIZZ = handlerThreadLIZ;
            WeakHandler weakHandler = new WeakHandler(handlerThreadLIZ.getLooper(), this.LJI);
            QmiHandler.setName2(weakHandler, "AsyncMsgProcessorAdapter_getRendHandler");
            this.LJII = weakHandler;
        }
        WeakHandler weakHandler2 = this.LJII;
        Intrinsics.checkNotNull(weakHandler2);
        Message.obtain(weakHandler2, 10086, new LinkedList(this.LJ)).sendToTarget();
        ((LinkedList) this.LJ).clear();
    }

    public C1591960rQ7(InterfaceC1588880rL9 textMessageConfig, TransmitHandler uiHandler, Function1 rendFunc) {
        C1588840rL5 processor = C1588840rL5.LIZ;
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        Intrinsics.checkNotNullParameter(uiHandler, "uiHandler");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(rendFunc, "rendFunc");
        this.LIZ = textMessageConfig;
        this.LIZIZ = uiHandler;
        this.LIZJ = processor;
        this.LIZLLL = rendFunc;
        this.LJ = new LinkedList();
        this.LJI = new WeakHandler.IHandler() { // from class: X.0rQ6
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                if (message != null && message.what == 10086) {
                    Object obj = message.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.LinkedList<com.bytedance.android.livesdk.interactivity.api.entity.AbsTextMessage<out com.bytedance.android.live.base.model.message.IBaseLiveMessage?>>");
                    final LinkedList linkedList = (LinkedList) obj;
                    C1591960rQ7 c1591960rQ7 = this.a;
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        c1591960rQ7.LIZJ.LIZ((AbstractC1587520rIx) it.next(), c1591960rQ7.LIZ);
                    }
                    final C1591960rQ7 c1591960rQ72 = this.a;
                    c1591960rQ72.LIZIZ.post(new Runnable() { // from class: X.0rQ5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1591960rQ72.LIZLLL.invoke(linkedList);
                        }
                    });
                }
            }
        };
    }
}
