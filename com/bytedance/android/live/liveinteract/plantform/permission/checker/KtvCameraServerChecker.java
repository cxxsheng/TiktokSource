package com.bytedance.android.live.liveinteract.plantform.permission.checker;

import X.C07TI;
import X.C0CJZ;
import X.C1295704vQ;
import X.C1417100ms5;
import X.C1634230sWI;
import X.C274780Aj3;
import X.InterfaceC1034210cuW;
import X.InterfaceC1419000mv9;
import X.InterfaceC1419010mvA;
import X.InterfaceC315710CJa;
import X.InterfaceC315720CJb;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareLiveSDKService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvCameraServerChecker implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final C0CJZ LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;
    public boolean LIZLLL;

    public final void LJ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0CJZ c0cjz = this.LIZ;
        InteractLinkFullLinkMonitor.LJJLIIIJLLLLLLLZ(c0cjz.LIZJ, c0cjz.LJ);
        LinkCameraApi linkCameraApi = (LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class);
        long id = this.LIZ.LIZLLL.getId();
        C0CJZ c0cjz2 = this.LIZ;
        String str = c0cjz2.LJ;
        ((InterfaceC1419010mvA) linkCameraApi.updateLinkTypeApply(id, str, str, c0cjz2.LIZJ, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(this.LIZ.LIZ)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 48), 134), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 49), 134));
    }

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void onResult(LinkCheckResult linkCheckResult) {
        C0CJZ c0cjz = this.LIZ;
        if (c0cjz.LJFF) {
            if (!this.LIZLLL) {
                this.LIZLLL = true;
                IRoom iRoom = c0cjz.LIZLLL;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((InterfaceC1419010mvA) ((LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class)).updateLinkTypeReply(iRoom.getId(), iRoom.getAnchorId(), iRoom.getOwnerUserIdString(), 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(this.LIZ.LIZ)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(this, 1, jCurrentTimeMillis, 7), 134), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(this, 1, jCurrentTimeMillis, 8), 134));
                return;
            }
            return;
        }
        LJ();
    }

    public final void LIZJ(ApiServerException apiServerException) {
        C1417100ms5 c1417100ms5;
        int errorCode = apiServerException.getErrorCode();
        if (errorCode != 20048) {
            if (errorCode != 20089) {
                if (errorCode != 30010) {
                    if (errorCode != 31002) {
                        if (errorCode != 31009) {
                            if (errorCode != 31011) {
                                if (errorCode != 4002168) {
                                    ExceptionUtils.handleException(this.LIZ.LIZ, apiServerException);
                                    return;
                                } else {
                                    C07TI.LIZ(C1295704vQ.LIZ(this.LIZ.LIZ), 4002168, new InterfaceC1034210cuW() { // from class: X.0CJe
                                        @Override // X.InterfaceC1034210cuW
                                        public final void LIZ(boolean z) {
                                            if (z) {
                                                ToastUtil.centerToast(R.string.__res_0x7f119b07);
                                                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                                                C274780Aj3 c274780Aj3 = new C274780Aj3();
                                                c274780Aj3.LJ = "guest_connection";
                                                middlewareLiveLoggerInst.sendLog("livesdk_guest_connection_phone_bind_success", IRoom.class, c274780Aj3);
                                                this.LIZ.LJ();
                                            }
                                        }
                                    });
                                    return;
                                }
                            }
                            ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLatestBanRecord(13L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(this.LIZ.LIZ)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 298), 134), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(88), 134));
                            return;
                        }
                        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.LIZ.LIZ);
                        if (fragmentActivityLIZIZ == null) {
                            return;
                        }
                        Single<Boolean> singleObserveOn = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).ensureVcdAuthorized(fragmentActivityLIZIZ, VcdAuthorizationSource.LINK_IN_ROOM).observeOn(AndroidSchedulers.mainThread());
                        final AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(89);
                        ((InterfaceC1419000mv9) singleObserveOn.filter(new Predicate(aFLambdaS358S0000000_6) { // from class: X.0CJf
                            public final /* synthetic */ Function1 a;

                            {
                                Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_6, "function");
                                this.a = aFLambdaS358S0000000_6;
                            }

                            @Override // io.reactivex.functions.Predicate
                            public final /* synthetic */ boolean test(Object obj) {
                                return ((Boolean) this.a.invoke(obj)).booleanValue();
                            }
                        }).LJFF(C1634230sWI.LJ(C1295704vQ.LIZIZ(this.LIZ.LIZ)))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 299), 134));
                        return;
                    }
                    ExceptionUtils.handleException(this.LIZ.LIZ, apiServerException);
                    return;
                }
                HashMap map = new HashMap();
                map.put("verify_type", "realname");
                MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_show", map, IRoom.class, C274780Aj3.class);
                try {
                    c1417100ms5 = (C1417100ms5) GsonHelper.get().fromJson(apiServerException.getExtra(), C1417100ms5.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.per.che.ktv32", "orea1naer", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("KtvServerCameraChecker", e);
                    c1417100ms5 = null;
                }
                Activity activityLIZ = C1295704vQ.LIZ(this.LIZ.LIZ);
                Bundle bundle = new Bundle();
                bundle.putBoolean("use_new_cert_api", true);
                bundle.putString("enter_from", "voice_singroom");
                ((IMiddlewareLiveSDKService) ServiceManager.LJIIJ(IMiddlewareLiveSDKService.class)).handleRealNameConflict(activityLIZ, 111, c1417100ms5, bundle, null, null);
                return;
            }
            C07TI.LIZ(C1295704vQ.LIZ(this.LIZ.LIZ), 20089, new InterfaceC1034210cuW() { // from class: X.0CJe
                @Override // X.InterfaceC1034210cuW
                public final void LIZ(boolean z) {
                    if (z) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b07);
                        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                        C274780Aj3 c274780Aj3 = new C274780Aj3();
                        c274780Aj3.LJ = "guest_connection";
                        middlewareLiveLoggerInst.sendLog("livesdk_guest_connection_phone_bind_success", IRoom.class, c274780Aj3);
                        this.LIZ.LJ();
                    }
                }
            });
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("verify_type", "underage");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_show", map2, IRoom.class, C274780Aj3.class);
        LiveDialog.Builder builder = new LiveDialog.Builder(this.LIZ.LIZ, 0);
        builder.LIZ.LJIIJ = true;
        builder.LJI(R.string.__res_0x7f119ce1);
        builder.LIZIZ(0, R.string.__res_0x7f119d62, new DialogInterface.OnClickListener() { // from class: X.07af
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HashMap map3 = new HashMap();
                map3.put("verify_type", "underage");
                MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_click", map3, IRoom.class, C274780Aj3.class);
                dialogInterface.dismiss();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
    }

    public KtvCameraServerChecker(C0CJZ createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
