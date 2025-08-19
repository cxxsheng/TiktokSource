package X;

import Y.ACListenerS112S0300000_43;
import Y.ACListenerS65S0400000_43;
import android.content.Context;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.recharge.exchange.view.ExchangeConfirmDefaultView;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;

/* renamed from: X.17lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21165917lW implements InterfaceC21186917ou {
    public final /* synthetic */ C21167517lm a;

    @Override // X.InterfaceC21186917ou
    public final void LIZ(C21174517mu order) {
        Intrinsics.checkNotNullParameter(order, "order");
    }

    public C21165917lW(C21167517lm c21167517lm) {
        this.a = c21167517lm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // X.InterfaceC21186917ou
    public final void LIZIZ(Order order, C21174417mt handle) {
        long jLongValue;
        Context context;
        int i;
        int i2;
        String strLJJIIJ;
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Preference preference = C21059817Mr.LIZJ;
        KProperty<?>[] kPropertyArr = C21059817Mr.LIZ;
        if (((Boolean) preference.getValue(null, kPropertyArr[1])).booleanValue()) {
            String str = "java/lang/Throwable";
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                try {
                    jLongValue = ((Number) C21059817Mr.LIZIZ.getValue(null, kPropertyArr[0])).longValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.exc4.se.com127", "glaspro13ti", "java/lang/Throwable", ProfileManager.VERSION);
                    jLongValue = 0;
                }
                str = 7;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.rec5.exc4.se.com127", "gcanspro13", str, ProfileManager.VERSION);
            }
            if (Math.abs(jLongValue - jCurrentTimeMillis) / 86400 >= 7) {
                this.a.getClass();
                if (C21167517lm.LIZJ() > 0) {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1636450sZs != null) {
                        context = interfaceC1636450sZs.getContext();
                    } else {
                        context = null;
                    }
                    if (context != null) {
                        C21059817Mr.LIZIZ.setValue(null, C21059817Mr.LIZ[0], Long.valueOf(System.currentTimeMillis() / 1000));
                        this.a.getClass();
                        int iLIZJ = C21167517lm.LIZJ();
                        long jLJI = handle.LIZ.LIZ.LJI();
                        if (C20470314wc.LIZ()) {
                            i = R.string.__res_0x7f1190e1;
                        } else {
                            i = R.string.__res_0x7f1190e2;
                        }
                        String strLJJIII = C1621630sBy.LJJIII(i);
                        if (C20470314wc.LIZ()) {
                            i2 = R.string.__res_0x7f1190e8;
                        } else {
                            i2 = R.string.__res_0x7f1190e7;
                        }
                        long j = iLIZJ;
                        if (j >= jLJI) {
                            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1190e6, strLJJIII, C791650Uum.LIZIZ(jLJI), C633220Olp.LIZ());
                        } else if (iLIZJ > 0) {
                            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1190e5, strLJJIII, C791650Uum.LIZIZ(j), C791650Uum.LIZIZ(jLJI - j), C633220Olp.LIZ());
                        } else {
                            strLJJIIJ = "";
                        }
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        C1456850nuC c1456850nuC = new C1456850nuC(context, 2);
                        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a78;
                        c1456850nuC.LJI(i2);
                        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                        c1456860nuD.LJI = strLJJIIJ;
                        c1456860nuD.LJII = 17;
                        c1456860nuD.LJIJI = true;
                        c1456860nuD.LJIJJ = true;
                        c1456850nuC.LIZJ(R.string.__res_0x7f1190e9, new ACListenerS112S0300000_43(this, handle, booleanRef, 8));
                        c1456850nuC.LJ(R.string.__res_0x7f1190ea, new ACListenerS65S0400000_43(this, handle, booleanRef, this.a, 1));
                        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
                        ((ExchangeConfirmDefaultView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(roomCenterDialogLIZ.getRootView(), R.id.hz6)).setMOnSelectClickListner(new C0W7M() { // from class: X.17OB
                            @Override // X.C0W7M
                            public final void LIZ(boolean z) {
                                C21059817Mr.LIZJ.setValue(null, C21059817Mr.LIZ[1], Boolean.FALSE);
                                booleanRef.element = z;
                                RxBus.LIZJ().LIZ(new C17OC(Boolean.valueOf(z)));
                            }
                        });
                        Window window = roomCenterDialogLIZ.getWindow();
                        if (window != null) {
                            window.setWindowAnimations(R.style.__res_0x7f120b8b);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialogLIZ);
                        C21167817lp c21167817lp = handle.LIZ.LIZIZ;
                        C1148780ftJ.LIZLLL("livesdk_balance_deduction_popup_show", MapsKt__MapsKt.mapOf(TuplesKt.to("request_page", c21167817lp.LIZ.LIZLLL()), TuplesKt.to("charge_reason", c21167817lp.LIZ.LIZ())), IRoom.class, C274780Aj3.class);
                        return;
                    }
                    C21223317um.LIZJ(4, "CombinedPayProcessor", "Context is not available, processor is skipped", null);
                    handle.LIZ();
                    return;
                }
            }
        }
        handle.LIZ();
    }

    public static void LIZJ(C21167817lp c21167817lp, boolean z, boolean z2) {
        String str;
        String str2;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("request_page", c21167817lp.LIZ.LIZLLL());
        pairArr[1] = TuplesKt.to("charge_reason", c21167817lp.LIZ.LIZ());
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("if_deduction_default", str);
        if (z) {
            str2 = "yes";
        } else {
            str2 = "no";
        }
        pairArr[3] = TuplesKt.to("button_type", str2);
        C1148780ftJ.LIZLLL("livesdk_balance_deduction_popup_click", MapsKt__MapsKt.mapOf(pairArr), IRoom.class, C274780Aj3.class);
    }
}
