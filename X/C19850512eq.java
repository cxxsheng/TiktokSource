package X;

import com.bytedance.common.utility.Logger;
import com.ixigua.downloader.pojo.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.12eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19850512eq implements InterfaceC19850712es {
    public final /* synthetic */ C19850412ep LIZ;

    public C19850512eq(C19850412ep c19850412ep) {
        this.LIZ = c19850412ep;
    }

    public final void LIZ(RunnableC19850812et runnableC19850812et, int i, Map<String, String> map) {
        C19849712ei c19849712eiLIZLLL;
        Set<InterfaceC19850612er> setLIZIZ;
        Logger.debug();
        if (runnableC19850812et != null) {
            Task task = runnableC19850812et.a;
            boolean z = false;
            if (task != null && (setLIZIZ = (c19849712eiLIZLLL = C19849712ei.LIZLLL()).LIZIZ(task)) != null) {
                for (InterfaceC19850612er interfaceC19850612er : setLIZIZ) {
                    if (interfaceC19850612er.LIZIZ(task, i, map)) {
                        z = true;
                    } else {
                        synchronized (c19849712eiLIZLLL.LJI) {
                            Set set = (Set) ((HashMap) c19849712eiLIZLLL.LJI).get(task);
                            if (set != null) {
                                set.remove(interfaceC19850612er);
                                if (set.isEmpty()) {
                                    ((HashMap) c19849712eiLIZLLL.LJI).remove(task);
                                }
                            }
                        }
                    }
                }
                if (z) {
                    this.LIZ.LJ(runnableC19850812et);
                }
            }
        }
        this.LIZ.getClass();
    }
}
