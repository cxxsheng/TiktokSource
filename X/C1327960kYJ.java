package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.view.widget.statusview.AVLoadingLayout;

/* renamed from: X.0kYJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1327960kYJ {
    public final Context LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public int LJ = -1;

    public C1327960kYJ(Context context) {
        if (context != null) {
            this.LIZ = context;
            return;
        }
        throw new IllegalArgumentException("DmtStatusView.Builder:Context can not be null");
    }

    public static C1327960kYJ LIZ(Context context) {
        C1327960kYJ c1327960kYJ = new C1327960kYJ(context);
        AVLoadingLayout aVLoadingLayout = new AVLoadingLayout(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
        c1327960kYJ.LIZIZ = aVLoadingLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
        return c1327960kYJ;
    }
}
