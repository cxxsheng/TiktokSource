package Y;

import X.C08CF;
import X.C1114080ezL;
import X.C1280290jJQ;
import X.C19921012qD;
import X.C1GPA;
import X.C1GPP;
import X.C1GPS;
import X.C1GPT;
import X.C1GPW;
import X.C1HKU;
import X.C21630519eG;
import X.C21631219eN;
import X.C2360271HKs;
import X.C779860Ubl;
import X.SurfaceHolderCallbackC2360281HKt;
import android.content.Context;
import android.view.SurfaceView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.api.TaskNativeRequest;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.TaskModel;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.wechattask.DyliteGoldWechatTaskServiceImpl;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1000100_4;
import kotlin.jvm.internal.ALambdaS9S1000100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ACallableS437S0100000_51 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$2(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        return ((Function0) aCallableS437S0100000_51.l0).invoke();
    }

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
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        C1GPA c1gpa = (C1GPA) aCallableS437S0100000_51.l0;
        if (c1gpa != null) {
            c1gpa.LIZIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$13(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ((C1HKU) aCallableS437S0100000_51.l0).LIZ();
        return null;
    }

    public static final Object call$14(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ((DyliteGoldWechatTaskServiceImpl) aCallableS437S0100000_51.l0).rulesManager.getClass();
        WeChatTaskRulesManager.LIZLLL();
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ((DyliteGoldWechatTaskServiceImpl) aCallableS437S0100000_51.l0).rulesManager.getClass();
        WeChatTaskRulesManager.LIZLLL();
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        return ((CallInBackgroundCallback) aCallableS437S0100000_51.l0).onResult(new TaskModel());
    }

    public static final Object call$5(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ((SurfaceHolderCallbackC2360281HKt) aCallableS437S0100000_51.l0).LIZIZ();
        return null;
    }

    public static final Object call$6(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        return ((CallInBackgroundCallback) aCallableS437S0100000_51.l0).onResult(new TaskModel());
    }

    public static final Object call$8(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        IScanView iScanView = ((QRCodeScanPresenterV2) aCallableS437S0100000_51.l0).LIZIZ;
        if (iScanView != null) {
            iScanView.showLoadingDialog();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        return Integer.valueOf(BdpPool.getImpl().execute((BdpTask) aCallableS437S0100000_51.l0));
    }

    public static final Object call$11(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        Context context = ((ScanSurfaceView) aCallableS437S0100000_51.l0).getContext();
        if (context != null) {
            ScanSurfaceView scanSurfaceView = (ScanSurfaceView) aCallableS437S0100000_51.l0;
            synchronized (context) {
                IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.stop();
                }
            }
            return null;
        }
        return null;
    }

    public static final Object call$12(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aCallableS437S0100000_51.l0;
        synchronized (scanQRCodeActivityV2) {
            IQRCodeScanner iQRCodeScanner = scanQRCodeActivityV2.h;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.stop();
            }
        }
        return null;
    }

    public static final Object call$21(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        CallInBackgroundCallback callInBackgroundCallback = (CallInBackgroundCallback) aCallableS437S0100000_51.l0;
        if (callInBackgroundCallback != null) {
            return callInBackgroundCallback.onResult(new TaskModel());
        }
        return null;
    }

    public static final Object call$4(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        C2360271HKs c2360271HKs = (C2360271HKs) aCallableS437S0100000_51.l0;
        synchronized (c2360271HKs) {
            IQRCodeScanner iQRCodeScanner = c2360271HKs.e;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.stop();
            }
        }
        return null;
    }

    public static final Object call$7(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        CallInBackgroundCallback callInBackgroundCallback = (CallInBackgroundCallback) aCallableS437S0100000_51.l0;
        if (callInBackgroundCallback != null) {
            return callInBackgroundCallback.onResult(new TaskModel());
        }
        return null;
    }

    public static final Object call$10(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ScanSurfaceView scanSurfaceView = (ScanSurfaceView) aCallableS437S0100000_51.l0;
        IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
        if (iQRCodeScanner == null) {
            return null;
        }
        synchronized (scanSurfaceView) {
            iQRCodeScanner.stop();
            iQRCodeScanner.release();
            if (AvOutsideServiceImpl.LIZ().abTestService().abNewScanByAlgorithm()) {
                iQRCodeScanner.stopPicScan();
            }
            iQRCodeScanner.setScanListener(null);
            iQRCodeScanner.removeCloseCameraVerification(scanSurfaceView);
            scanSurfaceView.b = null;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        C2360271HKs c2360271HKs = (C2360271HKs) aCallableS437S0100000_51.l0;
        if (c2360271HKs.e != null) {
            synchronized (c2360271HKs) {
                IQRCodeScanner iQRCodeScanner = c2360271HKs.e;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.stop();
                }
                IQRCodeScanner iQRCodeScanner2 = c2360271HKs.e;
                if (iQRCodeScanner2 != null) {
                    iQRCodeScanner2.release();
                }
                IQRCodeScanner iQRCodeScanner3 = c2360271HKs.e;
                if (iQRCodeScanner3 != null) {
                    iQRCodeScanner3.setScanListener(null);
                }
                IQRCodeScanner iQRCodeScanner4 = c2360271HKs.e;
                if (iQRCodeScanner4 != null) {
                    iQRCodeScanner4.removeCloseCameraVerification((SurfaceView) c2360271HKs._$_findCachedViewById(R.id.zj9));
                }
                c2360271HKs.e = null;
            }
        }
        return null;
    }

    public static final Object call$9(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aCallableS437S0100000_51.l0;
        if (scanQRCodeActivityV2.h == null) {
            return null;
        }
        synchronized (scanQRCodeActivityV2) {
            IQRCodeScanner iQRCodeScanner = ((ScanQRCodeActivityV2) aCallableS437S0100000_51.l0).h;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.stop();
                ((ScanQRCodeActivityV2) aCallableS437S0100000_51.l0).h.release();
                ((ScanQRCodeActivityV2) aCallableS437S0100000_51.l0).getClass();
                if (AvOutsideServiceImpl.LIZ().abTestService().abNewScanByAlgorithm()) {
                    ((ScanQRCodeActivityV2) aCallableS437S0100000_51.l0).h.stopPicScan();
                }
                ((ScanQRCodeActivityV2) aCallableS437S0100000_51.l0).h.setScanListener(null);
                ScanQRCodeActivityV2 scanQRCodeActivityV22 = (ScanQRCodeActivityV2) aCallableS437S0100000_51.l0;
                scanQRCodeActivityV22.h.removeCloseCameraVerification(scanQRCodeActivityV22.g);
                ((ScanQRCodeActivityV2) aCallableS437S0100000_51.l0).h = null;
            }
        }
        return null;
    }

    public static final Object call$16(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        HashMap map;
        int iIntValue;
        C1GPT c1gpt = ((WeChatTaskRulesManager) aCallableS437S0100000_51.l0).LJFF;
        c1gpt.LIZ++;
        if (!c1gpt.LIZLLL) {
            c1gpt.LIZLLL = true;
            c1gpt.LIZIZ++;
            c1gpt.LIZJ = C1114080ezL.LIZIZ();
        }
        Keva kevaLIZ = C19921012qD.LIZ();
        try {
            map = (HashMap) GsonUtil.getGson().fromJson(kevaLIZ.getString("invalid_show_times_wechat_map", null), new TypeToken<HashMap<Long, Integer>>() { // from class: X.0888
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wec.wec1", "inc2inv4sho10tima", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "null";
            }
            C779860Ubl.LIZIZ("WeChatFrequencyRepo", message);
        }
        if (map == null) {
            map = new HashMap();
        }
        long jLIZIZ = C1114080ezL.LIZIZ();
        Long lValueOf = Long.valueOf(jLIZIZ);
        Integer num = (Integer) map.get(Long.valueOf(jLIZIZ));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(lValueOf, Integer.valueOf(iIntValue + 1));
        int i = C19921012qD.LIZ().getInt("invalid_show_times_wechat_number", 0) + 1;
        kevaLIZ.storeInt("invalid_show_times_wechat_number", i);
        C779860Ubl.LIZJ("WeChatFrequencyRepo", "increaseInvalidShowedTimeMap, dayCount=" + map.get(Long.valueOf(jLIZIZ)) + " number:" + i);
        try {
            String json = GsonUtil.getGson().toJson(map);
            if (json != null) {
                kevaLIZ.storeString("invalid_show_times_wechat_map", json);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wec.wec1", "inc2inv4sho10tima", "java/lang/Throwable", ProfileManager.VERSION);
            C779860Ubl.LIZJ("WeChatFrequencyRepo", "increaseInvalidShowedTimeMap error" + th2.getMessage());
        }
        C19921012qD.LIZ().storeLong("invalid_show_time", C1114080ezL.LIZ());
        C779860Ubl.LIZJ("WechatGoldExitRules", "aidInvalidShowIncrease");
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        Integer numLIZLLL;
        int iIntValue;
        int iIntValue2;
        Integer numLJFF;
        WeChatTaskRulesManager weChatTaskRulesManager = (WeChatTaskRulesManager) aCallableS437S0100000_51.l0;
        C1GPT c1gpt = weChatTaskRulesManager.LJFF;
        C1GPW c1gpw = weChatTaskRulesManager.LJ;
        c1gpt.getClass();
        if (c1gpw != null && (numLIZLLL = c1gpw.LIZLLL()) != null && (iIntValue = numLIZLLL.intValue()) > 0 && c1gpt.LIZ >= iIntValue) {
            if (c1gpt.LIZJ != C1114080ezL.LIZIZ()) {
                C779860Ubl.LIZJ("WechatGoldExitRules", "newAidBind not exit because times out not today");
            } else {
                C21631219eN c21631219eN = C21631219eN.LIZIZ;
                QLiveData<C21630519eG> qLiveDataTaskLiveDate = c21631219eN.taskLiveDate();
                if (c1gpw != null && (numLJFF = c1gpw.LJFF()) != null) {
                    iIntValue2 = numLJFF.intValue();
                } else {
                    iIntValue2 = -1;
                }
                qLiveDataTaskLiveDate.postValue(new C21630519eG("", iIntValue2, 3));
                c21631219eN.logRemindForTest("任务退场");
                long jCurrentTimeMillis = System.currentTimeMillis();
                TaskNativeRequest taskNativeRequest = C1280290jJQ.LIZ;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("exit_reason", "guide_exist_limit");
                C1280290jJQ.LIZ.feedFissionIncentiveExit(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS9S1000100_25("/aweme/ug/lite/luckyapi/v1/awemelite/feed_fission/incentive_exit/", jCurrentTimeMillis, 3), 52), new AConsumerS138S0100000_51((Function1) new ALambdaS2S1000100_4("/aweme/ug/lite/luckyapi/v1/awemelite/feed_fission/incentive_exit/", jCurrentTimeMillis, 2), 52));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS437S0100000_51 aCallableS437S0100000_51) {
        HashMap map;
        int iIntValue;
        C1GPS c1gps = ((C1GPP) aCallableS437S0100000_51.l0).LJII;
        c1gps.LIZ++;
        if (!c1gps.LIZLLL) {
            c1gps.LIZLLL = true;
            c1gps.LIZIZ++;
            c1gps.LIZJ = C1114080ezL.LIZIZ();
        }
        Keva kevaLIZ = C08CF.LIZ();
        try {
            map = (HashMap) GsonUtil.getGson().fromJson(kevaLIZ.getString("invalid_show_times_social_map", null), new TypeToken<HashMap<Long, Integer>>() { // from class: X.088G
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.rep3.soc3", "inc2inv4sho10tima", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "null";
            }
            C779860Ubl.LIZIZ("SocialGoldFrequencyRepo", message);
        }
        if (map == null) {
            map = new HashMap();
        }
        long jLIZIZ = C1114080ezL.LIZIZ();
        Long lValueOf = Long.valueOf(jLIZIZ);
        Integer num = (Integer) map.get(Long.valueOf(jLIZIZ));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(lValueOf, Integer.valueOf(iIntValue + 1));
        int i = C08CF.LIZ().getInt("invalid_show_times_social_number", 0) + 1;
        kevaLIZ.storeInt("invalid_show_times_social_number", i);
        C779860Ubl.LIZJ("SocialGoldFrequencyRepo", "increaseInvalidShowedTimeMap, dayCount=" + map.get(Long.valueOf(jLIZIZ)) + " number:" + i);
        try {
            String json = GsonUtil.getGson().toJson(map);
            if (json != null) {
                kevaLIZ.storeString("invalid_show_times_social_map", json);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.inc1.soc2.rep3.soc3", "inc2inv4sho10tima", "java/lang/Throwable", ProfileManager.VERSION);
            C779860Ubl.LIZJ("SocialGoldFrequencyRepo", "increaseInvalidShowedTimeMap error" + th2.getMessage());
        }
        C779860Ubl.LIZJ("SocialGoldExitRules", "aidInvalidShowIncrease");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa A[PHI: r2
      0x00fa: PHI (r2v1 int) = (r2v0 int), (r2v6 int), (r2v6 int) binds: [B:43:0x00f6, B:10:0x0022, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$19(Y.ACallableS437S0100000_51 r9) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS437S0100000_51.call$19(Y.ACallableS437S0100000_51):java.lang.Object");
    }

    public ACallableS437S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS437S0100000_51(ScanQRCodeActivityV2 scanQRCodeActivityV2, int i) {
        this.$t = i;
        if (9 - i != 0) {
            this.l0 = scanQRCodeActivityV2;
        } else {
            this.l0 = scanQRCodeActivityV2;
        }
    }

    public ACallableS437S0100000_51(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
