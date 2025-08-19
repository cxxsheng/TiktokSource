package Y;

import X.C0BVR;
import X.C1135704Po;
import X.C1161304Zk;
import X.C1621630sBy;
import X.C271800AeF;
import X.C271890AeO;
import X.C276200AlL;
import X.C276210AlM;
import X.C276310AlW;
import X.C304720BqF;
import X.C304780BqL;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.model.ShowFastMatchEntryResult;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes52.dex */
public class AConsumerS141S0300000_6 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
        }
    }

    public static final void accept$4(AConsumerS141S0300000_6 aConsumerS141S0300000_6, Object obj) {
        ((C271800AeF) aConsumerS141S0300000_6.l2).onRecommendLoadRetryEvent((C1161304Zk) aConsumerS141S0300000_6.l0, (C271890AeO) aConsumerS141S0300000_6.l1, (C1135704Po) obj);
    }

    public static final void accept$2(AConsumerS141S0300000_6 aConsumerS141S0300000_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS141S0300000_6.l0;
        HashMap<String, String> map = (HashMap) aConsumerS141S0300000_6.l1;
        Bundle bundle = (Bundle) aConsumerS141S0300000_6.l2;
        Disposable disposable = c304780BqL.l;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEndingBlockingStrategy error");
        sb.append(C304720BqF.LIZ.getValue());
        ALogger.e("LiveBroadcastFragment", StringBuilderCache.release(sb));
        c304780BqL.wh(map);
        c304780BqL.th(bundle, "timeout", map);
    }

    public static final void accept$3(AConsumerS141S0300000_6 aConsumerS141S0300000_6, Object obj) {
        long j;
        C271800AeF c271800AeF = (C271800AeF) aConsumerS141S0300000_6.l2;
        C271890AeO c271890AeO = (C271890AeO) aConsumerS141S0300000_6.l0;
        C1161304Zk c1161304Zk = (C1161304Zk) aConsumerS141S0300000_6.l1;
        c271800AeF.getClass();
        if (c271890AeO.LJIILJJIL != null) {
            Bundle bundle = c1161304Zk.LJIILJJIL;
            if (bundle != null) {
                j = bundle.getLong("live.intent.extra.ROOM_ID");
            } else {
                j = 0;
            }
            c271890AeO.LJIILJJIL.LIZLLL(j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS141S0300000_6 aConsumerS141S0300000_6, Object obj) {
        String str;
        C304780BqL c304780BqL = (C304780BqL) aConsumerS141S0300000_6.l0;
        HashMap map = (HashMap) aConsumerS141S0300000_6.l1;
        Bundle bundle = (Bundle) aConsumerS141S0300000_6.l2;
        c304780BqL.getClass();
        boolean z = ((ShowFastMatchEntryResult) ((ExtraResponse) obj).LIZJ).showEntry;
        if (z) {
            str = "no_link_user";
        } else {
            str = "fast_match";
        }
        map.put("popup_strategy", str);
        c304780BqL.th(bundle, "end", map);
        if (z) {
            map.put("popup_strategy", "no_link_user");
            c304780BqL.uh(map);
            ((IInteractService) ServiceManager.getService(IInteractService.class)).getAudioTalkService().b0();
            if (c304780BqL.h == null) {
                AnchorFastMatchGuideDialog.Builder builder = new AnchorFastMatchGuideDialog.Builder(c304780BqL.getContext(), 1);
                builder.setLayouId(R.layout.__res_0x7f0d3ad3);
                builder.setTitle(C1621630sBy.LJJIII(R.string.__res_0x7f11b3f9));
                builder.setContent(C1621630sBy.LJJIII(R.string.__res_0x7f11b3fa));
                builder.setContentGravity(17);
                builder.setCanceledOnTouchOutside(false);
                builder.setLeftButton(C1621630sBy.LJJIII(R.string.__res_0x7f11920c), new ACListenerS201S0000000_6(6));
                builder.setRightButton(C1621630sBy.LJJIII(R.string.__res_0x7f11a378), new ACListenerS242S0200000_6(map, c304780BqL, 5));
                builder.setContentListener(new ACListenerS535S0100000_6(c304780BqL, 8));
                c304780BqL.h = builder.create();
            }
            if (!c304780BqL.h.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c304780BqL.h);
            }
        } else {
            c304780BqL.wh(map);
        }
        Disposable disposable = c304780BqL.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = c304780BqL.f1423m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static final void accept$5(AConsumerS141S0300000_6 aConsumerS141S0300000_6, Object obj) {
        boolean z;
        C276200AlL c276200AlL = (C276200AlL) aConsumerS141S0300000_6.l0;
        List list = (List) aConsumerS141S0300000_6.l1;
        List list2 = (List) aConsumerS141S0300000_6.l2;
        C0BVR c0bvr = (C0BVR) obj;
        c276200AlL.getClass();
        if (Lists.notEmpty(c0bvr.LIZ())) {
            HashMap map = new HashMap();
            List<C276310AlW> listLIZIZ = c0bvr.LIZ().get(0).LIZIZ();
            if (Lists.notEmpty(listLIZIZ)) {
                for (C276310AlW c276310AlW : listLIZIZ) {
                    C276210AlM c276210AlM = new C276210AlM();
                    c276210AlM.LIZ = c276310AlW.LIZJ();
                    if (c276310AlW.LIZIZ() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c276210AlM.LIZIZ = z;
                    long jLongValue = ((Long) list2.get(list.indexOf(String.valueOf(c276310AlW.LIZLLL())))).longValue();
                    if (c276310AlW.LIZIZ() == 1 && c276310AlW.LIZJ() != jLongValue) {
                        c276210AlM.LIZ = jLongValue;
                        c276210AlM.LIZIZ = false;
                    }
                    map.put(String.valueOf(c276210AlM.LIZ), c276210AlM);
                }
            }
            for (int i = 0; i < list2.size(); i++) {
                long jLongValue2 = ((Long) list2.get(i)).longValue();
                String str = (String) list.get(i);
                if (!map.containsKey(String.valueOf(jLongValue2)) && UserIdCompat.CC.isValidUid(str)) {
                    C276210AlM c276210AlM2 = new C276210AlM();
                    c276210AlM2.LIZ = jLongValue2;
                    c276210AlM2.LIZIZ = false;
                    map.put(String.valueOf(list2.get(i)), c276210AlM2);
                }
            }
            c276200AlL.d.setValue(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$1(Y.AConsumerS141S0300000_6 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS141S0300000_6.accept$1(Y.AConsumerS141S0300000_6, java.lang.Object):void");
    }

    public AConsumerS141S0300000_6(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AConsumerS141S0300000_6(X.C271800AeF r2, X.C271890AeO r3, X.C1161304Zk r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            int r5 = 3 - r5
            if (r5 == 0) goto L11
            r0 = r1
            r0.l2 = r2
            r0.l0 = r4
            r0.l1 = r3
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l2 = r2
            r0.l0 = r3
            r0.l1 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS141S0300000_6.<init>(X.0AeF, X.0AeO, X.04Zk, int):void");
    }
}
