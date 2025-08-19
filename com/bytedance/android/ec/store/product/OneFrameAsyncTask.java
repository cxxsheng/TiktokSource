package com.bytedance.android.ec.store.product;

import X.C0NRZ;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.product.OneFrameAsyncTask;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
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

/* loaded from: classes7.dex */
public final class OneFrameAsyncTask {
    public static final ArrayList<Runnable> LIZ = new ArrayList<>();
    public static final OneFrameAsyncTask$handler$1 LIZIZ;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: com.bytedance.android.ec.store.product.OneFrameAsyncTask$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 0) {
                        ArrayList<Runnable> arrayList = OneFrameAsyncTask.LIZ;
                        final ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList.clear();
                        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.ec.store.product.OneFrameAsyncTask$handler$1$handleMessage$1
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
                        eCTaskManagerLIZ.getClass();
                        ECTaskManager.LIZIZ(function0);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "OneFrameAsyncTask_<clinit>_handler");
        LIZIZ = (OneFrameAsyncTask$handler$1) transmitHandler;
    }

    public static void LIZ(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (!ThreadUtils.isMainThread()) {
            LIZIZ.post(new Runnable() { // from class: X.0NYh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<Runnable> arrayList = OneFrameAsyncTask.LIZ;
                    OneFrameAsyncTask.LIZ(runnable);
                }
            });
            return;
        }
        LIZ.add(runnable);
        OneFrameAsyncTask$handler$1 oneFrameAsyncTask$handler$1 = LIZIZ;
        if (!QmiHandler.hasMessages2(oneFrameAsyncTask$handler$1, 0)) {
            oneFrameAsyncTask$handler$1.sendEmptyMessage(0);
        }
    }
}
