package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0M1I, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1I implements Runnable {
    public CallbackRunnable _d_p;
    public Uri a;

    @Override // java.lang.Runnable
    public final void run() {
        C567130M6a c567130M6a = C567130M6a.LIZ;
        Uri uri = this.a;
        c567130M6a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - C567130M6a.LIZLLL > C567130M6a.LIZJ) {
            MediaChooseHelper.LIZIZ("notify user album changed");
            C567130M6a.LIZLLL = jCurrentTimeMillis;
            Iterator it = ((ArrayList) C567130M6a.LJ).iterator();
            while (it.hasNext()) {
                C0M1J c0m1j = (C0M1J) ((Reference) it.next()).get();
                if (c0m1j != null) {
                    c0m1j.sg(uri);
                }
            }
        }
    }
}
