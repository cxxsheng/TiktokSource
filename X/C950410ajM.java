package X;

import androidx.core.app.NotificationManagerCompat;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dislike.NotificationSettingBottomDialog;
import com.bytedance.android.livesdk.jsbridge.methods.OpenLiveNotificationPanelResultModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ajM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950410ajM extends AbstractC950450ajQ<C950460ajR, OpenLiveNotificationPanelResultModel> implements InterfaceC1407340mcL {
    public static boolean b;
    public final LinkedList<Pair<C950460ajR, CallContext>> a = new LinkedList<>();

    @Override // X.InterfaceC1407340mcL
    public final void LE(Boolean bool) {
        b = false;
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.unRegisterUgDialog(this);
        }
        if (!this.a.isEmpty() && bool != null && bool.booleanValue()) {
            while (!this.a.isEmpty()) {
                final Pair<C950460ajR, CallContext> pairPop = this.a.pop();
                ThreadUtils.LIZ().postDelayed(new Runnable() { // from class: X.0ajN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIIIZZ(pairPop.getFirst(), pairPop.getSecond());
                    }
                }, 1000L);
            }
        }
    }

    public final void LJIIIZ(String str, String str2) {
        MiddlewareLiveLogger.inst().sendLog("live_start_notice", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_author_name", str2), TuplesKt.to("event_author_id", str), TuplesKt.to("enter_from_merge", "others_homepage")), new Object[0]);
    }

    public final void LJIIIIZZ(C950460ajR params, final CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Number numberLIZ = params.LIZ();
        if (numberLIZ == null) {
            numberLIZ = 0L;
        }
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null) {
            ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
            if (iLiveService != null) {
                iLiveService.notificationSettingModify(context.getContext(), strLIZIZ, C944180aZJ.LIZ(numberLIZ.longValue()), "others_homepage", new InterfaceC944200aZL() { // from class: X.0ajO
                    @Override // X.InterfaceC944200aZL
                    public final void onFailure() {
                    }

                    @Override // X.InterfaceC944200aZL
                    public final void onSuccess(String anchorId, long j) {
                        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("status", j);
                            context.sendJsEvent("H5_setLiveNotificationStatus", jSONObject);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.OpenLiveNotificationPanelMethod$handleSubscribeClick$1$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }, !C946840adb.LIZ());
            }
            OpenLiveNotificationPanelResultModel openLiveNotificationPanelResultModel = new OpenLiveNotificationPanelResultModel();
            openLiveNotificationPanelResultModel.LIZ(OpenLiveNotificationPanelResultModel.Code.Success);
            finishWithResult(openLiveNotificationPanelResultModel);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        Long lValueOf;
        String strLIZJ;
        C950460ajR params = (C950460ajR) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (C946840adb.LIZ >= 2) {
                Object objLIZ = params.LIZ();
                if (objLIZ == null) {
                    objLIZ = 0L;
                }
                if (!NotificationManagerCompat.from(context.getContext()).areNotificationsEnabled() && C946840adb.LIZ() && (Intrinsics.areEqual(objLIZ, (Object) 3) || Intrinsics.areEqual(objLIZ, (Object) 2))) {
                    if (!b) {
                        b = true;
                        String strLIZIZ = params.LIZIZ();
                        if (strLIZIZ != null && (strLIZJ = params.LIZJ()) != null) {
                            IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
                            if (iMiddlewareLiveService != null) {
                                iMiddlewareLiveService.registerUgDialog(this);
                            }
                            LJIIIZ(strLIZIZ, strLIZJ);
                        }
                        this.a.add(new Pair<>(params, context));
                        return;
                    }
                    return;
                }
                LJIIIIZZ(params, context);
                return;
            }
            C1407910mdG c1407910mdG = new C1407910mdG();
            c1407910mdG.LIZIZ = params.LIZIZ();
            c1407910mdG.LIZ = "others_homepage";
            if (params.LIZ() != null) {
                lValueOf = Long.valueOf(r0.intValue());
            } else {
                lValueOf = null;
            }
            c1407910mdG.LIZJ = lValueOf;
            NotificationSettingBottomDialog notificationSettingBottomDialogLIZ = c1407910mdG.LIZ();
            notificationSettingBottomDialogLIZ.setCallBack(new InterfaceC1438060nPt() { // from class: X.0ajP
                @Override // X.InterfaceC1438060nPt
                public final void onFailure() {
                }

                @Override // X.InterfaceC1438060nPt
                public final void onSuccess(String anchorId, long j) {
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("status", j);
                        context.sendJsEvent("H5_setLiveNotificationStatus", jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.OpenLiveNotificationPanelMethod$invoke$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            C1408020mdR.LJ(context.getContext(), notificationSettingBottomDialogLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.ope169", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            OpenLiveNotificationPanelResultModel openLiveNotificationPanelResultModel = new OpenLiveNotificationPanelResultModel();
            openLiveNotificationPanelResultModel.LIZ(OpenLiveNotificationPanelResultModel.Code.Failed);
            finishWithResult(openLiveNotificationPanelResultModel);
        }
    }
}
