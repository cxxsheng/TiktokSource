package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1735306k8;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;

/* loaded from: classes34.dex */
public final class ScheduleCloseTimeManager {
    public static boolean LIZIZ;
    public static Disposable LIZJ;
    public static int LIZLLL;
    public static final List<InterfaceC1735306k8> LIZ = new ArrayList();
    public static long LJ = -2;
    public static String LJFF = "";

    public static void LIZ() {
        LIZLLL = 0;
        LJ = -2L;
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1735306k8) it.next()).LIZIZ();
        }
    }

    public static void LIZIZ(long j) {
        Disposable disposable = LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LJ = j;
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        Observable observableLIZ = ObservableCompat.LIZ(0L, 1000L, timeUnit);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        LIZJ = observableLIZ.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(385), 374));
    }
}
