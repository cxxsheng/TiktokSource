package X;

import Y.ACListenerS88S0100000_52;
import Y.ATListenerS656S0100000_52;
import android.app.Activity;
import android.app.Dialog;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.performance.views.PerftoolsLinearLayout;
import com.bytedance.android.live.performance.views.PerftoolsRelativeLayout;
import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1I3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381221I3h implements InterfaceC21415418kf, InterfaceC2381211I3g {
    public WindowManager LIZ;
    public PerftoolsRelativeLayout LIZJ;
    public PerftoolsLinearLayout LIZLLL;
    public FrameLayout LJ;
    public FrameLayout LJFF;
    public boolean LJI;
    public boolean LJII;
    public GridView LJIIIIZZ;
    public C21415318ke LJIIIZ;
    public RecyclerView LJIIJ;
    public C2243711Cl4 LJIIJJI;
    public LineChartView LJIIL;
    public LinearLayout LJIILIIL;
    public GridView LJIILJJIL;
    public C2381201I3f LJIILL;
    public TextView LJIILLIIL;
    public RecyclerView LJIIZILJ;
    public C2243681Cl1 LJIJ;
    public final IPerfToolsService LJIJI;
    public Dialog LJIJJ;
    public boolean LJIJJLI;
    public Activity LJJ;
    public final TransmitHandler LJJII;
    public Button LJJIII;
    public Button LJJIIJ;
    public final WindowManager.LayoutParams LIZIZ = new WindowManager.LayoutParams();
    public final ATListenerS656S0100000_52 LJIL = new ATListenerS656S0100000_52(this, 1);
    public int LJJI = -1;
    public int LJJIFFI = 1000;

    public final boolean LIZLLL() {
        RecyclerView recyclerView = this.LJIIJ;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        LinearLayout linearLayout = this.LJIILIIL;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public C2381221I3h() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PerfToolsPresenter_<init>_mPostHandler");
        this.LJJII = transmitHandler;
        this.LJIJI = (IPerfToolsService) ServiceManager.getService(IPerfToolsService.class);
    }

    public final void LIZ() {
        if (this.LIZ != null && this.LIZJ != null && this.LJI) {
            if (C1804930wxc.LIZ()) {
                this.LIZ.removeViewImmediate(this.LIZJ);
            } else {
                WindowManager windowManager = this.LIZ;
                PerftoolsRelativeLayout perftoolsRelativeLayout = this.LIZJ;
                WindowViewHook.onWindowViewRemoved(new Object[]{perftoolsRelativeLayout});
                windowManager.removeView(perftoolsRelativeLayout);
            }
            this.LJI = false;
        }
    }

    public final void LIZIZ() {
        if (this.LIZ != null && this.LIZLLL != null && this.LJII) {
            if (C1804930wxc.LIZ()) {
                this.LIZ.removeViewImmediate(this.LIZLLL);
            } else {
                WindowManager windowManager = this.LIZ;
                PerftoolsLinearLayout perftoolsLinearLayout = this.LIZLLL;
                WindowViewHook.onWindowViewRemoved(new Object[]{perftoolsLinearLayout});
                windowManager.removeView(perftoolsLinearLayout);
            }
            this.LJII = false;
        }
    }

    public final void LJFF() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.LIZIZ.type = 2038;
        } else {
            this.LIZIZ.type = 2002;
        }
        WindowManager.LayoutParams layoutParams = this.LIZIZ;
        layoutParams.format = -3;
        layoutParams.flags = layoutParams.flags | 32 | 8;
        layoutParams.softInputMode = 16;
    }

    public final void LIZJ() {
        Activity activity = this.LJJ;
        if (activity == null) {
            return;
        }
        PerftoolsLinearLayout perftoolsLinearLayout = (PerftoolsLinearLayout) LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d4028, (ViewGroup) null);
        this.LIZLLL = perftoolsLinearLayout;
        perftoolsLinearLayout.setActivity(this.LJJ);
        this.LJIIIIZZ = (GridView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.j8s);
        C21415318ke c21415318ke = new C21415318ke(this.LJJ, this);
        this.LJIIIZ = c21415318ke;
        c21415318ke.LIZIZ(0);
        c21415318ke.LIZIZ(1);
        c21415318ke.LIZIZ(4);
        c21415318ke.LIZIZ(2);
        c21415318ke.LIZIZ(3);
        c21415318ke.LIZIZ(5);
        c21415318ke.LIZIZ(6);
        c21415318ke.LIZIZ(7);
        c21415318ke.LIZIZ(8);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.dxn);
        this.LJFF = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS88S0100000_52(this, 2));
        this.LJIIIIZZ.setAdapter((ListAdapter) this.LJIIIZ);
        WindowManager.LayoutParams layoutParams = this.LIZIZ;
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.gravity = 80;
        LJFF();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZLLL, this.LJIL);
        WindowManager windowManager = this.LIZ;
        PerftoolsLinearLayout perftoolsLinearLayout2 = this.LIZLLL;
        WindowManager.LayoutParams layoutParams2 = this.LIZIZ;
        WindowViewHook.onWindowViewAdded(new Object[]{perftoolsLinearLayout2, layoutParams2});
        windowManager.addView(perftoolsLinearLayout2, layoutParams2);
        this.LJII = true;
    }
}
