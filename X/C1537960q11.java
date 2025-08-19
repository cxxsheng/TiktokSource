package X;

import android.os.AsyncTask;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537960q11 {
    public static void LIZ(final InterfaceC1538000q15 interfaceC1538000q15) {
        Boolean boolLIZ = AnnieConfigSettingKeys.CANCEL_CDN_PENDING_REQUEST.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "CANCEL_CDN_PENDING_REQUEST.value");
        if (boolLIZ.booleanValue()) {
            AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: X.0q10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Collection<AbstractC1534390pvG> collectionValues = interfaceC1538000q15.LIZ().values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "getPendingRequest().values");
                    Iterator<T> it = collectionValues.iterator();
                    while (it.hasNext()) {
                        ((AbstractC1534390pvG) it.next()).LIZ();
                    }
                }
            });
        }
        interfaceC1538000q15.LIZ().clear();
    }
}
