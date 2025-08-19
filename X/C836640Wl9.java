package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Wl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836640Wl9 {
    public final Context LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final WindowManager.LayoutParams LIZLLL;
    public final Rect LJ;
    public final int[] LJFF;
    public final int[] LJI;

    public final void LIZ() {
        if (this.LIZIZ.getParent() != null) {
            WindowManager windowManager = (WindowManager) this.LIZ.getSystemService("window");
            View view = this.LIZIZ;
            WindowViewHook.onWindowViewRemoved(new Object[]{view});
            windowManager.removeView(view);
        }
    }

    public C836640Wl9(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.LIZLLL = layoutParams;
        this.LJ = new Rect();
        this.LJFF = new int[2];
        this.LJI = new int[2];
        this.LIZ = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d00b9, (ViewGroup) null);
        this.LIZIZ = viewInflate;
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nhr);
        layoutParams.setTitle(C836640Wl9.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.__res_0x7f120290;
        layoutParams.flags = 24;
    }
}
