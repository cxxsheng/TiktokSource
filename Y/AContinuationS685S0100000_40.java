package Y;

import X.C03W1;
import X.C0XYW;
import X.C19894512lw;
import X.C19923512qc;
import X.C19948512ue;
import X.C19961712wm;
import X.C199926134f;
import X.C20135513ji;
import X.C20234413zf;
import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.live.LiveStatusInfo;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AContinuationS685S0100000_40 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            case 21:
                return then$21(this, task);
            default:
                return null;
        }
    }

    public AContinuationS685S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        ((C20234413zf) aContinuationS685S0100000_40.l0).dW(true);
        return null;
    }

    public static final Object then$12(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        ((h0) aContinuationS685S0100000_40.l0).g.setValue(task.getResult());
        return null;
    }

    public static final Object then$13(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        ((h0) aContinuationS685S0100000_40.l0).h.setValue(task.getResult());
        return null;
    }

    public static final Object then$14(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        ((ICommandService) aContinuationS685S0100000_40.l0).LJIJJ();
        return null;
    }

    public static final Object then$15(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        BaseDownloader.setGlobalThrottleSpeed(((C20135513ji) aContinuationS685S0100000_40.l0).LIZ, 0, 4);
        return null;
    }

    public static final Object then$16(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        BaseDownloader.setGlobalThrottleSpeed(((C20135513ji) aContinuationS685S0100000_40.l0).LIZ, 0, 4);
        return null;
    }

    public static final Object then$17(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        ((C20135513ji) aContinuationS685S0100000_40.l0).LIZIZ.compareAndSet(true, false);
        return null;
    }

    public static final Object then$18(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        ((C20135513ji) aContinuationS685S0100000_40.l0).LIZJ();
        return null;
    }

    public AContinuationS685S0100000_40(C19894512lw c19894512lw, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = c19894512lw;
        } else {
            this.l0 = c19894512lw;
        }
    }

    public static final Object then$10(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Intrinsics.checkNotNull(task);
        return MicroAppApi.getLandingPageMiniAppList(0, 0, 15, 1001, ((h0) aContinuationS685S0100000_40.l0).i, 2);
    }

    public static final Object then$4(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Intrinsics.checkNotNull(task);
        return MicroAppApi.getLandingPageMiniAppList(0, 15, 1002, ((MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0).F);
    }

    public static final Object then$6(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Intrinsics.checkNotNull(task);
        return MicroAppApi.getLandingPageMiniAppList(0, 15, 1001, ((MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0).F);
    }

    public static final Object then$8(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Intrinsics.checkNotNull(task);
        return MicroAppApi.getLandingPageMiniAppList(0, 0, 15, 1002, ((h0) aContinuationS685S0100000_40.l0).i, 2);
    }

    public static final Object then$0(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        C19894512lw c19894512lw = (C19894512lw) aContinuationS685S0100000_40.l0;
        Network network = Network.LIZ;
        Network.LIZJ(c19894512lw.LIZLLL().get(0).intValue(), c19894512lw.LIZLLL().get(1).intValue(), c19894512lw.LIZLLL().get(2).intValue());
        return null;
    }

    public static final Object then$11(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse;
        if (task != null && (landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) task.getResult()) != null) {
            h0 h0Var = (h0) aContinuationS685S0100000_40.l0;
            List<LandingPageMiniAppInfo> landingPageMiniAppListData = landingPageMiniAppListResponse.getLandingPageMiniAppListData();
            if (landingPageMiniAppListResponse.status_code == 0 && landingPageMiniAppListData != null) {
                h0Var.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(landingPageMiniAppListData);
                h0Var.a.setValue(arrayList);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$19(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        MLCommonService.Companion.getClass();
        IMLCommonService iMLCommonService = C03W1.LIZ;
        C19948512ue c19948512ue = new C19948512ue();
        ((C19961712wm) aContinuationS685S0100000_40.l0).getClass();
        c19948512ue.LJIIJJI(Integer.valueOf(C19961712wm.LJIIJ), "exitType");
        iMLCommonService.onNotifyCommonEvent("app_restart", c19948512ue);
        C199926134f.LJIIJJI("exitType", 0);
        return Unit.INSTANCE;
    }

    public static final Object then$20(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Intrinsics.checkNotNull(task);
        if (AccountProxyService.userService().isLogin()) {
            ((C0XYW) aContinuationS685S0100000_40.l0).getClass();
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.miniapp_impl.sidebar.MiniAppSideBarEntryComponent$getDyeTag$provider$1
                public final /* synthetic */ boolean LIZ = true;

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !this.LIZ ? 1 : 0;
                }
            }).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            return MicroAppApi.getSideBarCaption((String) second);
        }
        return null;
    }

    public static final Object then$9(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse;
        if (task != null && (landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) task.getResult()) != null) {
            h0 h0Var = (h0) aContinuationS685S0100000_40.l0;
            List<LandingPageMiniAppInfo> landingPageMiniAppListData = landingPageMiniAppListResponse.getLandingPageMiniAppListData();
            if (landingPageMiniAppListResponse.status_code == 0 && landingPageMiniAppListData != null) {
                h0Var.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(landingPageMiniAppListData);
                h0Var.b.setValue(arrayList);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$2(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        AvatarImageWithLive avatarImageWithLive = (AvatarImageWithLive) aContinuationS685S0100000_40.l0;
        avatarImageWithLive.getClass();
        LiveStatusInfo liveStatusInfo = (LiveStatusInfo) task.getResult();
        if (liveStatusInfo != null && liveStatusInfo.getLiveNotifyLight() != null && liveStatusInfo.getLiveNotifyLight().get(2) != null && !CollectionUtils.isEmpty(liveStatusInfo.getLiveNotifyLight().get(2).urlList)) {
            FrescoHelper.bindImage((RemoteImageView) avatarImageWithLive.c, liveStatusInfo.getLiveNotifyLight().get(2).urlList.get(0));
            return null;
        }
        return null;
    }

    public static final Object then$21(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Network network = Network.LIZ;
        List<Integer> listLIZJ = ((C19894512lw) aContinuationS685S0100000_40.l0).LIZJ();
        Intrinsics.checkNotNull(listLIZJ);
        int iIntValue = listLIZJ.get(0).intValue();
        List<Integer> listLIZJ2 = ((C19894512lw) aContinuationS685S0100000_40.l0).LIZJ();
        Intrinsics.checkNotNull(listLIZJ2);
        int iIntValue2 = listLIZJ2.get(1).intValue();
        List<Integer> listLIZJ3 = ((C19894512lw) aContinuationS685S0100000_40.l0).LIZJ();
        Intrinsics.checkNotNull(listLIZJ3);
        Network.LIZJ(iIntValue, iIntValue2, listLIZJ3.get(2).intValue());
        return null;
    }

    public static final Object then$3(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        Intrinsics.checkNotNull(task);
        List<String> list = (List) aContinuationS685S0100000_40.l0;
        if (list != null) {
            for (final String str : list) {
                SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Pre load package business = ");
                sb.append(str);
                smartClientLog.i("BusinessTasks", StringBuilderCache.release(sb));
                PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).queryPackage(str, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.main.smartclient.SmartClientBusinessTasks$onSetupPre$1$1$1
                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                    public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                        SmartClientLog smartClientLog2 = SmartClientLog.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Pre load package onResult business = ");
                        sb2.append(str);
                        sb2.append(" success = ");
                        sb2.append(z);
                        sb2.append(" error = ");
                        sb2.append(pTYError);
                        smartClientLog2.i("BusinessTasks", StringBuilderCache.release(sb2));
                    }
                });
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$5(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse;
        C19923512qc c19923512qc;
        if (((MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0).isViewValid()) {
            if (((MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0).w) {
                BdpLogger.i("MiniApp_ProfileBaseActivity", "delayUpdateCollectedData, item is dragging,give up refresh data");
                return null;
            }
            if (task == null || (landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) task.getResult()) == null) {
                return null;
            }
            MiniAppLandingPageActivity miniAppLandingPageActivity = (MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0;
            List<LandingPageMiniAppInfo> landingPageMiniAppListData = landingPageMiniAppListResponse.getLandingPageMiniAppListData();
            if (landingPageMiniAppListResponse.status_code != 0 || landingPageMiniAppListData == null || (c19923512qc = miniAppLandingPageActivity.s) == null) {
                return null;
            }
            c19923512qc.LJ(landingPageMiniAppListData);
            return null;
        }
        return null;
    }

    public static final Object then$7(AContinuationS685S0100000_40 aContinuationS685S0100000_40, Task task) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse;
        C19923512qc c19923512qc;
        if (((MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0).isViewValid()) {
            if (((MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0).w) {
                BdpLogger.i("MiniApp_ProfileBaseActivity", "delayUpdateRecentUsedData, item is dragging,give up refresh data");
                return null;
            }
            if (task == null || (landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) task.getResult()) == null) {
                return null;
            }
            MiniAppLandingPageActivity miniAppLandingPageActivity = (MiniAppLandingPageActivity) aContinuationS685S0100000_40.l0;
            List<LandingPageMiniAppInfo> landingPageMiniAppListData = landingPageMiniAppListResponse.getLandingPageMiniAppListData();
            if (landingPageMiniAppListResponse.status_code != 0 || landingPageMiniAppListData == null || (c19923512qc = miniAppLandingPageActivity.s) == null) {
                return null;
            }
            c19923512qc.LJI(landingPageMiniAppListData);
            return null;
        }
        return null;
    }
}
