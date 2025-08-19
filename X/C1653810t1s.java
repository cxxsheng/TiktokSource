package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653810t1s {
    public final C1653230t0w LIZ = new C1653230t0w();
    public final HashMap<QEntry, ArrayList<Integer>> LIZIZ = new HashMap<>();
    public final HashMap<QEntry, ArrayList<String>> LIZJ = new HashMap<>();
    public final HashMap<QEntry, InterfaceC1666740tMj> LIZLLL = new HashMap<>();

    public final ArrayList<String> LIZJ(QEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return this.LIZJ.get(entry);
    }

    public final void LIZIZ(final QEntry entry, final int i) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QEntryContext_addAvoidModuleMap");
        transmitHandler.post(new Runnable() { // from class: X.0t1u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZIZ.get(entry) == null) {
                    this.a.LIZIZ.put(entry, new ArrayList<>());
                }
                C1653810t1s c1653810t1s = this.a;
                QEntry entry2 = entry;
                c1653810t1s.getClass();
                Intrinsics.checkNotNullParameter(entry2, "entry");
                ArrayList<Integer> arrayList = c1653810t1s.LIZIZ.get(entry2);
                if (arrayList != null) {
                    if (arrayList.size() == 0) {
                        arrayList.add(Integer.valueOf(i));
                    } else {
                        if (arrayList.contains(Integer.valueOf(i))) {
                            return;
                        }
                        arrayList.add(Integer.valueOf(i));
                    }
                }
            }
        });
    }

    public final void LIZ(final QEntry entry, final String id) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(id, "id");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QEntryContext_addAvoidModuleIdMap");
        transmitHandler.post(new Runnable() { // from class: X.0t1t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZJ.get(entry) == null) {
                    this.a.LIZJ.put(entry, new ArrayList<>());
                }
                ArrayList<String> arrayListLIZJ = this.a.LIZJ(entry);
                if (arrayListLIZJ != null) {
                    if (arrayListLIZJ.size() == 0) {
                        arrayListLIZJ.add(id);
                    } else {
                        if (arrayListLIZJ.contains(id)) {
                            return;
                        }
                        arrayListLIZJ.add(id);
                    }
                }
            }
        });
    }
}
