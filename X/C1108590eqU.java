package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.handler.PriorityHandlerNew;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108590eqU<T> {
    public final CopyOnWriteArrayList<Observer<T>> LIZ = new CopyOnWriteArrayList<>();
    public final PriorityHandlerNew LIZIZ;
    public T LIZJ;

    public C1108590eqU() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        PriorityHandlerNew priorityHandlerNew = new PriorityHandlerNew(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(priorityHandlerNew, "ModuleLiveDataNew_<init>_priorityHandler");
        this.LIZIZ = priorityHandlerNew;
    }
}
