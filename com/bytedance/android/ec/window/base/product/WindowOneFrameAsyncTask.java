package com.bytedance.android.ec.window.base.product;

import X.C358950DvW;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.product.WindowOneFrameAsyncTask;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class WindowOneFrameAsyncTask {
    public static final ArrayList<Runnable> LIZ = new ArrayList<>();
    public static final WindowOneFrameAsyncTask$handler$1 LIZIZ;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: com.bytedance.android.ec.window.base.product.WindowOneFrameAsyncTask$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 0) {
                        ArrayList<Runnable> arrayList = WindowOneFrameAsyncTask.LIZ;
                        final ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList.clear();
                        Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
                        ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.ec.window.base.product.WindowOneFrameAsyncTask$handler$1$handleMessage$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Iterator<Runnable> it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    Runnable next = it.next();
                                    if (next != null) {
                                        next.run();
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        eCWindowTaskManagerLIZ.getClass();
                        ECWindowTaskManager.LIZ(function0);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "WindowOneFrameAsyncTask_<clinit>_handler");
        LIZIZ = (WindowOneFrameAsyncTask$handler$1) transmitHandler;
    }

    public static void LIZ(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (!ThreadUtils.isMainThread()) {
            LIZIZ.post(new Runnable() { // from class: X.0Dz3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<Runnable> arrayList = WindowOneFrameAsyncTask.LIZ;
                    WindowOneFrameAsyncTask.LIZ(runnable);
                }
            });
            return;
        }
        LIZ.add(runnable);
        WindowOneFrameAsyncTask$handler$1 windowOneFrameAsyncTask$handler$1 = LIZIZ;
        if (!QmiHandler.hasMessages2(windowOneFrameAsyncTask$handler$1, 0)) {
            windowOneFrameAsyncTask$handler$1.sendEmptyMessage(0);
        }
    }
}
