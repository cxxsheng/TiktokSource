package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.utils.IHandle;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714830ucI {
    public volatile int LIZ;
    public final WeakReference<InterfaceC1715060ucf> LIZIZ;
    public final ImHandler LIZJ;

    public final Message LIZ(int i) {
        return this.LIZJ.obtainMessage(i);
    }

    public C1714830ucI(Looper looper, InterfaceC1715060ucf interfaceC1715060ucf) {
        this.LIZJ = new ImHandler(looper, new IHandle() { // from class: X.0ucJ
            @Override // com.bytedance.im.core.utils.IHandle
            public final void handleMsg(Message msg) {
                C1714830ucI c1714830ucI = this.a;
                c1714830ucI.getClass();
                C1730040v0p.LIZ.getClass();
                C1715170ucq.LIZIZ.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                SDKManager.o.getIIMUtilService().getGetMsgThreadDispatchMonitor().LLILLJJLI(msg);
                InterfaceC1715060ucf interfaceC1715060ucf2 = c1714830ucI.LIZIZ.get();
                if (interfaceC1715060ucf2 != null) {
                    Object obj = msg.obj;
                    switch (msg.what) {
                        case 1:
                            interfaceC1715060ucf2.updateData(msg.arg1);
                            c1714830ucI.LIZJ.removeMessages(1);
                            if (c1714830ucI.LIZ != 0) {
                                c1714830ucI.LIZ = 0;
                                break;
                            }
                            break;
                        case 2:
                            if (c1714830ucI.LIZ == 0) {
                                c1714830ucI.LIZJ.sendEmptyMessageDelayed(1, 300L);
                            }
                            c1714830ucI.LIZ++;
                            break;
                        case 4:
                            if (obj != null) {
                                interfaceC1715060ucf2.updatePartly(obj, 0);
                                break;
                            }
                            break;
                        case 5:
                            if (obj != null) {
                                interfaceC1715060ucf2.updatePartly(obj, 1);
                                break;
                            }
                            break;
                        case 6:
                            if (obj != null) {
                                interfaceC1715060ucf2.updatePartly(obj, 2);
                                break;
                            }
                            break;
                        case 7:
                            if (obj != null) {
                                interfaceC1715060ucf2.updatePartly(obj, 3);
                                break;
                            }
                            break;
                        case 8:
                            interfaceC1715060ucf2.updateData(8);
                            break;
                    }
                }
            }
        }, false);
        this.LIZIZ = new WeakReference<>(interfaceC1715060ucf);
    }
}
