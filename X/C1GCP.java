package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1GCP, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1GCP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Worker.Status.values().length];
        try {
            iArr[Worker.Status.Ready.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.pi.pag.br.PiaPostWorkerMessageMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Worker.Status.Create.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pi.pag.br.PiaPostWorkerMessageMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Worker.Status.Fetching.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pi.pag.br.PiaPostWorkerMessageMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Worker.Status.Terminate.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.pi.pag.br.PiaPostWorkerMessageMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
