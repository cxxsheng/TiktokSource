package Y;

import X.C1233980i6j;
import X.C1258510ikI;
import X.C1258520ikJ;
import X.C1265440ivT;
import X.C1275750jC6;
import X.C1275880jCJ;
import X.RunnableC1256820ihZ;
import X.RunnableC1256830iha;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2RecImgPreConnectExp;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.C2ImagePreConnectComponent;
import com.ss.android.ugc.aweme.experiment.GsonOptV2AB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public class ACallableS221S0000000_27 implements Callable {
    public final int $t;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        return C1265440ivT.LIZIZ();
    }

    public static final Object call$3(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        RunnableC1256820ihZ.a.run();
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        RunnableC1256830iha.a.run();
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        C1275880jCJ.LIZJ();
        return null;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS221S0000000_27(int r2) {
        /*
            r1 = this;
            r1.$t = r2
            switch(r2) {
                case 0: goto La;
                case 1: goto L5;
                case 2: goto La;
                case 3: goto L5;
                case 4: goto L5;
                case 5: goto La;
                case 6: goto La;
                case 7: goto La;
                default: goto L5;
            }
        L5:
            r0 = r1
        L6:
            r0.<init>()
            return
        La:
            r0 = r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS221S0000000_27.<init>(int):void");
    }

    public static final Object call$6(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        try {
            C1275750jC6.LJFF();
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.rt.sha46", "lam13asy1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$1(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        List<String> listLIZIZ = ((C1233980i6j) C2RecImgPreConnectExp.LIZIZ.getValue()).LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            try {
                TTNetInit.preconnectUrl((String) it.next());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.pe.C2ImagePreConnectComponent$onCreate$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        try {
            System.nanoTime();
            String strLIZIZ = C1275750jC6.LIZIZ();
            C1275750jC6.LIZLLL(strLIZIZ);
            C1275750jC6.LIZLLL(C1275750jC6.LIZJ());
            C1275750jC6.LIZ(C1275750jC6.LIZJ(), strLIZIZ, false);
            C1275750jC6.LIZJ = true;
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.rt.sha46", "lam7bac1cac4", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$2(ACallableS221S0000000_27 aCallableS221S0000000_27) {
        final Gson gson = new Gson();
        HashSet hashSet = new HashSet();
        Lazy lazy = GsonOptV2AB.GsonAdapterPreloadOpt.LIZIZ;
        if (((C1258510ikI) lazy.getValue()).LIZIZ()) {
            String[] strArrLIZ = ((C1258510ikI) lazy.getValue()).LIZ();
            if (strArrLIZ != null) {
                hashSet.addAll(Arrays.asList(strArrLIZ));
            }
        } else {
            hashSet.add("com/bytedance/ies/android/rifle/settings/RifleAdSettingManager$SettingsModel");
            hashSet.add("com/bytedance/android/btm/impl/setting/BtmSettingModel");
            hashSet.add("com/bytedance/android/bst/api/config/BstInnerConfigWrap");
            hashSet.add("com/ss/android/ugc/aweme/deeplink/back/BackSettingsList$DeepLinkRefactorModel");
            hashSet.add("com/ss/android/ugc/aweme/routemonitor/sdk_impl/RouteMonitorCombineBizEventConfig");
            hashSet.add("com/ss/android/ugc/route_monitor/impl/route_out/components_config/AppRouteOutBackgroundComponentConfig");
            hashSet.add("com/ss/android/ugc/aweme/familiar/experiment/HomePageEntranceExtensionsConfig");
            hashSet.add("com/ss/android/ugc/aweme/global/config/settings/pojo/DouyinOrderSetting");
            hashSet.add("com/ss/android/ugc/aweme/routemonitor/sdk_impl/AppBackgroundComponentConfig");
            hashSet.add("com/ss/android/ugc/aweme/legoImp/task/HoraeInitTask$HoraeIgnoreConfigData");
            hashSet.add("com/ss/android/ugc/aweme/commerce/service/models/MallTopTabIconConfig");
            hashSet.add("com/bytedance/ies/ugc/aweme/dito/config/DitoSetting");
            hashSet.add("com/ss/android/ugc/aweme/challenge/data/LocalHashTag");
            hashSet.add("com/ss/android/ugc/aweme/familiar/model/EntranceExtensionsItemConfig");
            hashSet.add("com/bytedance/ies/bullet/service/base/settings/CommonConfig");
        }
        final HashSet hashSet2 = new HashSet(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                Class clsLIZ = C1258520ikJ.LIZ((String) it.next());
                if (clsLIZ != null) {
                    hashSet2.add(clsLIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gsonopt.GsonPreloader$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        GsonReflectExperiment.INSTANCE.forcePreloadAdapter(new Runnable() { // from class: X.0DbG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    gson.getAdapter((Class) it2.next());
                }
            }
        });
        return null;
    }

    public ACallableS221S0000000_27(C2ImagePreConnectComponent c2ImagePreConnectComponent, int i) {
        this.$t = i;
    }
}
