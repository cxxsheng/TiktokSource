package Y;

import X.AbstractC1161020gD3;
import X.C1039703vE;
import X.C1102620egr;
import X.C1102690egy;
import X.C1104980ekf;
import X.C1107550eoo;
import X.C1108930er2;
import X.InterfaceC1106530enA;
import X.InterfaceC1109000er9;
import X.InterfaceC1161120gDD;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.prefetch.PrefetchBridge;
import com.bytedance.ies.tools.prefetch.IPrefetchProcessor;
import com.bytedance.ies.tools.prefetch.PrefetchMethodStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.api.popup.ICampaignPopup;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.popup.CampaignPopup;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ACallableS58S0300000_25 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS58S0300000_25 aCallableS58S0300000_25) {
        ICampaignPopup iCampaignPopupLIZIZ;
        BargainStartupDialogTask bargainStartupDialogTask = (BargainStartupDialogTask) aCallableS58S0300000_25.l0;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignPopup.class, false);
        if (serviceFromMap != null) {
            iCampaignPopupLIZIZ = (ICampaignPopup) serviceFromMap;
        } else {
            iCampaignPopupLIZIZ = CampaignPopup.LIZIZ();
        }
        bargainStartupDialogTask.g = iCampaignPopupLIZIZ.LIZ((FragmentActivity) aCallableS58S0300000_25.l1);
        InterfaceC1109000er9 interfaceC1109000er9 = ((BargainStartupDialogTask) aCallableS58S0300000_25.l0).g;
        if (interfaceC1109000er9 != null) {
            interfaceC1109000er9.LIZLLL((List) aCallableS58S0300000_25.l2);
            return null;
        }
        return null;
    }

    public static final Object call$1(ACallableS58S0300000_25 aCallableS58S0300000_25) {
        PrefetchBridge prefetchBridge = (PrefetchBridge) aCallableS58S0300000_25.l0;
        prefetchBridge.mStrongRefContainer.add(prefetchBridge.prefetchEmptyListener);
        new PrefetchMethodStub((IPrefetchProcessor) aCallableS58S0300000_25.l1, ((PrefetchBridge) aCallableS58S0300000_25.l0).prefetchEmptyListener).invokeForceFallback((JSONObject) aCallableS58S0300000_25.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS58S0300000_25 aCallableS58S0300000_25) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess get getCoinFriendDiggBottomBarInfo it not empty :");
        sb.append((Function2) aCallableS58S0300000_25.l0);
        campaignLogger.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        ((C1102620egr) aCallableS58S0300000_25.l1).LJII = ((C1102690egy) aCallableS58S0300000_25.l2).LIZLLL();
        Function2 function2 = (Function2) aCallableS58S0300000_25.l0;
        if (function2 != null) {
            function2.invoke((C1102690egy) aCallableS58S0300000_25.l2, Boolean.FALSE);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$5(ACallableS58S0300000_25 aCallableS58S0300000_25) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Function1<InterfaceC1161120gDD, Unit> function1LIZ = ((AbstractC1161020gD3) aCallableS58S0300000_25.l0).LIZ();
        final BulletContext bulletContext = (BulletContext) aCallableS58S0300000_25.l1;
        final AbstractC1161020gD3 abstractC1161020gD3 = (AbstractC1161020gD3) aCallableS58S0300000_25.l0;
        final Handler handler = (Handler) aCallableS58S0300000_25.l2;
        function1LIZ.invoke(new InterfaceC1161120gDD() { // from class: X.0gD6
            @Override // X.InterfaceC1161120gDD
            public final void LJFF() {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = new C1161070gD8(2, abstractC1161020gD3.LIZLLL());
                Handler handler2 = handler;
                if (handler2 != null) {
                    handler2.sendMessage(messageObtain);
                }
            }

            @Override // X.InterfaceC1161120gDD
            public final void onInitSuccess() {
                bulletContext.getContainerContext().LJIILIIL.recordTaskDuration(abstractC1161020gD3.LIZLLL(), System.currentTimeMillis() - jCurrentTimeMillis);
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = new C1161070gD8(1, abstractC1161020gD3.LIZLLL());
                Handler handler2 = handler;
                if (handler2 != null) {
                    handler2.sendMessage(messageObtain);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS58S0300000_25 aCallableS58S0300000_25) {
        String strReplace$default;
        Integer num = (Integer) aCallableS58S0300000_25.l0;
        if (num != null && num.intValue() > 0) {
            String strLIZJ = ((C1107550eoo) aCallableS58S0300000_25.l1).LIZJ();
            if (strLIZJ != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZJ, "{#gold_num}", String.valueOf((Integer) aCallableS58S0300000_25.l0), false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            C1107550eoo c1107550eooLIZ = C1107550eoo.LIZ((C1107550eoo) aCallableS58S0300000_25.l1, strReplace$default);
            CampaignLogger.INSTANCE.d("CoinFollowTaskManager", "coinManager is CoinPendantManager");
            BaseCoinManager baseCoinManager = ((CoinFollowTaskManager) aCallableS58S0300000_25.l2).coinManager;
            if ((baseCoinManager instanceof CoinPendantManager) && baseCoinManager != null) {
                baseCoinManager.LJIJJ(c1107550eooLIZ, 5, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS58S0300000_25 aCallableS58S0300000_25) {
        boolean z;
        final CoinReplaceTaskData coinReplaceTaskDataLIZJ;
        CoinShareTaskManager coinShareTaskManager = (CoinShareTaskManager) aCallableS58S0300000_25.l0;
        if (coinShareTaskManager.a == null) {
            return null;
        }
        final ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25((Function0) aCallableS58S0300000_25.l1, (Function0<Unit>) coinShareTaskManager, (CoinShareTaskManager) 68);
        final ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25((CoinShareTaskManager) aCallableS58S0300000_25.l0, (CoinShareTaskManager) aCallableS58S0300000_25.l2, (Function1<? super Exception, Unit>) 18);
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            aLambdaS601S0200000_25.invoke(null, null);
            CampaignLogger.INSTANCE.w("ShareTaskConnector", "shareTaskDone: not login");
        } else {
            ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
            if (iCoinShareManagerServiceLJJIJLIJ != null && (coinReplaceTaskDataLIZJ = iCoinShareManagerServiceLJJIJLIJ.LIZJ()) != null) {
                try {
                    CampaignLogger.INSTANCE.d("ShareTaskConnector", "currentShareTaskData");
                    C1104980ekf c1104980ekfLJ = coinReplaceTaskDataLIZJ.LJ();
                    if (c1104980ekfLJ != null) {
                        HashMap map = new HashMap();
                        String strLJIIJ = c1104980ekfLJ.LJIIJ();
                        if (strLJIIJ != null) {
                            map.put("token", strLJIIJ);
                        }
                        String strLJIIIIZZ = c1104980ekfLJ.LJIIIIZZ();
                        if (strLJIIIIZZ != null) {
                            map.put("task_id", strLJIIIIZZ);
                        }
                        String str = c1104980ekfLJ.LJIILIIL;
                        if (str == null) {
                            str = "";
                        }
                        map.put(MiPushMessage.KEY_EXTRA, str);
                        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                        if (iTaskServiceLJJII != null) {
                            iTaskServiceLJJII.LJJIFFI(map, new IUploadCallback() { // from class: X.0ejX
                                /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
                                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LIZ(java.lang.Integer r7, java.util.List r8, java.util.List r9, boolean r10) {
                                    /*
                                        r6 = this;
                                        r2 = 0
                                        java.lang.String r4 = "ShareTaskConnector"
                                        if (r10 == 0) goto L77
                                        com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
                                        java.lang.String r0 = "shareTaskDone onSuccess"
                                        r3.d(r4, r0)
                                        r5 = 0
                                        if (r9 == 0) goto L71
                                        int r0 = r9.size()
                                        if (r0 <= 0) goto L71
                                        com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
                                        if (r9 == 0) goto L25
                                        java.lang.Object r0 = r9.get(r5)
                                        X.0eky r0 = (X.C1105170eky) r0
                                        if (r0 == 0) goto L25
                                        java.lang.String r2 = r0.LIZLLL()
                                    L25:
                                        boolean r0 = r1.isNotNullOrEmpty(r2)
                                        if (r0 == 0) goto L71
                                        kotlin.jvm.functions.Function2<java.lang.Exception, com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData, kotlin.Unit> r2 = r1
                                        com.ss.android.ugc.campaign.coin.task.share.exception.ShareAntiHiJackException r1 = new com.ss.android.ugc.campaign.coin.task.share.exception.ShareAntiHiJackException
                                        r1.<init>()
                                        com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData r0 = r2
                                        r2.invoke(r1, r0)
                                    L37:
                                        if (r8 == 0) goto L67
                                        boolean r0 = r8.isEmpty()
                                        r0 = r0 ^ 1
                                        if (r0 == 0) goto L67
                                        java.lang.Object r2 = r8.get(r5)
                                        java.lang.String r2 = (java.lang.String) r2
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "open schema "
                                        r1.append(r0)
                                        r1.append(r2)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        r3.i(r4, r0)
                                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                                        android.content.Context r0 = r0.getApplicationContext()
                                        com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r2)
                                        r0.open()
                                    L67:
                                        com.ss.android.ugc.aweme.task.core.api.ITaskService r0 = com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl.LJJII()
                                        if (r0 == 0) goto L70
                                        r0.LJIJJ()
                                    L70:
                                        return
                                    L71:
                                        kotlin.jvm.functions.Function1<java.util.List<X.0eky>, kotlin.Unit> r0 = r3
                                        r0.invoke(r9)
                                        goto L37
                                    L77:
                                        com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "shareTaskDone onFailed "
                                        r1.append(r0)
                                        r1.append(r7)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        r3.d(r4, r0)
                                        com.ss.android.ugc.campaign.coin.task.share.exception.ShareFailCode r0 = com.ss.android.ugc.campaign.coin.task.share.exception.ShareFailCode.FREQ_FAILED_REASON_1
                                        int r1 = r0.getCode()
                                        if (r7 == 0) goto L9a
                                        int r0 = r7.intValue()
                                        if (r0 == r1) goto Lc4
                                    L9a:
                                        com.ss.android.ugc.campaign.coin.task.share.exception.ShareFailCode r0 = com.ss.android.ugc.campaign.coin.task.share.exception.ShareFailCode.FREQ_FAILED_REASON_2
                                        int r1 = r0.getCode()
                                        if (r7 == 0) goto Lb7
                                        int r0 = r7.intValue()
                                        if (r0 == r1) goto Lc4
                                        int r1 = r7.intValue()
                                        r0 = 1300001(0x13d621, float:1.82169E-39)
                                        if (r1 != r0) goto Lb7
                                        kotlin.jvm.functions.Function2<java.lang.Exception, com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData, kotlin.Unit> r0 = r1
                                        r0.invoke(r2, r2)
                                        return
                                    Lb7:
                                        kotlin.jvm.functions.Function2<java.lang.Exception, com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData, kotlin.Unit> r2 = r1
                                        com.ss.android.ugc.campaign.coin.task.share.exception.ShareNetworkException r1 = new com.ss.android.ugc.campaign.coin.task.share.exception.ShareNetworkException
                                        r1.<init>()
                                        com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData r0 = r2
                                        r2.invoke(r1, r0)
                                        return
                                    Lc4:
                                        kotlin.jvm.functions.Function2<java.lang.Exception, com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData, kotlin.Unit> r2 = r1
                                        com.ss.android.ugc.campaign.coin.task.share.exception.ShareFreqException r1 = new com.ss.android.ugc.campaign.coin.task.share.exception.ShareFreqException
                                        r1.<init>()
                                        com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData r0 = r2
                                        r2.invoke(r1, r0)
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1104280ejX.LIZ(java.lang.Integer, java.util.List, java.util.List, boolean):void");
                                }

                                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                                public final void uploadTaskResult2(boolean z2, List<String> list, List<C1105170eky> list2, Integer num, String str2) {
                                    IUploadCallback.DefaultImpls.uploadTaskResult2(this, z2, list, list2, num, str2);
                                }
                            }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
                        }
                    } else {
                        aLambdaS601S0200000_25.invoke(null, coinReplaceTaskDataLIZJ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.sha.sha49", "shtadon1", "java/lang/Exception", ProfileManager.VERSION);
                    aLambdaS601S0200000_25.invoke(e, coinReplaceTaskDataLIZJ);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getShareTask: throw = ");
                    sb2.append(e);
                    campaignLogger2.e("ShareTaskConnector", StringBuilderCache.release(sb2));
                }
            } else {
                CampaignLogger.INSTANCE.e("ShareTaskConnector", "getShareTask: throw null");
                aLambdaS601S0200000_25.invoke(null, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS58S0300000_25(Object obj, BargainStartupDialogTask bargainStartupDialogTask, FragmentActivity fragmentActivity, List<C1108930er2> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = bargainStartupDialogTask;
        this.l2 = fragmentActivity;
    }
}
