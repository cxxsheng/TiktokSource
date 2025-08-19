package X;

import com.bytedance.helios.api.config.ApiStatistics;
import com.bytedance.helios.sdk.appops.AppOpsHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1247270iSA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ int c;

    public RunnableC1247270iSA(String str, Throwable th, int i) {
        this.a = str;
        this.b = th;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Set<String> set = AppOpsHandler.LIZ;
        AppOpsHandler.LIZ(this.c, 2, this.a, this.b);
        ArrayList<ConcurrentHashMap<String, AtomicLong>> arrayList = C1247910iTC.LIZ;
        String str = this.a;
        Iterator<ApiStatistics> it = C1247910iTC.LIZJ.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                ApiStatistics next = it.next();
                if (!(!Intrinsics.areEqual(next.LJFF(), "appops"))) {
                    if (!next.LJI()) {
                        if (next.LIZJ().isEmpty() || next.LIZJ().contains(str)) {
                            break;
                        }
                    } else if (!next.LIZJ().contains(str)) {
                        break;
                    }
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        C1247910iTC.LIZJ(i, str);
    }
}
