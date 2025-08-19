package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469680oEt {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Context context) {
        C17R1 c17r1LJFF;
        C17R1 c17r1LJFF2;
        InterfaceC1162204Zt<? extends ParticipateStatus> interfaceC1162204ZtFr0;
        C17R1 c17r1LJFF3;
        C17R1 c17r1LJFF4;
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH0;
        C17R1 c17r1LJFF5;
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH02;
        InterfaceC1476180oPN value;
        LotteryState state;
        C21072517Ro c21072517Ro;
        List<Integer> list;
        int i;
        if (((Boolean) C0Q6W.P0.getValue(null, C0Q6W.LIZ[325])).booleanValue() && (c17r1LJFF = C1635900sYz.LJFF()) != null && c17r1LJFF.fr0() != null && (c17r1LJFF2 = C1635900sYz.LJFF()) != null && (interfaceC1162204ZtFr0 = c17r1LJFF2.fr0()) != null && interfaceC1162204ZtFr0.getValue() != null && (c17r1LJFF3 = C1635900sYz.LJFF()) != null && c17r1LJFF3.VH0() != null && (c17r1LJFF4 = C1635900sYz.LJFF()) != null && (interfaceC1162704ZyVH0 = c17r1LJFF4.VH0()) != null && interfaceC1162704ZyVH0.getValue() != null && context != null && (c17r1LJFF5 = C1635900sYz.LJFF()) != null && (interfaceC1162704ZyVH02 = c17r1LJFF5.VH0()) != null && (value = interfaceC1162704ZyVH02.getValue()) != null && (state = value.getState()) != null) {
            if (state instanceof C1485830oew) {
                c21072517Ro = ((C1485830oew) state).LIZ;
            } else if (state instanceof C1485820oev) {
                c21072517Ro = ((C1485820oev) state).LIZ;
            } else if (state instanceof C1485810oeu) {
                c21072517Ro = ((C1485810oeu) state).LIZ;
            } else if (state instanceof C21073417Rx) {
                c21072517Ro = ((C21073417Rx) state).LIZIZ;
            }
            if (c21072517Ro == null || (list = c21072517Ro.LJI) == null || !list.contains(51)) {
                return false;
            }
            C17R1 c17r1LJFF6 = C1635900sYz.LJFF();
            Intrinsics.checkNotNull(c17r1LJFF6);
            if (c17r1LJFF6.fr0().getValue() == ParticipateStatus.PARTICIPATEINSUCCESS && LiveInfraPluginProperties.LIVE_LOTTERY_RETAIN_DIALOG_IS_NEED_SHOW.LIZ().booleanValue()) {
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3aa7, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vff);
                final RadioButton radioButton = (RadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qp7);
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 2) {
                    i = R.string.__res_0x7f11ac7b;
                } else {
                    i = R.string.__res_0x7f11ac7d;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
                if (textView != null) {
                    textView.setText(i);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(radioButton, 404));
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
                c1263404qD.LIZ = true;
                C1263404qD c1263404qD2 = new C1263404qD();
                c1263404qD2.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119414);
                c1263404qD2.LIZ = true;
                c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.055b
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_LOTTERY_RETAIN_DIALOG_IS_NEED_SHOW;
                        Boolean boolValueOf = Boolean.valueOf(!radioButton.isChecked());
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, boolValueOf);
                        RxBus.LIZJ().LIZ(new LiveEvent(58));
                        commonAlertDialog.dismiss();
                    }
                };
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LJ = viewInflate;
                c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                c1872707Fa.LJIIIZ = true;
                c1872707Fa.LJIIJ = false;
                c1872707Fa.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f086504);
                c1872707Fa.LJII = Float.valueOf(0.0f);
                c1872707Fa.LJIIIIZZ = Float.valueOf(0.0f);
                c1872707Fa.LJI = Float.valueOf(0.0f);
                c1872707Fa.LIZ();
                return true;
            }
        }
        return false;
    }
}
