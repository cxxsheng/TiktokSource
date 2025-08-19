package X;

import Y.ACListenerS18S0200000_4;
import Y.AObserverS254S0100000_24;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabMultiScreenOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092300eQD extends AbstractC1075310dyo {
    public View LIZIZ;
    public DuxImageView LIZJ;
    public TextView LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092300eQD(InterfaceC1072640duV tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.InterfaceC1318950kJm
    public final void update(int i) {
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        FragmentActivity activityP = this.LIZ.getActivityP();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(activityP);
        if (autoNextViewModelLIZ != null) {
            LIZJ(i, autoNextViewModelLIZ.Zk1());
        }
    }

    @Override // X.InterfaceC1318950kJm
    public final void LIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        QLiveData<Boolean> qLiveDataYk1;
        DuxImageView duxImageView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b4m);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b4o);
        } else {
            textView = null;
        }
        this.LIZLLL = textView;
        if (view != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b4n);
        }
        this.LIZJ = duxImageView;
        FragmentActivity activityP = this.LIZ.getActivityP();
        if (activityP == null) {
            return;
        }
        AutoNextViewModel.e.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(activityP);
        View view2 = this.LIZIZ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(autoNextViewModelLIZ, this, 289));
        }
        if (autoNextViewModelLIZ != null && (qLiveDataYk1 = autoNextViewModelLIZ.Yk1()) != null) {
            qLiveDataYk1.observe(activityP, new AObserverS254S0100000_24(this, 35));
        }
    }

    public final void LIZJ(int i, boolean z) {
        if (this.LIZ.LJLLILLLL() == 4) {
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.LIZLLL;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        if (PadBottomTabMultiScreenOpt.LIZ() && (i == 3 || i == 4 || i == 2)) {
            return;
        }
        if (z) {
            DuxImageView duxImageView = this.LIZJ;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f084b27);
            }
            TextView textView3 = this.LIZLLL;
            if (textView3 != null) {
                textView3.setText("连播开启");
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.LIZJ;
        if (duxImageView2 != null) {
            duxImageView2.setImageResource(R.drawable.__res_0x7f084b26);
        }
        TextView textView4 = this.LIZLLL;
        if (textView4 == null) {
            return;
        }
        textView4.setText("连播关闭");
    }
}
