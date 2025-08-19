package X;

import Y.ACallableS225S0000000_40;
import Y.AContinuationS691S0100000_47;
import android.view.View;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressChooseDialog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.ArrayList;

/* renamed from: X.1Bzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227381Bzp extends DebounceOnClickListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ C20849516ba b;

    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
    public final void doClick(View view) {
        C20849516ba c20849516ba = this.b;
        if (c20849516ba.h == null) {
            AddressChooseDialog addressChooseDialog = new AddressChooseDialog(this.b.getActivity(), new ArrayList());
            addressChooseDialog.setSelectorAreaPositionListener(new C2227391Bzq(this));
            c20849516ba.h = addressChooseDialog;
        }
        if (this.b.h.isShowing()) {
            return;
        }
        C20849516ba c20849516ba2 = this.b;
        if (c20849516ba2.e > 0) {
            if (c20849516ba2.h.isCityEmpty()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.b.h);
                Task.callInBackground(new ACallableS225S0000000_40(2)).continueWith(new AContinuationS691S0100000_47(this, 2), Task.UI_THREAD_EXECUTOR);
                return;
            } else {
                C20849516ba c20849516ba3 = this.b;
                c20849516ba3.h.setAddress(c20849516ba3.e, c20849516ba3.f, c20849516ba3.g);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.b.h);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c20849516ba2.h);
        Task.callInBackground(new ACallableS225S0000000_40(3)).continueWith(new AContinuationS691S0100000_47(this, 3), Task.UI_THREAD_EXECUTOR);
    }

    public C2227381Bzp(C20849516ba c20849516ba, TextView textView) {
        this.b = c20849516ba;
        this.a = textView;
    }
}
