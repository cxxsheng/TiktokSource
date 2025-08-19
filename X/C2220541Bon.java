package X;

import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Bon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2220541Bon implements InterfaceC2220551Boo {
    public final /* synthetic */ C1CRX LIZ;

    public final String LIZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.LIZIZ.getClass().getSimpleName());
        sb.append(" ");
        View view = this.LIZ.LIZIZ;
        Context context = view.getContext();
        int id = view.getId();
        if (context == null) {
            str = "not attach " + view.hashCode();
        } else if (id == -1) {
            str = "no id " + view.hashCode();
        } else {
            try {
                str = context.getResources().getResourceEntryName(id) + " " + view.hashCode();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.fp.uni12.InvalidateCall", "gna", "java/lang/Exception", ProfileManager.VERSION);
                str = "error id " + view.hashCode();
            }
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C2220541Bon(C1CRX c1crx) {
        this.LIZ = c1crx;
    }
}
