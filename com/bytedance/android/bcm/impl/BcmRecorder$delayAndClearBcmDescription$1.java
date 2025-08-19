package com.bytedance.android.bcm.impl;

import X.C2304101F0r;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS934S0100000_50;

/* loaded from: classes47.dex */
public final class BcmRecorder$delayAndClearBcmDescription$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PageInfo a;

    public BcmRecorder$delayAndClearBcmDescription$1(PageInfo pageInfo) {
        this.a = pageInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2304101F0r.LJ.submitCPUTask(new AnonymousClass1(), false);
    }

    /* renamed from: com.bytedance.android.bcm.impl.BcmRecorder$delayAndClearBcmDescription$1$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = BtmPageRecorder.LIZ;
            Iterator it = ((HashSet) BtmPageRecorder.LIZLLL(new ALambdaS934S0100000_50(this, 0))).iterator();
            while (it.hasNext()) {
                BcmRecorder.LIZIZ.remove(it.next());
            }
        }
    }
}
