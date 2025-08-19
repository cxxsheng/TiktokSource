package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.social.experiment.PrivateSyncTaskCrashFixSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBC implements C0GB6 {
    public final TransmitHandler LIZ;
    public final ArrayList<C0GB9<?>> LIZIZ;
    public final List<C0GB9<?>> LIZJ;
    public C0GBA LIZLLL;
    public boolean LJ;

    public C0GBC() {
        List<C0GB9<?>> arrayList;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrivateSyncTask_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new ArrayList<>();
        if (((Boolean) PrivateSyncTaskCrashFixSettings.LIZ.getValue()).booleanValue()) {
            arrayList = Collections.synchronizedList(new ArrayList());
            Intrinsics.checkNotNull(arrayList);
        } else {
            arrayList = new ArrayList<>();
        }
        this.LIZJ = arrayList;
    }

    @Override // X.C0GB6
    public final void LIZ(C0GB9<?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZJ.add(task);
        if (this.LIZJ.size() == this.LIZIZ.size()) {
            this.LIZ.post(new Runnable() { // from class: X.0GBB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0GBC c0gbc = this.a;
                    C0GBA c0gba = c0gbc.LIZLLL;
                    if (c0gba != null) {
                        c0gba.onResult(c0gbc.LIZJ);
                    }
                }
            });
        }
    }
}
