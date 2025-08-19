package com.bytedance.android.gamecp.business;

import X.AbstractC19782212Lh;
import X.C11SZ;
import X.C12CK;
import X.C1884340z1h;
import X.C407120Fr1;
import X.C407990FsQ;
import X.C646030PFm;
import X.InterfaceC19541111Qo;
import X.InterfaceC19599411fR;
import Y.AConsumerS126S0100000_39;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.download.ai.SimplePromoteData;
import com.bytedance.android.gamecp.business.enterroom.AnchorFloatBallTask;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS52S0001000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public final class GamePromoteManager {
    public static Lambda LIZ;
    public static Disposable LIZLLL;
    public static Disposable LJ;
    public static boolean LJFF;
    public static final Map<Long, InterfaceC19599411fR> LIZIZ = new LinkedHashMap();
    public static final IGameCPService LIZJ = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(14));

    public static void LIZIZ(int i) {
        if (1 == i) {
            if (LJFF) {
                return;
            }
            LJFF = true;
            if (!C11SZ.LIZ.getValue().LIZLLL()) {
                GameCPLogger.LIZJ("GamePromoteManager", "checkInstallFailPushTips  冷启动安装提示检查开关未打开");
                return;
            }
        } else if (!C1884340z1h.LIZ.getValue().LIZLLL()) {
            GameCPLogger.LIZJ("GamePromoteManager", "checkInstallFailPushTips  AI PUSH 场景安装提示检查开关未打开");
            return;
        }
        Observable.timer(C11SZ.LIZ.getValue().LJI(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS52S0001000_39(i, 0), 4));
    }

    public static void LIZLLL(InterfaceC19541111Qo interfaceC19541111Qo) {
        String ownerUserId;
        Observable<AbstractC19782212Lh<SimplePromoteData>> observableObserveOn;
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        Disposable disposableSubscribe = null;
        if (roomLIZJ != null) {
            ownerUserId = roomLIZJ.getOwnerUserId();
        } else {
            ownerUserId = null;
        }
        Observable<AbstractC19782212Lh<SimplePromoteData>> simpleAnchorPromoteList = gamePromoteApi.getSimpleAnchorPromoteList(String.valueOf(ownerUserId));
        if (simpleAnchorPromoteList != null && (observableObserveOn = simpleAnchorPromoteList.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(interfaceC19541111Qo, (InterfaceC19541111Qo<String>) 5), 4), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(3), 4));
        }
        LJ = disposableSubscribe;
    }

    public static void LIZJ(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executeContinue result=");
            sb.append(str);
            sb.append(" ,roomID=");
            sb.append(j);
            GameCPLogger.LIZJ("GamePromoteManager", StringBuilderCache.release(sb));
            Map<Long, InterfaceC19599411fR> map = LIZIZ;
            Long lValueOf = Long.valueOf(j);
            AnchorFloatBallTask anchorFloatBallTask = new AnchorFloatBallTask();
            anchorFloatBallTask.LIZIZ();
            map.put(lValueOf, anchorFloatBallTask);
        }
    }

    public static void LIZ(String str, String str2, String str3, long j, long j2, String str4) {
        Observable<AbstractC19782212Lh<Object>> observableObserveOn;
        IGameCpCloudGameService iGameCpCloudGameService;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        if (C407120Fr1.LIZ.getValue().booleanValue() && C407990FsQ.LIZ.getValue().contains(str) && (iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class)) != null && iGameCpCloudGameService.hasLogin()) {
            intRef.element = 2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push请求，pushType:");
        sb.append(intRef.element);
        String strRelease = StringBuilderCache.release(sb);
        if (HostProxy.getHostService().getHostContext().isLocalTest()) {
            GameCPLogger.LIZJ("push", strRelease);
        }
        Observable<AbstractC19782212Lh<Object>> observableReportInstallFailStatus = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).reportInstallFailStatus(str, j, str2, str3, j2, intRef.element, str4);
        if (observableReportInstallFailStatus != null && (observableObserveOn = observableReportInstallFailStatus.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(74), 4), new AConsumerS126S0100000_39((Function1) new ALambdaS904S0100000_20(intRef, 6), 4));
        }
    }
}
