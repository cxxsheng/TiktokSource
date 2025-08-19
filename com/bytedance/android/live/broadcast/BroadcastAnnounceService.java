package com.bytedance.android.live.broadcast;

import X.AnonymousClass1892;
import X.AnonymousClass1896;
import X.C0B46;
import X.C0BZ0;
import X.C1414460mnp;
import X.C1461150o18;
import X.C1484690od6;
import X.C1637570sbg;
import X.C182W;
import X.C183P;
import X.C212772188h;
import X.C212773188i;
import X.C212777188m;
import X.C212778188n;
import X.C212779188o;
import X.C212780188p;
import X.C212782188r;
import X.C945080aal;
import Y.AConsumerS130S0100000_43;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService;
import com.bytedance.android.live.broadcast.dialog.AnnounceCreateSuccessDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceRepeatWeekChooseDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceSequenceTipDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceShowSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class BroadcastAnnounceService implements IBroadcastAnnounceService {
    public static volatile BroadcastAnnounceService singletonServiceImplInstanceOfSPI;

    public static BroadcastAnnounceService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BroadcastAnnounceService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BroadcastAnnounceService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public boolean enableAnnounceGroupOpt() {
        return C1414460mnp.LIZ();
    }

    public BroadcastAnnounceService() {
        ServiceManager.registerService(IBroadcastAnnounceService.class, this);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void fetchAnnouncement() {
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        boolean z = false;
        if (!(activityLIZLLL instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create AnnouncementSettingDialogOpt, invalid context: ");
            if (activityLIZLLL == null) {
                z = true;
            }
            sb.append(z);
            ALogger.e("ttlivesdk_AnnounceSettingOpt", StringBuilderCache.release(sb));
            return;
        }
        AnnouncementDataSource announcementDataSource = (AnnouncementDataSource) C183P.LIZJ((FragmentActivity) activityLIZLLL, AFLambdaS402S0000000_43.get$arr$(10)).LIZ(AnnouncementDataSource.class);
        Disposable disposable = announcementDataSource.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable announcementInfoListV2$default = AnnouncementApi.CC.getAnnouncementInfoListV2$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, 3, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        announcementDataSource.f = announcementInfoListV2$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(announcementDataSource, 8), 76));
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public Observable<Boolean> getAnnouncementObserver() {
        boolean z;
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (!(activityLIZLLL instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create AnnouncementSettingDialogOpt, invalid context: ");
            if (activityLIZLLL == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.e("ttlivesdk_AnnounceSettingOpt", StringBuilderCache.release(sb));
            return null;
        }
        return ((AnnouncementDataSource) C183P.LIZJ((FragmentActivity) activityLIZLLL, AFLambdaS402S0000000_43.get$arr$(11)).LIZ(AnnouncementDataSource.class)).h;
    }

    public static IBroadcastAnnounceService createIBroadcastAnnounceServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBroadcastAnnounceService.class, z);
        if (serviceFromMap != null) {
            return (IBroadcastAnnounceService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementCreateDialogOpt(OpenAnnounceSettingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceSettingDialog.Companion.getClass();
        C212782188r.LIZ(config);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementCreateSuccessDialog(AnonymousClass1896 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceCreateSuccessDialog.Companion.getClass();
        AnonymousClass1892.LIZ(config);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementDateChooseDialog(C212778188n config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceTimeSettingDialog.Companion.getClass();
        C212777188m.LIZ(config);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementMoreSettingDialog(C212780188p config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceShowSettingDialog.Companion.getClass();
        C212779188o.LIZ(config);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementRepeatWeekChooseDialog(C212773188i config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceRepeatWeekChooseDialog.Companion.getClass();
        C212772188h.LIZ(config);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementSequenceTipDialog(C0B46 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceSequenceTipDialog.Companion.getClass();
        C0BZ0.LIZ(config);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementUpdateDialogOpt(OpenAnnounceSettingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnnounceSettingDialog.Companion.getClass();
        C212782188r.LIZ(config);
    }

    public final C1484690od6 constructAnnounceShareInfo(AnnouncementInfo announcementInfo) {
        long j = announcementInfo.scheduledDate;
        Boolean isSingle = announcementInfo.isSingle;
        Intrinsics.checkNotNullExpressionValue(isSingle, "isSingle");
        boolean zBooleanValue = isSingle.booleanValue();
        C182W c182wGenerateDateInfo = announcementInfo.generateDateInfo(announcementInfo.scheduledTimeText);
        Intrinsics.checkNotNullExpressionValue(c182wGenerateDateInfo, "generateDateInfo(...)");
        Long announcementId = announcementInfo.announcementId;
        Intrinsics.checkNotNullExpressionValue(announcementId, "announcementId");
        long jLongValue = announcementId.longValue();
        String content = announcementInfo.content;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        return new C1484690od6(j, zBooleanValue, c182wGenerateDateInfo, jLongValue, content, announcementInfo.containRedPackage());
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public void openAnnouncementChooseDialogOpt(OpenAnnounceChooseConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.getContext();
        if (context != null && (context instanceof FragmentActivity)) {
            ((AnnouncementDataSource) C183P.LIZJ((FragmentActivity) context, AFLambdaS402S0000000_43.get$arr$(13)).LIZ(AnnouncementDataSource.class)).bl1(config);
            return;
        }
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL instanceof FragmentActivity) {
            ((AnnouncementDataSource) C183P.LIZJ((FragmentActivity) activityLIZLLL, AFLambdaS402S0000000_43.get$arr$(12)).LIZ(AnnouncementDataSource.class)).bl1(config);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, io.reactivex.disposables.Disposable] */
    @Override // com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService
    public Disposable openSharePanel(C1461150o18 config) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(config, "config");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            long j = Long.parseLong(config.LIZ);
            Observable announcementInfoListV2$default = AnnouncementApi.CC.getAnnouncementInfoListV2$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, 3, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            objectRef.element = announcementInfoListV2$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS39S0200100_30(j, (long) this, (BroadcastAnnounceService) objectRef2, (Ref.ObjectRef<Disposable>) 0), 67), new AConsumerS130S0100000_43((Function1) AFLambdaS369S0000000_15.get$arr$(1), 67));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.BroadcastAnnounceService", "openSharePanel", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openTimeSchedule error , appointmentid cast to long exception: ");
            sb.append(e.getMessage());
            ALogger.e("openTimeSchedule", StringBuilderCache.release(sb));
        }
        return Disposables.INSTANCE.fromAction(new ALambdaS526S0200000_1(objectRef, (Ref.ObjectRef<Disposable>) objectRef2, (Ref.ObjectRef<Disposable>) 4));
    }
}
