package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1864240yVH {
    public final RunnableC1864260yVJ LIZ;
    public final RunnableC788370UpU LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    public AbstractC1864240yVH() {
        this(0);
    }

    public void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
    }

    public void LJ(Context activity, RunnableC1864260yVJ diCollector) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diCollector, "diCollector");
    }

    public /* synthetic */ AbstractC1864240yVH(int i) {
        this("");
    }

    public void LIZLLL(Context activity) {
        C1865870yXu preloader = C1865870yXu.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(preloader, "preloader");
    }

    public final void LJFF(boolean z) {
        if (C01G2.LIZ(2)) {
            this.LIZJ = z;
        }
    }

    public AbstractC1864240yVH(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = new RunnableC1864260yVJ(tag);
        this.LIZIZ = new RunnableC788370UpU(tag);
    }

    public final void LIZ(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZLLL) {
            return;
        }
        synchronized (this) {
            if (!this.LIZLLL) {
                LJ(activity, this.LIZ);
                this.LIZLLL = true;
            }
        }
    }

    public final void LIZIZ(FragmentActivity activity, InterfaceC1866910yZa container) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        LIZ(activity);
        RunnableC1864260yVJ runnableC1864260yVJ = this.LIZ;
        runnableC1864260yVJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(runnableC1864260yVJ.a);
        sb.append(" inject to ripsDI");
        IMLog.i(StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) runnableC1864260yVJ.b).iterator();
        while (it.hasNext()) {
            ((C1865900yXx) it.next()).LIZ(container);
        }
    }
}
