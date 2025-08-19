package X;

import Y.ACListenerS54S0200000_42;
import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.19N0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19N0 extends RecyclerView.Adapter<C19N2> {
    public final Context a;
    public List<DevelopApp> b = new ArrayList();
    public final C15IX c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size() + 1;
    }

    public C19N0(Context context, C15IW c15iw) {
        this.a = context;
        this.c = c15iw;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C21570219Mz(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1ddf, viewGroup, false));
        }
        return new C19N1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1dde, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C19N2 c19n2 = (C19N2) viewHolder;
        if (i == 0) {
            C21570219Mz c21570219Mz = (C21570219Mz) c19n2;
            try {
                if (this.b.isEmpty()) {
                    C21569919Mw.LJ().LIZIZ(this.a, false);
                    c21570219Mz.a.setChecked(false);
                }
                DuxTextView duxTextView = c21570219Mz.b;
                C21569919Mw.LJ().getClass();
                duxTextView.setText(MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr());
                DuxTextView duxTextView2 = c21570219Mz.c;
                C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
                Application application = ApplicationHolder.getApplication();
                c21569919MwLJ.getClass();
                duxTextView2.setText(MiniGameServiceDefaultImpl.LJFF().getJsSdkVersion(application));
                DuxTextView duxTextView3 = c21570219Mz.d;
                C21569919Mw.LJ().getClass();
                duxTextView3.setText(C21569919Mw.LJI());
                DuxTextView duxTextView4 = c21570219Mz.e;
                C21569919Mw.LJ().getClass();
                duxTextView4.setText(DeviceidManager.INSTANCE.tryGetDeviceId());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.ada.dev26", "obidev2mod1maivhol", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("DevelopModeAdapter", "onBindSandboxMainViewHolder exception: " + e);
                return;
            }
        }
        C19N1 c19n1 = (C19N1) c19n2;
        DevelopApp developApp = this.b.get(i - 1);
        if (developApp != null) {
            if (developApp.getIsSandbox()) {
                c19n1.a.setText(String.format(this.a.getString(R.string.__res_0x7f117720), developApp.getAppName()));
            } else {
                c19n1.a.setText(developApp.getAppName());
            }
            c19n1.b.setText(developApp.getAppVersion());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19n1.itemView, new ACListenerS54S0200000_42(developApp, this, 51));
        }
    }
}
