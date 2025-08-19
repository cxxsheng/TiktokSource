package com.bytedance.android.live.network.impl.interceptor;

import X.C04Y8;
import X.C1139804Rd;
import X.C1415740mpt;
import X.C1430760nE7;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21233617wR;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C936910aNa;
import X.C945080aal;
import X.InterfaceC1302640jtT;
import X.InterfaceC1415590mpe;
import X.InterfaceC19783512Lu;
import X.InterfaceC307850BvI;
import X.InterfaceC307870BvK;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.impl.interceptor.DSLimitInterceptor;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DSLimitInterceptor implements InterfaceC307870BvK {
    public static RoomCenterDialog LIZJ;
    public static final DSLimitInterceptor LIZ = new DSLimitInterceptor();
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/webcast/gift/send.*");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(192));

    public static boolean LJIIIIZZ(final String str) {
        boolean z;
        final String strLJJIII;
        C2359291HGy.LIZLLL().sendLog("livesdk_sms_verification_popup_show", null, C274780Aj3.class, Room.class);
        RxBus.LIZJ().LIZ(new C1139804Rd(1));
        final Activity currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        final String bindPhoneNumber = C1606010rmm.LIZIZ.user().getBindPhoneNumber();
        if (bindPhoneNumber != null && bindPhoneNumber.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        HashMap map = new HashMap();
        map.put("info", String.valueOf(!z));
        map.put("type", "bindPhone");
        C936910aNa.LJII("ttlive_service_ds_limit", 0, map);
        if (bindPhoneNumber != null && bindPhoneNumber.length() != 0) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195a6);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119168);
        }
        ((Handler) LIZLLL.getValue()).post(new Runnable() { // from class: com.bytedance.android.live.network.impl.interceptor.DSLimitInterceptor$verifySMS$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJJIII2 = str;
                if (strLJJIII2 == null || strLJJIII2.length() <= 0 || strLJJIII2.equals(C1621630sBy.LJJIII(R.string.__res_0x7f11949d))) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1195a5);
                }
                DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
                C1456850nuC c1456850nuC = new C1456850nuC(currentActivity, 2);
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b35a);
                C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                c1456860nuD.LJFF = strLJJIII3;
                c1456860nuD.LJI = strLJJIII2;
                c1456860nuD.LJII = 17;
                c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11921e), new DialogInterface.OnClickListener() { // from class: X.0561
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        C2359291HGy.LIZLLL().sendLog("livesdk_sms_verification_popup_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", "cancel")), C274780Aj3.class, Room.class);
                        dialogInterface.dismiss();
                    }
                });
                String str2 = strLJJIII;
                final String str3 = bindPhoneNumber;
                final Activity activity = currentActivity;
                c1456850nuC.LJFF(str2, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.network.impl.interceptor.DSLimitInterceptor$verifySMS$1.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        C2359291HGy.LIZLLL().sendLog("livesdk_sms_verification_popup_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", "confirm")), C274780Aj3.class, Room.class);
                        String str4 = str3;
                        if (str4 != null && str4.length() != 0) {
                            Single<String> singleStartTwiceVerify = ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).startTwiceVerify(activity, "block-sms");
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            Intrinsics.checkNotNull(singleStartTwiceVerify.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(176), 289), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(32), 289)));
                        } else {
                            ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).startBindMobileFullFragment(activity, "live_detail", "live_detail", null);
                        }
                        dialogInterface.dismiss();
                    }
                });
                C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
                c1456860nuD2.LJIJI = false;
                c1456860nuD2.LJIJJ = false;
                DSLimitInterceptor.LIZJ = c1456850nuC.LJIIIZ();
            }
        });
        return true;
    }

    @Override // X.InterfaceC307870BvK
    public final void LIZ(String str, ExtraResponse response) throws ApiServerException {
        Intrinsics.checkNotNullParameter(response, "response");
        LJI(0, response.LIZJ, str);
    }

    public static void LIZLLL(Activity activity, C21233617wR c21233617wR) {
        C2359291HGy.LIZLLL().sendLog("livesdk_calm_period_popup_show", null, C274780Aj3.class, Room.class);
        C1456850nuC c1456850nuC = new C1456850nuC(activity, 1);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b35a);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJFF = strLJJIII;
        c1456860nuD.LJI = c21233617wR.LIZIZ;
        c1456860nuD.LJII = 17;
        c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f118da2), new DialogInterface.OnClickListener() { // from class: X.0564
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C2359291HGy.LIZLLL().sendLog("livesdk_calm_period_popup_click", null, C274780Aj3.class, Room.class);
                dialogInterface.dismiss();
            }
        });
        C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
        c1456860nuD2.LJIJI = false;
        c1456860nuD2.LJIJJ = false;
        LIZJ = c1456850nuC.LJIIIZ();
    }

    public static void LJ(Activity activity, C21233617wR c21233617wR) {
        C2359291HGy.LIZLLL().sendLog("livesdk_face_verification_popup_show", null, C274780Aj3.class, Room.class);
        C1456850nuC c1456850nuC = new C1456850nuC(activity, 2);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b35a);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJFF = strLJJIII;
        c1456860nuD.LJI = c21233617wR.LIZIZ;
        c1456860nuD.LJII = 17;
        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11921e), new DialogInterface.OnClickListener() { // from class: X.0560
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C2359291HGy.LIZLLL().sendLog("livesdk_face_verification_popup_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", "cancel")), C274780Aj3.class, Room.class);
                dialogInterface.dismiss();
            }
        });
        c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f1195a6), new ACListenerS535S0100000_6(activity, 65));
        C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
        c1456860nuD2.LJIJI = false;
        c1456860nuD2.LJIJJ = false;
        LIZJ = c1456850nuC.LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0mpv] */
    public static void LJII(final Activity activity, String str) {
        final ?? r4 = new InterfaceC1415590mpe() { // from class: X.0mpv
            public final /* synthetic */ InterfaceC1415590mpe LIZ = null;

            @Override // X.InterfaceC1415590mpe
            public final void LIZ(int i) {
                InterfaceC1415590mpe interfaceC1415590mpe = this.LIZ;
                if (interfaceC1415590mpe != null) {
                    interfaceC1415590mpe.LIZ(i);
                }
            }
        };
        if (activity instanceof InterfaceC307850BvI) {
            ((InterfaceC307850BvI) activity).setOnLiveActivityResultListener(new InterfaceC1302640jtT() { // from class: X.0mpp
                @Override // X.InterfaceC1302640jtT
                public final void onActivityResult(int i, int i2, Intent intent) {
                    ComponentCallbacks2 componentCallbacks2 = activity;
                    Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.ILiveActivityResultListener");
                    ((InterfaceC307850BvI) componentCallbacks2).setOnLiveActivityResultListener(null);
                    if (r4 != null) {
                        if (i2 == -1 && intent != null && intent.getIntExtra("key_verify_result", 0) == 2) {
                            r4.LIZ(2);
                        } else {
                            r4.LIZ(0);
                        }
                    }
                }
            });
        }
        if (LiveFlavorUtils.isDouyin) {
            try {
                Uri uriBuild = UriUtils.removeQueryParameter(Uri.parse(C1415740mpt.LIZ.getValue()), "enter_from").buildUpon().appendQueryParameter("request_page", "live_detail").appendQueryParameter("enter_from", str).appendQueryParameter("request_code", "101").build();
                if (uriBuild != null) {
                    C1606010rmm.LIZIZ.action().handleSchema(activity, uriBuild.toString(), new Bundle());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.int2.dsl4", "verwcal1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("DSLimitInterceptor", e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC307870BvK
    public final boolean LIZJ(int i, InterfaceC19783512Lu response, RequestError requestError) {
        String string;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof ExtraResponse) {
            string = ((ExtraResponse) response).LIZJ.toString();
        } else {
            string = null;
        }
        return LJFF(i, requestError, string);
    }

    public static boolean LJFF(final int i, final RequestError requestError, Object obj) {
        String str = null;
        switch (i) {
            case 4017006:
            case 4017013:
                C04Y8.LIZ(i, obj);
                if (requestError != null) {
                    requestError.setBlockNotice(true);
                }
                RoomCenterDialog roomCenterDialog = LIZJ;
                if (roomCenterDialog != null && roomCenterDialog.isShowing()) {
                    return true;
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_consume_interrupt_popup_show", null, C274780Aj3.class, Room.class);
                final Activity currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
                if (currentActivity == null) {
                    return false;
                }
                ((Handler) LIZLLL.getValue()).post(new Runnable() { // from class: X.0Bdl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLJJIII;
                        String str2;
                        if (i == 4017006) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195a3);
                        } else {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195a4);
                        }
                        RequestError requestError2 = requestError;
                        if (requestError2 != null && (str2 = requestError2.prompts) != null && str2.length() > 0 && !str2.equals(C1621630sBy.LJJIII(R.string.__res_0x7f11949d))) {
                            strLJJIII = str2;
                        }
                        DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
                        C1456850nuC c1456850nuC = new C1456850nuC(currentActivity, 1);
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b35a);
                        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                        c1456860nuD.LJFF = strLJJIII2;
                        c1456860nuD.LJI = strLJJIII;
                        c1456860nuD.LJII = 17;
                        c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f118da2), new DialogInterface.OnClickListener() { // from class: X.0565
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                C2359291HGy.LIZLLL().sendLog("livesdk_consume_interrupt_popup_click", null, C274780Aj3.class, Room.class);
                                dialogInterface.dismiss();
                            }
                        });
                        C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
                        c1456860nuD2.LJIJI = false;
                        c1456860nuD2.LJIJJ = false;
                        DSLimitInterceptor.LIZJ = c1456850nuC.LJIIIZ();
                    }
                });
                return true;
            case 4017007:
                if (requestError != null) {
                    requestError.setBlockNotice(true);
                }
                RoomCenterDialog roomCenterDialog2 = LIZJ;
                if (roomCenterDialog2 != null && roomCenterDialog2.isShowing()) {
                    return true;
                }
                if (requestError != null) {
                    str = requestError.prompts;
                }
                return LJIIIIZZ(str);
            case 4017016:
                C04Y8.LIZ(i, obj);
                if (requestError != null) {
                    requestError.setBlockNotice(true);
                }
                RoomCenterDialog roomCenterDialog3 = LIZJ;
                if (roomCenterDialog3 != null && roomCenterDialog3.isShowing()) {
                    return true;
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_name_verification_popup_show", null, C274780Aj3.class, Room.class);
                final Activity currentActivity2 = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
                if (currentActivity2 == null) {
                    return false;
                }
                ((Handler) LIZLLL.getValue()).post(new Runnable() { // from class: X.0Bdk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11967e);
                        DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
                        C1456850nuC c1456850nuC = new C1456850nuC(currentActivity2, 2);
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b35a);
                        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                        c1456860nuD.LJFF = strLJJIII2;
                        c1456860nuD.LJI = strLJJIII;
                        c1456860nuD.LJII = 17;
                        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11921e), new DialogInterface.OnClickListener() { // from class: X.05GN
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                C2359291HGy.LIZLLL().sendLog("livesdk_name_verification_popup_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", "cancel")), C274780Aj3.class, Room.class);
                                dialogInterface.dismiss();
                            }
                        });
                        c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f1195a6), new ACListenerS535S0100000_6(currentActivity2, 66));
                        C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
                        c1456860nuD2.LJIJI = false;
                        c1456860nuD2.LJIJJ = false;
                        DSLimitInterceptor.LIZJ = c1456850nuC.LJIIIZ();
                    }
                });
                return true;
            default:
                return false;
        }
    }

    public static void LJI(int i, Object obj, String str) throws ApiServerException {
        C21233617wR calmPeriod;
        String str2;
        final Activity currentActivity;
        if (i == 0) {
            try {
                Pattern pattern = LIZIZ;
                if (str == null) {
                    str = "";
                }
                if (pattern.matcher(str).matches() && (obj instanceof ISendGiftResult) && (calmPeriod = ((ISendGiftResult) obj).getCalmPeriod()) != null && (str2 = calmPeriod.LIZIZ) != null && str2.length() != 0) {
                    ApiServerException apiServerException = new ApiServerException(4017005);
                    apiServerException.setBlockNotice(true);
                    RoomCenterDialog roomCenterDialog = LIZJ;
                    if (roomCenterDialog != null && roomCenterDialog.isShowing()) {
                        throw apiServerException;
                    }
                    C04Y8.LIZ(i, obj);
                    final C21233617wR calmPeriod2 = ((ISendGiftResult) obj).getCalmPeriod();
                    if (calmPeriod2 == null || (currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity()) == null) {
                        return;
                    }
                    ((Handler) LIZLLL.getValue()).post(new Runnable() { // from class: X.0BvG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (new SSettingKey<Boolean>() { // from class: X.0BvH
                                {
                                    Boolean bool = Boolean.FALSE;
                                }
                            }.getValue().booleanValue()) {
                                C21233617wR c21233617wR = calmPeriod2;
                                int i2 = c21233617wR.LJ;
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
                                        DSLimitInterceptor.LIZLLL(currentActivity, c21233617wR);
                                        return;
                                    } else {
                                        DSLimitInterceptor dSLimitInterceptor2 = DSLimitInterceptor.LIZ;
                                        DSLimitInterceptor.LJIIIIZZ(c21233617wR.LIZIZ);
                                        return;
                                    }
                                }
                                DSLimitInterceptor dSLimitInterceptor3 = DSLimitInterceptor.LIZ;
                                DSLimitInterceptor.LJ(currentActivity, c21233617wR);
                                return;
                            }
                            C21233617wR c21233617wR2 = calmPeriod2;
                            if (c21233617wR2.LIZJ) {
                                DSLimitInterceptor dSLimitInterceptor4 = DSLimitInterceptor.LIZ;
                                DSLimitInterceptor.LJ(currentActivity, c21233617wR2);
                            } else {
                                DSLimitInterceptor dSLimitInterceptor5 = DSLimitInterceptor.LIZ;
                                DSLimitInterceptor.LIZLLL(currentActivity, c21233617wR2);
                            }
                        }
                    });
                    throw apiServerException;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.int2.dsl4", "hres1int", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pattern throws=");
                sb.append(e.getMessage());
                ALogger.e("DSLimitInterceptor", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC307870BvK
    public final boolean LIZIZ(String str, int i, C1430760nE7<?, ?> response, String str2, RequestError requestError) throws ApiServerException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (LJFF(i, requestError, response.data)) {
            return true;
        }
        LJI(i, response.data, str);
        return false;
    }
}
