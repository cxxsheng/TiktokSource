package com.bytedance.android.ec.opt.asynctask;

import X.InterfaceC347460Dcz;
import com.bytedance.android.ec.opt.asynctask.IDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShoppingAsyncTask {
    public static final ShoppingAsyncTask INSTANCE = new ShoppingAsyncTask();

    public final void run(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZ(task, 0);
    }

    public static void LIZ(Task task, int i) {
        IReady iReadyPolicy = task.policy();
        if (iReadyPolicy instanceof InterfaceC347460Dcz) {
            InterfaceC347460Dcz interfaceC347460DczParent = (InterfaceC347460Dcz) iReadyPolicy;
            do {
                interfaceC347460DczParent = interfaceC347460DczParent.parent();
            } while (!(interfaceC347460DczParent instanceof Policy));
            if (i != 0) {
                if (i == 1) {
                    IDispatcher.LIZ.getClass();
                    IDispatcher.Companion.LIZIZ.getValue().LIZ(interfaceC347460DczParent, task, 1);
                    return;
                }
                return;
            }
            IDispatcher.LIZ.getClass();
            IDispatcher.Companion.LIZIZ.getValue().LIZ(interfaceC347460DczParent, task, 0);
        }
    }
}
