package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;

/* renamed from: X.19Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21570219Mz extends C19N2 {
    public final DuxSwitch a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final /* synthetic */ C19N0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21570219Mz(C19N0 c19n0, View view) {
        super(view);
        this.f = c19n0;
        DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wt__res_0x7f0a954d);
        this.a = duxSwitch;
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14__res_0x7f0ab6aa);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14__res_0x7f0ab6a9);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14__res_0x7f0ab6ab);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._149_res_0x7f0ab6a8);
        duxSwitch.setClickable(true);
        C21569919Mw.LJ().getClass();
        duxSwitch.setChecked(C21569919Mw.LJIIIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.19My
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C21570219Mz c21570219Mz = this.a;
                c21570219Mz.getClass();
                if (z) {
                    C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
                    Context context = c21570219Mz.f.a;
                    c21569919MwLJ.getClass();
                    if (C21569919Mw.LJIIIZ()) {
                        ALog.i("DevelopManager", "already in develop mode");
                        return;
                    }
                    ALog.i("DevelopManager", "enterDevelopMode");
                    if (c21569919MwLJ.LIZJ().isEmpty()) {
                        ALog.i("DevelopManager", "app list is empty, can not enter develop mode");
                        DuxToast.showToast(context, R.string.__res_0x7f112b64, (Drawable) null);
                        c21570219Mz.a.setChecked(false);
                        return;
                    } else {
                        c21569919MwLJ.LJIIL(context, true, true, true);
                        if ((!((ArrayList) c21569919MwLJ.LIZLLL()).isEmpty()) && !BdpAppKVUtil.getInstance().getProcessSafeSp(context, C21569919Mw.LJFF()).getBoolean("restartAfterBindingSandbox", false)) {
                            DuxToast.showToast(context, R.string.__res_0x7f11772a, (Drawable) null);
                        }
                        c21570219Mz.a.setChecked(true);
                        return;
                    }
                }
                C21569919Mw.LJ().LIZIZ(c21570219Mz.f.a, true);
            }
        });
    }
}
