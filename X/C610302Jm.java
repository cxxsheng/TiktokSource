package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C610302Jm {
    public final List<PreABMockInterceptor> LIZ;

    public C610302Jm(Collection<PreABMockInterceptor> collection) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        if (collection != null) {
            arrayList.addAll(collection);
        }
        Collections.sort(arrayList, new Comparator<PreABMockInterceptor>() { // from class: X.02Jn
            @Override // java.util.Comparator
            public final int compare(PreABMockInterceptor preABMockInterceptor, PreABMockInterceptor preABMockInterceptor2) {
                return preABMockInterceptor2.getPriority() - preABMockInterceptor.getPriority();
            }
        });
    }

    public final <T> T LIZ(String str, JsonElement jsonElement, Class<T> cls) {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        T t2 = null;
        while (it.hasNext()) {
            PreABMockInterceptor preABMockInterceptor = (PreABMockInterceptor) it.next();
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.int2.PreInterceptorManager", "int", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (preABMockInterceptor.shouldIntercept(str) && (t2 = (T) preABMockInterceptor.LIZ(str, jsonElement, cls)) != null) {
                break;
            }
        }
        return t2;
    }
}
