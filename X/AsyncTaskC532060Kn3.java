package X;

import android.os.Handler;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;

/* renamed from: X.0Kn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class AsyncTaskC532060Kn3 extends PthreadAsyncTask<String, Void, Object> {
    public final Handler h;
    public final int i;
    public final boolean j;

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.h.obtainMessage(this.i, obj).sendToTarget();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.io.FileInputStream] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doInBackground(java.lang.Object[] r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AsyncTaskC532060Kn3.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    public AsyncTaskC532060Kn3(TransmitHandler transmitHandler, int i) {
        this.h = transmitHandler;
        this.i = i;
    }

    public AsyncTaskC532060Kn3(int i, WeakHandler weakHandler) {
        this.h = weakHandler;
        this.i = i;
        this.j = true;
    }
}
