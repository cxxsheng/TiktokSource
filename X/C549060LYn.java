package X;

import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0LYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549060LYn {
    public static volatile C549060LYn LIZJ;
    public long LIZ;
    public ExecutorService LIZIZ;

    public static C549060LYn LIZ() {
        if (LIZJ == null) {
            synchronized (C549060LYn.class) {
                if (LIZJ == null) {
                    LIZJ = new C549060LYn();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZIZ(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.LIZ >= 3600000) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "diff-patch-temp");
            C0LY3.LIZIZ(file);
            final ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (File file2 : fileArrListFiles) {
                    if (jCurrentTimeMillis - file2.lastModified() >= 7200000) {
                        arrayList.add(file2);
                    }
                }
            }
            if (arrayList.size() != 0) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
                this.LIZIZ.execute(new Runnable() { // from class: X.0LY4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C0LY3.LIZ((File) it.next());
                        }
                    }
                });
            }
        }
        this.LIZ = jElapsedRealtime;
    }
}
