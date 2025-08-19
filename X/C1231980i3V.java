package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.store.TaskRecord;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0i3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1231980i3V {
    public static volatile C1231980i3V LIZJ;
    public final List<RunnableC1232030i3a> LIZ = new ArrayList();
    public final TransmitHandler LIZIZ;

    public C1231980i3V() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadTrigger_<init>_handler");
        this.LIZIZ = transmitHandler;
    }

    public static C1231980i3V LIZ() {
        if (LIZJ == null) {
            synchronized (C1231980i3V.class) {
                if (LIZJ == null) {
                    LIZJ = new C1231980i3V();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZIZ(TaskRecord taskRecord) {
        Aweme aweme = taskRecord.LIZIZ;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && taskRecord.LIZLLL != null) {
            RunnableC1232030i3a runnableC1232030i3a = new RunnableC1232030i3a(taskRecord);
            ((ArrayList) this.LIZ).add(runnableC1232030i3a);
            this.LIZIZ.postDelayed(runnableC1232030i3a, taskRecord.LIZ);
        }
    }
}
