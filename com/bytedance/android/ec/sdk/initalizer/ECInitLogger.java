package com.bytedance.android.ec.sdk.initalizer;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECInitLogger {
    public final int LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public ECInitLogger(int i) {
        this.LIZ = i;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZIZ = string;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((ECInitLogger$mHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.sdk.initalizer.ECInitLogger$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ECInitLogger$mHandler$2_invoke");
                return transmitHandler;
            }
        });
    }
}
