package com.bytedance.android.live.core.verify.interceptor;

import X.C1415510mpW;
import X.C1415560mpb;
import X.C1415710mpq;
import X.C1415740mpt;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C929680aBv;
import X.C929690aBw;
import X.InterfaceC1302640jtT;
import X.InterfaceC1407830md8;
import X.InterfaceC1408120mdb;
import X.InterfaceC1415590mpe;
import X.InterfaceC1416530mrA;
import X.InterfaceC307850BvI;
import Y.ACListenerS13S1201000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.MinorExtra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS158S1200000_30;
import kotlin.jvm.internal.ALambdaS1S1302000_30;
import kotlin.jvm.internal.ALambdaS1S3301000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class MinorInterceptor {
    public static TransmitHandler LIZIZ;
    public static final MinorInterceptor LIZ = new MinorInterceptor();
    public static final List<Integer> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{42200, 42201, 42202});
    public static final C1415710mpq LIZLLL = new SSettingKey<C1415710mpq>() { // from class: X.0mps
        {
            new C1415710mpq();
            new C1415710mpq();
        }
    }.getValue();

    public static Handler LIZIZ() {
        if (LIZIZ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MinorInterceptor_getHandler_mHandler");
            LIZIZ = transmitHandler;
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(int r8, java.lang.String r9) {
        /*
            r0 = 42201(0xa4d9, float:5.9136E-41)
            r7 = 0
            if (r8 == r0) goto L7
            return r7
        L7:
            X.0mpq r0 = com.bytedance.android.live.core.verify.interceptor.MinorInterceptor.LIZLLL
            java.util.List r4 = r0.LIZIZ()
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L14
            r4 = 0
        L14:
            java.lang.String r5 = "MinorInterceptor"
            r3 = 1
            if (r4 == 0) goto L6f
            com.bytedance.android.live.core.verify.interceptor.MinorInterceptor r0 = com.bytedance.android.live.core.verify.interceptor.MinorInterceptor.LIZ
            r0.getClass()
            java.lang.String r1 = "checkIfPathMatchesAnyRegex-- URL(urlStr).path:"
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Exception -> L4a
            r0.<init>(r9)     // Catch: java.lang.Exception -> L4a
            java.lang.String r2 = r0.getPath()     // Catch: java.lang.Exception -> L4a
            if (r2 == 0) goto L6f
            java.lang.String r0 = r1.concat(r2)     // Catch: java.lang.Exception -> L4a
            com.bytedance.android.live.core.log.ALogger.i(r5, r0)     // Catch: java.lang.Exception -> L4a
            java.util.Iterator r1 = r4.iterator()     // Catch: java.lang.Exception -> L4a
        L36:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L4a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L4a
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L36
            r2 = 1
            goto L70
        L4a:
            r6 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.co.ver.int2.min149"
            java.lang.String r0 = "checkIfPathMatchesAnyRegex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r4, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "checkIfPathMatchesAnyRegex--Exception-- urlStr:"
            r1.<init>(r0)
            r1.append(r9)
            java.lang.String r0 = "--e="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            com.bytedance.android.live.core.log.ALogger.i(r5, r0)
        L6f:
            r2 = 0
        L70:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "newVerifyEnable--enable:"
            r1.<init>(r0)
            X.0mpq r4 = com.bytedance.android.live.core.verify.interceptor.MinorInterceptor.LIZLLL
            boolean r0 = r4.LIZ()
            r1.append(r0)
            java.lang.String r0 = ",url："
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " interceptorRegexList: "
            r1.append(r0)
            java.util.List r0 = r4.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = "，pathRegexMatch="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", realNameConfig.lynxSchema="
            r1.append(r0)
            java.lang.String r0 = r4.LIZJ()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.android.live.core.log.ALogger.i(r5, r0)
            com.bytedance.android.live.base.abtest.ClientABTestKey<java.lang.Integer> r1 = com.bytedance.android.live.base.abtest.LiveClientABKeys.LIZLLL
            java.lang.String r0 = "LIVE_REAL_NAME_OPT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = X.C0QEX.LIZ(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            boolean r0 = r4.LIZ()
            if (r0 != 0) goto Lc8
            if (r1 != r3) goto Ld5
        Lc8:
            java.lang.String r0 = r4.LIZJ()
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Ld5
            if (r2 == 0) goto Ld5
            r7 = 1
        Ld5:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.verify.interceptor.MinorInterceptor.LJII(int, java.lang.String):boolean");
    }

    public static void LJI(Activity activity, String str, InterfaceC1415590mpe interfaceC1415590mpe) {
        try {
            Uri uriBuild = Uri.parse(LIZLLL.LIZJ()).buildUpon().appendQueryParameter("request_url", new URL(str).getPath()).appendQueryParameter("request_code", "101").build();
            if (uriBuild != null) {
                C1606010rmm.LIZIZ.action().handleSchema(activity, uriBuild.toString(), new Bundle());
                if (interfaceC1415590mpe != null) {
                    interfaceC1415590mpe.LIZ(0);
                    return;
                }
                return;
            }
            if (interfaceC1415590mpe != null) {
                interfaceC1415590mpe.LIZ(1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ver.int2.min149", "newVerifyByLynxPage", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newVerifyByLynxPage--Exception--e=");
            sb.append(e);
            ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(int i, Extra extra, RequestError requestError) {
        if (!LIZJ.contains(Integer.valueOf(i))) {
            return;
        }
        if (extra != null && (extra instanceof MinorExtra) && extra != null) {
            MinorExtra minorExtra = (MinorExtra) extra;
            String scene = minorExtra.getScene();
            String ticket = minorExtra.getTicket();
            if (scene != null && scene.length() != 0) {
                LIZ.LIZLLL(null, i, "live_detail", requestError, null, scene, minorExtra.getFlow(), ticket, true);
                return;
            } else {
                LIZ.LJ(null, i, "live_detail", requestError, null);
                return;
            }
        }
        LJ(null, i, "live_detail", requestError, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0mpm] */
    public static void LJFF(final Activity activity, final int i, String str, final InterfaceC1415590mpe interfaceC1415590mpe) {
        String str2;
        String secUserId;
        if (interfaceC1415590mpe == null) {
            str2 = "consume";
        } else {
            str2 = "recharge";
        }
        final ?? r3 = new InterfaceC1415590mpe() { // from class: X.0mpm
            @Override // X.InterfaceC1415590mpe
            public final void LIZ(int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verify with old live certification，verifyTypes: ");
                sb.append(i);
                sb.append(", resultCode：");
                sb.append(i2);
                ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
                InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                if (interfaceC1415590mpe2 != null) {
                    interfaceC1415590mpe2.LIZ(i2);
                    return;
                }
                if (i2 == 2) {
                    Activity activity2 = activity;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a6b6);
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118da2);
                    DialogInterfaceOnClickListenerC1415750mpu dialogInterfaceOnClickListenerC1415750mpu = new DialogInterface.OnClickListener() { // from class: X.0mpu
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            dialogInterface.dismiss();
                        }
                    };
                    LiveDialog.Builder builder = new LiveDialog.Builder(activity2, 0);
                    builder.LIZ.LIZLLL = strLJJIII;
                    builder.LIZJ(0, strLJJIII2, dialogInterfaceOnClickListenerC1415750mpu);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.LIZ());
                }
                C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_RESULT, i2, "", "", "", MapsKt__MapsKt.emptyMap());
            }
        };
        ALogger.i("MinorInterceptor", "start to verify with old live certification");
        if ((i & 1) != 0 && (i & 2) != 0) {
            if (activity instanceof InterfaceC307850BvI) {
                ((InterfaceC307850BvI) activity).setOnLiveActivityResultListener(new InterfaceC1302640jtT() { // from class: X.0mpo
                    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
                    @Override // X.InterfaceC1302640jtT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onActivityResult(int r5, int r6, android.content.Intent r7) {
                        /*
                            r4 = this;
                            android.app.Activity r1 = r1
                            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdkapi.ILiveActivityResultListener"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                            X.0BvI r1 = (X.InterfaceC307850BvI) r1
                            r0 = 0
                            r1.setOnLiveActivityResultListener(r0)
                            X.0mpe r0 = r2
                            if (r0 == 0) goto L25
                            r0 = -1
                            java.lang.String r3 = "key_verify_result"
                            r2 = 0
                            if (r6 != r0) goto L26
                            if (r7 == 0) goto L35
                            int r0 = r7.getIntExtra(r3, r2)
                            r1 = 3
                            if (r0 != r1) goto L28
                            X.0mpe r0 = r2
                            r0.LIZ(r1)
                        L25:
                            return
                        L26:
                            if (r7 == 0) goto L35
                        L28:
                            int r0 = r7.getIntExtra(r3, r2)
                            r1 = 2
                            if (r0 != r1) goto L35
                            X.0mpe r0 = r2
                            r0.LIZ(r1)
                            return
                        L35:
                            X.0mpe r0 = r2
                            r0.LIZ(r2)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1415690mpo.onActivityResult(int, int, android.content.Intent):void");
                    }
                });
            }
            if (LiveFlavorUtils.isDouyin) {
                try {
                    Uri uriBuild = Uri.parse(C1415740mpt.LIZ.getValue()).buildUpon().appendQueryParameter("request_page", str).appendQueryParameter("request_code", "101").build();
                    if (uriBuild != null) {
                        C1606010rmm.LIZIZ.action().handleSchema(activity, uriBuild.toString(), new Bundle());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ver.int2.min149", "verwcal1", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("MinorInterceptor", e);
                    return;
                }
            }
            return;
        }
        if ((i & 2) != 0) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "minor");
            bundle.putString("request_page", str);
            bundle.putString("popup_source", str2);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && iUserService.user().isLogin()) {
                secUserId = iUserService.user().getSecUserId(iUserService.user().getCurrentUserIdStr());
            } else {
                secUserId = null;
            }
            IdentityVerifyUtil.LJIILJJIL(activity, bundle, null, new InterfaceC1407830md8() { // from class: X.0md5
                @Override // X.InterfaceC1407830md8
                public final Observable<C941030aUE<CertificationSubmit>> onGetZhiMaSubmit(Map<String, String> map) {
                    HashMap map2 = new HashMap();
                    map2.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                    map2.putAll(map);
                    return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCommonSubmit(map2);
                }
            }, new InterfaceC1408120mdb() { // from class: X.0mpn
                @Override // X.InterfaceC1408120mdb
                public final void onVerify(boolean z, Map<String, ? extends Object> map) {
                    int i2;
                    InterfaceC1415590mpe interfaceC1415590mpe2 = r3;
                    if (interfaceC1415590mpe2 != null) {
                        if (z) {
                            i2 = 3;
                        } else {
                            i2 = 1;
                        }
                        interfaceC1415590mpe2.LIZ(i2);
                    }
                }
            }, "recharge", secUserId, false);
        }
    }

    public static void LIZ(final String scene, final String flow, boolean z, Context context, final InterfaceC1415590mpe interfaceC1415590mpe) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start minor certification with authentication 3.0， scene：");
        sb.append(scene);
        sb.append(", flow: ");
        sb.append(flow);
        ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("faceOnly", String.valueOf(z)));
        C1415510mpW c1415510mpW = new C1415510mpW();
        final C1415560mpb c1415560mpb = new C1415560mpb();
        Intrinsics.checkNotNullParameter(scene, "scene");
        c1415560mpb.LIZJ.put(Scene.SCENE_SERVICE, scene);
        Intrinsics.checkNotNullParameter(flow, "flow");
        c1415560mpb.LIZJ.put("flow", flow);
        c1415560mpb.LIZLLL = z;
        c1415560mpb.LIZ = context;
        c1415560mpb.LIZIZ = new InterfaceC1416530mrA() { // from class: X.0mpc
            @Override // X.InterfaceC1416530mrA
            public final void LIZ(C1417240msJ c1417240msJ) {
                Integer numValueOf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Minor Verified result， isFaceOnly: ");
                sb2.append(c1415560mpb.LIZLLL);
                sb2.append(", errorCode = ");
                sb2.append(Integer.valueOf(c1417240msJ.LIZIZ));
                sb2.append(", status = ");
                C1417220msH c1417220msH = c1417240msJ.LIZ;
                if (c1417220msH != null) {
                    numValueOf = Integer.valueOf(c1417220msH.LIZ);
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                ALogger.i("MinorInterceptor", StringBuilderCache.release(sb2));
                if (c1415560mpb.LIZLLL) {
                    if (c1417240msJ.LIZIZ == 0) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                        InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                        if (interfaceC1415590mpe2 != null) {
                            interfaceC1415590mpe2.LIZ(3);
                        }
                        mapMutableMapOf.put("verify_result", "success");
                    } else {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11967a));
                        InterfaceC1415590mpe interfaceC1415590mpe3 = interfaceC1415590mpe;
                        if (interfaceC1415590mpe3 != null) {
                            interfaceC1415590mpe3.LIZ(1);
                        }
                        mapMutableMapOf.put("verify_result", "fail");
                    }
                } else {
                    C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                    if (c1417220msH2 != null) {
                        InterfaceC1415590mpe interfaceC1415590mpe4 = interfaceC1415590mpe;
                        Map<String, String> map = mapMutableMapOf;
                        if (c1417220msH2.LIZ == 1) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                            if (interfaceC1415590mpe4 != null) {
                                interfaceC1415590mpe4.LIZ(3);
                            }
                            map.put("verify_result", "success");
                        } else {
                            if (interfaceC1415590mpe4 != null) {
                                interfaceC1415590mpe4.LIZ(1);
                            }
                            map.put("verify_result", "fail");
                        }
                    }
                }
                mapMutableMapOf.put("live_result", String.valueOf(c1417240msJ));
                C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_RESULT, c1417240msJ.LIZIZ, scene, flow, "", mapMutableMapOf);
            }
        };
        C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_SDK, 0, scene, flow, "", mapMutableMapOf);
        c1415510mpW.LIZ(c1415560mpb.LIZ, c1415560mpb);
    }

    public final void LJ(Activity activity, final int i, final String requestPage, final RequestError requestError, final InterfaceC1415590mpe interfaceC1415590mpe) {
        String str;
        String str2;
        final Activity currentActivity = activity;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        RechargeVerifyTraceStep rechargeVerifyTraceStep = RechargeVerifyTraceStep.STEP_RECHARGE_MINOR_VERIFY_2;
        if (requestError != null) {
            str = requestError.url;
        } else {
            str = null;
        }
        C929680aBv.LIZ(rechargeVerifyTraceStep, i, "", "", str, MapsKt__MapsKt.emptyMap());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start minor certification with authentication old， statusCode：");
        sb.append(i);
        ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
        switch (i) {
            case 42200:
                if (requestError != null) {
                    if (interfaceC1415590mpe != null) {
                        interfaceC1415590mpe.LIZ(1);
                    }
                    if (NetworkSettingKeys.MINOR_INTERCEPT_USE_SERVER_PROMPTS.getValue().booleanValue()) {
                        if (!StringUtils.isEmpty(requestError.prompts)) {
                            requestError.alert = requestError.prompts;
                            break;
                        } else {
                            requestError.alert = C1621630sBy.LJJIII(R.string.__res_0x7f11a6b6);
                            break;
                        }
                    } else {
                        requestError.alert = C1621630sBy.LJJIII(R.string.__res_0x7f11a6b6);
                        break;
                    }
                }
                break;
            case 42201:
                if (currentActivity == null && (currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity()) == null) {
                    if (interfaceC1415590mpe != null) {
                        interfaceC1415590mpe.LIZ(1);
                        break;
                    }
                } else {
                    if (requestError != null) {
                        requestError.setBlockNotice(true);
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_name_verification_popup_show", null, C274780Aj3.class, Room.class);
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        Handler handlerLIZIZ = LIZIZ();
                        if (handlerLIZIZ != null) {
                            final Activity activity2 = currentActivity;
                            handlerLIZIZ.post(new Runnable() { // from class: com.bytedance.android.live.core.verify.interceptor.MinorInterceptor$minorInterceptOld$1
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ int f = 3;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
                                    Activity activity3 = activity2;
                                    int i2 = i;
                                    String str3 = requestPage;
                                    InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                                    ALambdaS1S1302000_30 aLambdaS1S1302000_30 = new ALambdaS1S1302000_30(requestError, i2, activity3, interfaceC1415590mpe2, this.f, str3, 0);
                                    minorInterceptor.getClass();
                                    MinorInterceptor.LJIIIIZZ(activity3, i2, str3, interfaceC1415590mpe2, true, aLambdaS1S1302000_30);
                                }
                            });
                            break;
                        }
                    } else {
                        ALambdaS1S1302000_30 aLambdaS1S1302000_30 = new ALambdaS1S1302000_30(requestError, i, currentActivity, interfaceC1415590mpe, 3, requestPage, 1);
                        getClass();
                        LJIIIIZZ(currentActivity, i, requestPage, interfaceC1415590mpe, true, aLambdaS1S1302000_30);
                        break;
                    }
                }
                break;
            case 42202:
                if (currentActivity == null && (currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity()) == null) {
                    if (interfaceC1415590mpe != null) {
                        interfaceC1415590mpe.LIZ(1);
                        break;
                    }
                } else {
                    if (requestError != null) {
                        requestError.setBlockNotice(true);
                    }
                    HashMap map = new HashMap();
                    map.put("request_page", requestPage);
                    if (interfaceC1415590mpe == null) {
                        str2 = "consume";
                    } else {
                        str2 = "recharge";
                    }
                    map.put("popup_source", str2);
                    C2359291HGy.LIZLLL().sendLog("livesdk_popup_for_identification_show", map, C274780Aj3.class, Room.class);
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        Handler handlerLIZIZ2 = LIZIZ();
                        if (handlerLIZIZ2 != null) {
                            handlerLIZIZ2.post(new Runnable() { // from class: com.bytedance.android.live.core.verify.interceptor.MinorInterceptor$minorInterceptOld$3
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
                                    Activity activity3 = currentActivity;
                                    int i2 = i;
                                    String str3 = requestPage;
                                    InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                                    ALambdaS158S1200000_30 aLambdaS158S1200000_30 = new ALambdaS158S1200000_30(activity3, str3, interfaceC1415590mpe2, 2);
                                    minorInterceptor.getClass();
                                    MinorInterceptor.LJIIIIZZ(activity3, i2, str3, interfaceC1415590mpe2, true, aLambdaS158S1200000_30);
                                }
                            });
                            break;
                        }
                    } else {
                        ALambdaS158S1200000_30 aLambdaS158S1200000_30 = new ALambdaS158S1200000_30(currentActivity, requestPage, interfaceC1415590mpe, 3);
                        getClass();
                        LJIIIIZZ(currentActivity, i, requestPage, interfaceC1415590mpe, true, aLambdaS158S1200000_30);
                        break;
                    }
                }
                break;
        }
    }

    public static void LJIIIIZZ(Activity activity, final int i, final String str, final InterfaceC1415590mpe interfaceC1415590mpe, boolean z, Function0 function0) throws JSONException {
        if (z) {
            C1456850nuC c1456850nuC = new C1456850nuC(activity, 2);
            c1456850nuC.LJI(R.string.__res_0x7f11b35a);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11967e);
            C1456860nuD c1456860nuD = c1456850nuC.LIZ;
            c1456860nuD.LJI = strLJJIII;
            c1456860nuD.LJII = 17;
            c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11b10f), new DialogInterface.OnClickListener() { // from class: X.0mpl
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
                    String str2;
                    MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
                    int i3 = i;
                    String str3 = str;
                    InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                    minorInterceptor.getClass();
                    Boolean value = C929690aBw.LIZ.getValue();
                    String str4 = ProfileManager.VERSION;
                    if (i3 == 42201) {
                        HashMap map = new HashMap();
                        map.put("button_type", "cancel");
                        if (!value.booleanValue()) {
                            str4 = "0";
                        }
                        map.put("is_cert_v3", str4);
                        C2359291HGy.LIZLLL().sendLog("livesdk_name_verification_popup_click", map, C274780Aj3.class, Room.class);
                    } else {
                        HashMap map2 = new HashMap();
                        map2.put("request_page", str3);
                        if (interfaceC1415590mpe2 == null) {
                            str2 = "consume";
                        } else {
                            str2 = "recharge";
                        }
                        map2.put("popup_source", str2);
                        map2.put("click_result", "cancel");
                        if (!value.booleanValue()) {
                            str4 = "0";
                        }
                        map2.put("is_cert_v3", str4);
                        C2359291HGy.LIZLLL().sendLog("livesdk_popup_for_identification_click", map2, C274780Aj3.class, Room.class);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("verify dialog canceled， statusCode：");
                    sb.append(i3);
                    sb.append(", isUsing cert version 3.0: ");
                    sb.append(value);
                    ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
                    InterfaceC1415590mpe interfaceC1415590mpe3 = interfaceC1415590mpe;
                    if (interfaceC1415590mpe3 != null) {
                        interfaceC1415590mpe3.LIZ(0);
                    }
                    RealNameFullMonitor.LIZLLL(i, "cancel");
                    C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_CANCEL_CLICK, i, "", "", "", MapsKt__MapsKt.emptyMap());
                    dialogInterface.dismiss();
                }
            });
            c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11a77b), new ACListenerS13S1201000_30(i, interfaceC1415590mpe, function0, str, 1));
            c1456850nuC.LIZ.LJIILLIIL = new DialogInterface.OnCancelListener() { // from class: X.0mpr
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) throws JSONException {
                    RealNameFullMonitor.LIZLLL(i, "cancel");
                    InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                    if (interfaceC1415590mpe2 != null) {
                        interfaceC1415590mpe2.LIZ(0);
                    }
                }
            };
            c1456850nuC.LJIIIZ();
            return;
        }
        RealNameFullMonitor.LIZLLL(i, "sure");
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, android.app.Activity] */
    public final void LIZLLL(Activity activity, final int i, String requestPage, final RequestError requestError, final InterfaceC1415590mpe interfaceC1415590mpe, final String str, final String str2, final String str3, final boolean z) {
        String str4;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (!LIZJ.contains(Integer.valueOf(i))) {
            return;
        }
        if (str != null && str.length() != 0) {
            if (C929690aBw.LIZ.getValue().booleanValue() || (str != null && str.equals(new SSettingKey<String>() { // from class: X.0ZMu
            }.getValue()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start minor certification with authentication version 3.0， statusCode：");
                sb.append(i);
                ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
                RechargeVerifyTraceStep rechargeVerifyTraceStep = RechargeVerifyTraceStep.STEP_RECHARGE_MINOR_VERIFY_3;
                if (requestError != null) {
                    str4 = requestError.url;
                } else {
                    str4 = null;
                }
                C929680aBv.LIZ(rechargeVerifyTraceStep, i, str, str2, str4, MapsKt__MapsKt.emptyMap());
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = activity;
                if (activity == 0) {
                    objectRef.element = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
                }
                if (objectRef.element == 0) {
                    if (interfaceC1415590mpe != null) {
                        interfaceC1415590mpe.LIZ(1);
                        return;
                    }
                    return;
                }
                if (str == null || str2 == null) {
                    return;
                }
                if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    LIZ.getClass();
                    Handler handlerLIZIZ = LIZIZ();
                    if (handlerLIZIZ == null) {
                        return;
                    }
                    handlerLIZIZ.post(new Runnable() { // from class: com.bytedance.android.live.core.verify.interceptor.MinorInterceptor$minorInterceptV3$1$1
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ String c = "live_detail";

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
                            Ref.ObjectRef<Activity> objectRef2 = objectRef;
                            Activity activity2 = objectRef2.element;
                            int i2 = i;
                            String str5 = this.c;
                            InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                            boolean z2 = z;
                            ALambdaS1S3301000_30 aLambdaS1S3301000_30 = new ALambdaS1S3301000_30(requestError, i2, str, str2, objectRef2, interfaceC1415590mpe2, str3, 0);
                            minorInterceptor.getClass();
                            MinorInterceptor.LJIIIIZZ(activity2, i2, str5, interfaceC1415590mpe2, z2, aLambdaS1S3301000_30);
                        }
                    });
                    return;
                }
                MinorInterceptor minorInterceptor = LIZ;
                Activity activity2 = (Activity) objectRef.element;
                ALambdaS1S3301000_30 aLambdaS1S3301000_30 = new ALambdaS1S3301000_30(requestError, i, str, str2, objectRef, interfaceC1415590mpe, str3, 1);
                minorInterceptor.getClass();
                LJIIIIZZ(activity2, i, "live_detail", interfaceC1415590mpe, z, aLambdaS1S3301000_30);
                return;
            }
            LJ(activity, i, "live_detail", requestError, interfaceC1415590mpe);
            return;
        }
        LJ(activity, i, "live_detail", requestError, interfaceC1415590mpe);
    }
}
