package X;

import com.ss.android.ugc.aweme.legoImp.task.RouteMonitorInitTask;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238720iEN {
    public static void LIZ(RunnableC1239160iF5 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ArrayList<Runnable> arrayList = RouteMonitorInitTask.b;
        synchronized (arrayList) {
            if (!RouteMonitorInitTask.c) {
                arrayList.add(runnable);
            } else {
                runnable.run();
            }
        }
    }
}
