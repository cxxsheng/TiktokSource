package X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import com.ss.android.ugc.aweme.experiment.ReceiverLeakOptAB;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0HtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459540HtN {
    public static final ConcurrentHashMap<Integer, CopyOnWriteArraySet<BroadcastReceiver>> LIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(Context context, BroadcastReceiver broadcastReceiver) {
        if (!ReceiverLeakOptAB.LIZ()) {
            return;
        }
        while (context != null) {
            if (context instanceof Activity) {
                CopyOnWriteArraySet<BroadcastReceiver> copyOnWriteArraySet = LIZ.get(Integer.valueOf(System.identityHashCode(context)));
                if (copyOnWriteArraySet != null) {
                    copyOnWriteArraySet.remove(broadcastReceiver);
                    return;
                }
                return;
            }
            if (!(context instanceof ContextWrapper)) {
                return;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
    }

    public static void LIZ(Context context, BroadcastReceiver broadcastReceiver) {
        if (!ReceiverLeakOptAB.LIZ()) {
            return;
        }
        while (context != null) {
            if (context instanceof Activity) {
                int iIdentityHashCode = System.identityHashCode(context);
                ConcurrentHashMap<Integer, CopyOnWriteArraySet<BroadcastReceiver>> concurrentHashMap = LIZ;
                CopyOnWriteArraySet<BroadcastReceiver> copyOnWriteArraySet = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
                if (copyOnWriteArraySet == null) {
                    synchronized (C459540HtN.class) {
                        copyOnWriteArraySet = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
                        if (copyOnWriteArraySet == null) {
                            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                            concurrentHashMap.put(Integer.valueOf(iIdentityHashCode), copyOnWriteArraySet);
                        }
                    }
                }
                copyOnWriteArraySet.add(broadcastReceiver);
                return;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return;
            }
        }
    }
}
