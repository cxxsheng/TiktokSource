package Y;

import X.C1418590muU;
import X.C1430760nE7;
import X.C1447710nfS;
import X.C1447720nfT;
import X.C1456850nuC;
import X.C1486680ogJ;
import X.C1486690ogK;
import X.C1486740ogP;
import X.C1621630sBy;
import X.C20878916gK;
import X.C21063217Nz;
import X.InterfaceC1418610muW;
import X.InterfaceC1446490ndU;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.SingleSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public class AConsumerS47S0400000_30 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$1(AConsumerS47S0400000_30 aConsumerS47S0400000_30, Object obj) {
        Room room = (Room) ((ExtraResponse) obj).LIZJ;
        C1447710nfS.LIZ = room;
        if (room != null) {
            C1447710nfS.LJIIIIZZ((Activity) aConsumerS47S0400000_30.l1, (InterfaceC1446490ndU) aConsumerS47S0400000_30.l3, room, (C1447720nfT) ((Ref.ObjectRef) aConsumerS47S0400000_30.l2).element, true);
        } else {
            Activity activity = (Activity) aConsumerS47S0400000_30.l1;
            InterfaceC1446490ndU interfaceC1446490ndU = (InterfaceC1446490ndU) aConsumerS47S0400000_30.l3;
            C1447710nfS.LJI(activity);
            interfaceC1446490ndU.LIZ(-1, "");
        }
        ((Dialog) aConsumerS47S0400000_30.l0).dismiss();
        ((Activity) aConsumerS47S0400000_30.l1).finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS47S0400000_30 aConsumerS47S0400000_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7.data == 0) {
            C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "data is null");
            ((SingleSubject) aConsumerS47S0400000_30.l0).onError(new Exception("data is null"));
            return;
        }
        for (Object obj2 : (List) aConsumerS47S0400000_30.l1) {
            Map map = (Map) aConsumerS47S0400000_30.l2;
            Boolean bool = Boolean.FALSE;
            map.put(obj2, bool);
            if ("bindPhone".equals(obj2)) {
                if (((C1418590muU) c1430760nE7.data).LIZJ() == null) {
                    C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "bindPhone data is null");
                    ((SingleSubject) aConsumerS47S0400000_30.l0).onError(new Exception("bindPhone data is null"));
                    return;
                } else {
                    if (!((C1418590muU) c1430760nE7.data).LIZJ().LIZIZ()) {
                        C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "bindPhone not verified");
                        if (((C1418590muU) c1430760nE7.data).LIZJ().LIZJ()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("account_type", ((C1418590muU) c1430760nE7.data).LIZJ().LIZ());
                            ((InterfaceC1418610muW) C1486680ogJ.LIZ(InterfaceC1418610muW.class)).Rx((Activity) aConsumerS47S0400000_30.l3, bundle);
                        } else {
                            ((InterfaceC1418610muW) C1486680ogJ.LIZ(InterfaceC1418610muW.class)).dR0((Activity) aConsumerS47S0400000_30.l3);
                        }
                        ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
                        return;
                    }
                    ((Map) aConsumerS47S0400000_30.l2).put("bindPhone", Boolean.TRUE);
                }
            } else if ("verify".equals(obj2)) {
                if (((C1418590muU) c1430760nE7.data).LIZIZ() == null) {
                    C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "verify data is null");
                    ((SingleSubject) aConsumerS47S0400000_30.l0).onError(new Exception("verify data is null"));
                    return;
                }
                if (!((C1418590muU) c1430760nE7.data).LIZIZ().LIZ) {
                    if (((C1418590muU) c1430760nE7.data).LIZIZ().LIZJ()) {
                        C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "verify verifying");
                        ToastUtil.centerToast(R.string.__res_0x7f11b828);
                        ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
                        return;
                    }
                    ReadOnlyProperty readOnlyProperty = C1486740ogP.LIZIZ;
                    KProperty<?>[] kPropertyArr = C1486740ogP.LIZ;
                    if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[0])).booleanValue()) {
                        C1456850nuC c1456850nuC = new C1456850nuC((Activity) aConsumerS47S0400000_30.l3, 2);
                        c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f11b822);
                        c1456850nuC.LIZ.LJI = C1621630sBy.LJJIII(R.string.__res_0x7f11b825);
                        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11b823), new ACListenerS206S0000000_30(0));
                        c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11b824), new ACListenerS554S0100000_30(aConsumerS47S0400000_30, 3));
                        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
                        roomCenterDialogLIZ.setCanceledOnTouchOutside(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialogLIZ);
                        C21063217Nz.LIZ("livesdk_real_name_unfinished_remind_toast_show", new HashMap());
                        ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
                        return;
                    }
                    C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "verify not verified");
                    C1486690ogK.LIZIZ((Activity) aConsumerS47S0400000_30.l3, (String) C1486740ogP.LIZLLL.getValue(null, kPropertyArr[2]));
                    ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
                    return;
                }
                ((Map) aConsumerS47S0400000_30.l2).put("verify", Boolean.TRUE);
            } else if (!"faceRecognize".equals(obj2)) {
                continue;
            } else {
                if (((C1418590muU) c1430760nE7.data).LIZ() == null) {
                    C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "faceRecognize data is null");
                    ((SingleSubject) aConsumerS47S0400000_30.l0).onError(new Exception("faceRecognize data is null"));
                    return;
                }
                ((Map) aConsumerS47S0400000_30.l2).put("faceRecognize", bool);
                if (((C1418590muU) c1430760nE7.data).LIZ().LIZIZ()) {
                    C20878916gK.LJ("VERIFY_WITHDRAW_WALLETSERVICE", "faceRecognize need verify");
                    AlertDialog alertDialogCreate = new AlertDialog.Builder((Activity) aConsumerS47S0400000_30.l3).setTitle(R.string.__res_0x7f11b82e).setCancelable(true).setNegativeButton("取消", new ACListenerS206S0000000_30(1)).setPositiveButton(R.string.__res_0x7f11b82d, new ACListenerS554S0100000_30(aConsumerS47S0400000_30, 4)).create();
                    alertDialogCreate.setMessage(((C1418590muU) c1430760nE7.data).LIZ().LIZ());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
                    ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
                    return;
                }
                ((Map) aConsumerS47S0400000_30.l2).put("faceRecognize", Boolean.TRUE);
            }
        }
        ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
    }

    public AConsumerS47S0400000_30(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
