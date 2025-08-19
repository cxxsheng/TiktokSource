package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18SC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18SC<T> implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final Class<T> b;
    public final C11IQ<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C2315491FdY c2315491FdYQueryToStream;
        try {
            C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
            if (c2187421AcT != null && (c2315491FdYQueryToStream = c2187421AcT.queryToStream(this.a)) != null) {
                String strLJII = FileManager.LJII(FileManager.LIZ, c2315491FdYQueryToStream);
                C18S9 c18s9LIZ = C18S8.LIZ();
                Class<T> cls = this.b;
                c18s9LIZ.getClass();
                Object objLIZ = C18S9.LIZ(cls, strLJII);
                C11IQ<T> c11iq = this.c;
                if (c11iq != 0) {
                    c11iq.onSuccess(objLIZ);
                    return;
                }
                return;
            }
            C11IQ<T> c11iq2 = this.c;
            if (c11iq2 != null) {
                c11iq2.onFail(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ca.fil33", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C11IQ<T> c11iq3 = this.c;
            if (c11iq3 != null) {
                c11iq3.onFail(e);
            }
        }
    }

    public C18SC(String fileName, Class<T> clz, C11IQ<T> c11iq) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(clz, "clz");
        this.a = fileName;
        this.b = clz;
        this.c = c11iq;
    }
}
