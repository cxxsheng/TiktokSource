package com.bytedance.android.anniex.scene.handler.idle;

import X.C789570UrQ;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0000100_19;

/* loaded from: classes13.dex */
public final class IdleSignalCenter {
    public static final IdleSignalCenter LIZ = new IdleSignalCenter();
    public static final List<C789570UrQ> LIZIZ = new ArrayList();
    public static final TransmitHandler LIZJ;

    public final synchronized boolean LIZ() {
        LIZIZ();
        return ((ArrayList) LIZIZ).isEmpty();
    }

    public final synchronized void LIZIZ() {
        CollectionsKt__MutableCollectionsKt.removeAll((List) LIZIZ, (Function1) new ALambdaS24S0000100_19(System.currentTimeMillis(), 0));
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IdleSignalCenter_<clinit>_mainHandler");
        LIZJ = transmitHandler;
    }
}
