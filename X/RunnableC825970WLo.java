package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.comonui.TuringAlertDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0WLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class RunnableC825970WLo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ InterfaceC826000WLr b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Map f;
    public final /* synthetic */ Map g;
    public final /* synthetic */ C825950WLm h;

    @Override // java.lang.Runnable
    public final void run() {
        String string = this.a.getString(R.string.__res_0x7f11b424);
        String string2 = this.a.getString(R.string.__res_0x7f11b42d);
        C296590Bd8 c296590Bd8 = new C296590Bd8();
        c296590Bd8.LIZ = string;
        c296590Bd8.LIZIZ = string2;
        c296590Bd8.LIZJ = this.a.getString(R.string.__res_0x7f11b42b);
        c296590Bd8.LIZLLL = this.a.getString(R.string.__res_0x7f11b42c);
        TuringAlertDialog turingAlertDialog = new TuringAlertDialog(this.a, c296590Bd8, true, new C08NZ() { // from class: X.0WLp
            @Override // X.C08NZ
            public final void LIZ() {
                WeakReference<TuringAlertDialog> weakReference = this.LIZ.h.LIZIZ;
                if (weakReference != null && weakReference.get() != null) {
                    this.LIZ.h.LIZIZ.get().dismiss();
                    this.LIZ.h.LIZIZ.clear();
                    this.LIZ.h.LIZIZ = null;
                }
                RunnableC825970WLo runnableC825970WLo = this.LIZ;
                ((C825990WLq) runnableC825970WLo.b).LIZ(runnableC825970WLo.c, runnableC825970WLo.d);
            }

            @Override // X.C08NZ
            public final void LIZIZ() {
                WeakReference<TuringAlertDialog> weakReference = this.LIZ.h.LIZIZ;
                if (weakReference != null && weakReference.get() != null) {
                    this.LIZ.h.LIZIZ.get().dismiss();
                    this.LIZ.h.LIZIZ.clear();
                    this.LIZ.h.LIZIZ = null;
                }
                RunnableC825970WLo runnableC825970WLo = this.LIZ;
                runnableC825970WLo.h.LIZIZ(runnableC825970WLo.e, runnableC825970WLo.f, runnableC825970WLo.g, runnableC825970WLo.b);
            }

            @Override // X.C08NZ
            public final void onCancel() {
                WeakReference<TuringAlertDialog> weakReference = this.LIZ.h.LIZIZ;
                if (weakReference != null && weakReference.get() != null) {
                    this.LIZ.h.LIZIZ.get().dismiss();
                    this.LIZ.h.LIZIZ.clear();
                    this.LIZ.h.LIZIZ = null;
                }
                RunnableC825970WLo runnableC825970WLo = this.LIZ;
                ((C825990WLq) runnableC825970WLo.b).LIZ(runnableC825970WLo.c, runnableC825970WLo.d);
            }
        });
        this.h.LIZIZ = new WeakReference<>(turingAlertDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog);
    }

    public RunnableC825970WLo(C825950WLm c825950WLm, Activity activity, InterfaceC826000WLr interfaceC826000WLr, int i, String str, String str2, Map map, Map map2) {
        this.h = c825950WLm;
        this.a = activity;
        this.b = interfaceC826000WLr;
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = map;
        this.g = map2;
    }
}
