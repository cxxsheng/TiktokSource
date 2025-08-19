package Y;

import X.AbstractC1861480yQp;
import X.C1351030l9W;
import X.C158U;
import X.C1866710yZG;
import X.C20437714rM;
import X.C20454514u4;
import X.C20456814uR;
import X.C20456914uS;
import X.C205087156s;
import X.C20517315Aa;
import X.C549160LYx;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.backflow.ShowCommandDialogParams;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.component.MPFMessageTabComponent;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelper;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LiveTabRecomCacheService;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeFilterOptimizeSettings;
import com.ss.android.ugc.aweme.notification.sidebar.preload.GeneralNoticeListPreloadHelper;
import com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder;
import com.ss.android.ugc.aweme.statistic.StatisticLoggerIniterKt;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ACallableS428S0100000_41 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$0(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        return ((Function0) aCallableS428S0100000_41.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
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
            default:
                return null;
        }
    }

    public static final Object call$11(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        return ((LiveOuterService) aCallableS428S0100000_41.l0).getLive();
    }

    public static final Object call$14(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        StatisticLoggerIniterKt.LIZIZ((Application) aCallableS428S0100000_41.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        ((MessageTabDotHelper) aCallableS428S0100000_41.l0).g.loadCountArrayFromSP();
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        ((MessageTabDotHelperNew) aCallableS428S0100000_41.l0).g.loadCountArrayFromSP();
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        return ((MessageTabDotHelperNew) aCallableS428S0100000_41.l0).g.getNoticeUnReadMap("MessageTabDotHelperNew#showNotificationCount");
    }

    public static final Object call$1(ACallableS428S0100000_41 aCallableS428S0100000_41) throws JSONException {
        RuntimeException runtimeException = (RuntimeException) aCallableS428S0100000_41.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_stack", Log.getStackTraceString(runtimeException));
        C20437714rM.LIZ.LJFF(jSONObject, "im_sdk_init_sp_before_client_init", 1.0f);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        Keva kevaLJI = ((LiveTabRecomCacheService) aCallableS428S0100000_41.l0).LJI();
        if (kevaLJI != null) {
            kevaLJI.storeLong(((LiveTabRecomCacheService) aCallableS428S0100000_41.l0).LIZJ, System.currentTimeMillis());
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$13(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        AbstractC1861480yQp abstractC1861480yQpLJ;
        if (((FansHolder) aCallableS428S0100000_41.l0).getLayoutPosition() == 0 && (abstractC1861480yQpLJ = IMProxy.get().getNoticeService().LJ("fans_session")) != null) {
            abstractC1861480yQpLJ.LJIIZILJ();
            return null;
        }
        return null;
    }

    public static final Object call$6(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        return Integer.valueOf(((MessageTabDotHelper) aCallableS428S0100000_41.l0).g.getNoticeUnReadCount("MessageTabDotHelper#showNotificationCount"));
    }

    public static final Object call$12(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        boolean zLJFF;
        try {
            zLJFF = ((C20454514u4) aCallableS428S0100000_41.l0).LJFF();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mes.w.pop1.DBErrorDialogV2Task$runAsyncTask$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LJI(th);
            zLJFF = false;
        }
        C549160LYx.LIZ((C20454514u4) aCallableS428S0100000_41.l0, zLJFF);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        ((C205087156s) aCallableS428S0100000_41.l0).getClass();
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null) {
            Lazy lazy = NoticeManager.LIZ;
            new Bundle().putInt("unread_count", NoticeManager.LJI(new int[]{11}));
            iIMInternalService.getNoticeService().LJIIIIZZ(1);
        }
        C205087156s.LIZJ();
        return null;
    }

    public static final Object call$9(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        Keva kevaLJI;
        Keva kevaLJI2 = ((LiveTabRecomCacheService) aCallableS428S0100000_41.l0).LJI();
        if (kevaLJI2 != null && !kevaLJI2.contains(((LiveTabRecomCacheService) aCallableS428S0100000_41.l0).LIZIZ) && (kevaLJI = ((LiveTabRecomCacheService) aCallableS428S0100000_41.l0).LJI()) != null) {
            kevaLJI.storeLong(((LiveTabRecomCacheService) aCallableS428S0100000_41.l0).LIZIZ, System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_dialog_in_current_share_user_page", ((ShowCommandDialogParams) aCallableS428S0100000_41.l0).isShowInCurrentShareUserPage());
        String code = ((ShowCommandDialogParams) aCallableS428S0100000_41.l0).getCode();
        String type = ((ShowCommandDialogParams) aCallableS428S0100000_41.l0).getType();
        new C1351030l9W(((ShowCommandDialogParams) aCallableS428S0100000_41.l0).getQrCodeType(), bundle, code, type, null, ((ShowCommandDialogParams) aCallableS428S0100000_41.l0).getReflowTime(), ((ShowCommandDialogParams) aCallableS428S0100000_41.l0).isGoToPageDirectly()).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        ((MPFMessageTabComponent) aCallableS428S0100000_41.l0).getClass();
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        NoticeCountService noticeCountServiceLIZIZ = NoticeCountServiceImpl.LIZIZ();
        int noticeUnReadCount = noticeCountServiceLIZIZ.getNoticeUnReadCount("MPFMessageTabComponent#logShowMessageNoticeReal");
        if (noticeUnReadCount > 0) {
            iIMServiceCreateIIMServicebyMonsterPlugin.getMobService().getClass();
            HashMap map = new HashMap();
            map.put("notice_type", "number_dot");
            map.put("show_cnt", String.valueOf(noticeUnReadCount));
            C1866710yZG.LJFF("show_message_notice", map);
            return null;
        }
        if (!noticeCountServiceLIZIZ.hasNewDotNotification()) {
            return null;
        }
        iIMServiceCreateIIMServicebyMonsterPlugin.getMobService().getClass();
        HashMap map2 = new HashMap();
        map2.put("notice_type", "yellow_dot");
        C1866710yZG.LJFF("show_message_notice", map2);
        return null;
    }

    public static final Object call$8(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        String str;
        int i = VibrateManager.LIZ;
        C20456914uS c20456914uS = (C20456914uS) aCallableS428S0100000_41.l0;
        int i2 = c20456914uS.LIZ;
        String str2 = "";
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 != 5) {
                    str = "";
                } else {
                    str = "other";
                }
            } else {
                str = "chat";
            }
        } else {
            str = "message";
        }
        Message message = c20456914uS.LIZIZ;
        if (message != null && C20456814uR.LIZIZ(message)) {
            str2 = "group";
        } else {
            Message message2 = c20456914uS.LIZIZ;
            if (message2 != null && C20456814uR.LIZJ(message2)) {
                str2 = "private";
            }
        }
        HashMap map = new HashMap();
        map.put("enter_from", str);
        map.put("chat_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_push_vibrate", map, "com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager", "com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager", "log", "(Lcom/ss/android/ugc/aweme/im/sdk/notification/vibrate/NotificationParams;)V", "0");
        IMLog.LIZ("msg vibrate ".concat(str));
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS428S0100000_41 aCallableS428S0100000_41) {
        int i;
        int i2;
        Lazy lazy = GeneralNoticeListPreloadHelper.LIZ;
        C20517315Aa c20517315Aa = (C20517315Aa) aCallableS428S0100000_41.l0;
        try {
            NoticeApi noticeApi = (NoticeApi) GeneralNoticeListPreloadHelper.LIZ.getValue();
            long j = c20517315Aa.LIZ;
            long j2 = c20517315Aa.LIZIZ;
            int i3 = c20517315Aa.LIZJ;
            int i4 = c20517315Aa.LIZLLL;
            Integer num = c20517315Aa.LJ;
            int i5 = c20517315Aa.LJFF;
            Integer num2 = c20517315Aa.LJI;
            Integer num3 = c20517315Aa.LJII;
            int i6 = c20517315Aa.LJIIIIZZ;
            String str = c20517315Aa.LJIIIZ;
            String str2 = c20517315Aa.LJIIJ;
            String str3 = c20517315Aa.LJIIJJI;
            int i7 = c20517315Aa.LJIIL;
            String str4 = c20517315Aa.LJIILIIL;
            int i8 = c20517315Aa.LJIILJJIL;
            String str5 = c20517315Aa.LJIILL;
            int i9 = c20517315Aa.LJIILLIIL;
            int i10 = c20517315Aa.LJIIZILJ;
            String str6 = c20517315Aa.LJIJ;
            int i11 = c20517315Aa.LJIJI;
            if (C158U.LIZ) {
                i = 1;
            } else {
                i = 0;
            }
            if (GeneralNoticeFilterOptimizeSettings.LIZ()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            return noticeApi.fetchNotice(j, j2, i3, i4, num, i5, num2, num3, i6, str, str2, str3, i7, str4, i8, str5, i9, i10, str6, i11, i, null, i2).get();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.si.pre1.gen28", "ggennotli", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public ACallableS428S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS428S0100000_41(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
