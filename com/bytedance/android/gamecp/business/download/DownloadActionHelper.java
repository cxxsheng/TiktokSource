package com.bytedance.android.gamecp.business.download;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C07R4;
import X.C1921460zzZ;
import X.C19545211Sd;
import X.C19601311fk;
import X.C19610911hI;
import X.C2532109pM;
import X.C646030PFm;
import X.InterfaceC19535311Oi;
import X.InterfaceC19535511Ok;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadActionHelper {
    public static final Map<String, DownloadActionHelper> LJI = new LinkedHashMap();
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public long LJFF;

    public DownloadActionHelper() {
        Boolean value = C1921460zzZ.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZIZ = value.booleanValue();
        this.LIZLLL = "";
    }

    public static String LIZJ(C19545211Sd c19545211Sd) {
        String str;
        int i = c19545211Sd.LJIIL;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3 && (str = c19545211Sd.LJII) != null) {
                    return str;
                }
            } else {
                String str2 = c19545211Sd.LJII;
                if (str2 != null) {
                    return str2;
                }
            }
        } else {
            String str3 = c19545211Sd.LJII;
            if (str3 != null) {
                return str3;
            }
        }
        return "";
    }

    public static int LJIIIIZZ(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow7", "safcon1str7int3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static String LIZLLL(C19545211Sd c19545211Sd) {
        int i = c19545211Sd.LJIIL;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        String str = c19545211Sd.LJIIIIZZ;
                        if (str != null) {
                            return str;
                        }
                    } else {
                        String str2 = c19545211Sd.LJJJ;
                        if (str2 != null) {
                            return str2;
                        }
                    }
                }
            } else {
                String str3 = c19545211Sd.LJIIZILJ;
                if (str3 != null) {
                    return str3;
                }
            }
        } else {
            String str4 = c19545211Sd.LJIIIIZZ;
            if (str4 != null) {
                return str4;
            }
        }
        return "";
    }

    public final void LJII(C19545211Sd c19545211Sd, int i, Long l) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_name", c19545211Sd.LJJJJZI);
        jSONObject.put("game_id", c19545211Sd.LJIIJ);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("old_url", this.LIZLLL);
        if (i == 1033 || i == 1034) {
            jSONObject2.put("trace_id", c19545211Sd.LJJIII);
            jSONObject2.put("new_url", c19545211Sd.LJJJLL);
            jSONObject2.put("duration", l);
        }
        C19610911hI.LIZJ(i, jSONObject, jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C19545211Sd r29, java.lang.String r30, java.lang.Long r31) {
        /*
            java.lang.Class<com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService> r0 = com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService.class
            X.0PEI r0 = X.C646030PFm.LIZ(r0)
            com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService r0 = (com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService) r0
            r1 = 1
            r11 = 0
            if (r0 == 0) goto Lb8
            boolean r0 = r0.isCardVisible()
            if (r0 != r1) goto Lb8
            r1 = 1
        L13:
            r20 = 0
            r0 = r29
            if (r1 == 0) goto Lb6
            java.lang.Class<X.11gV> r1 = X.InterfaceC19606011gV.class
            X.0PEI r1 = X.C646030PFm.LIZ(r1)
            X.11gV r1 = (X.InterfaceC19606011gV) r1
            if (r1 == 0) goto Lb2
            com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r1 = r1.getCardData()
            if (r1 == 0) goto Lb2
            java.lang.String r2 = r1.z
        L2b:
            java.lang.String r1 = r0.LJIIJ
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto Lb6
            r7 = 1
        L38:
            java.lang.Class<X.11iM> r1 = X.C19617511iM.class
            X.0sLS r1 = X.C183P.LJFF(r1)
            boolean r2 = r1 instanceof X.C19617511iM
            if (r2 != 0) goto L44
            r1 = r20
        L44:
            X.11iM r1 = (X.C19617511iM) r1
            java.lang.String r5 = r0.LJJJJZI
            java.lang.String r6 = r0.LJIIJ
            java.lang.String r8 = r0.LJJIJLIJ
            java.lang.String r9 = r0.LJFF
            java.lang.String r10 = r0.LJI
            if (r31 == 0) goto L57
            long r2 = r31.longValue()
            int r11 = (int) r2
        L57:
            boolean r12 = r0.LJIIIZ
            java.lang.String r13 = r0.LJII
            r15 = 0
            java.lang.String r16 = ""
            java.lang.String r17 = ""
            java.lang.String r2 = ""
            java.lang.String r18 = com.bytedance.android.gamecp.business.GamePromoteTrack.LJFF(r2)
            if (r1 == 0) goto Lad
            X.04Zt r2 = r1.al1()
            if (r2 == 0) goto Lad
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
        L74:
            boolean r1 = r1.n
            java.lang.Boolean r20 = java.lang.Boolean.valueOf(r1)
        L7a:
            int r1 = r0.LJIIL
            java.lang.Integer r21 = java.lang.Integer.valueOf(r1)
            double r3 = r0.LJJLIIIJ
            java.lang.String r23 = java.lang.String.valueOf(r3)
            java.lang.String r1 = r0.LJIJ
            java.lang.String r24 = X.C1115860f2D.LIZ(r1)
            java.lang.String r3 = r0.LJJIL
            r26 = 0
            java.lang.Boolean r1 = r0.LJIILL
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laa
            java.lang.String r28 = "true"
        L9c:
            r29 = 524288(0x80000, float:7.34684E-40)
            r14 = r30
            r19 = r2
            r22 = r15
            r25 = r3
            com.bytedance.android.gamecp.business.GamePromoteTrack.LIZLLL(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r28, r29)
            return
        Laa:
            java.lang.String r28 = "false"
            goto L9c
        Lad:
            r2 = r20
            if (r1 == 0) goto L7a
            goto L74
        Lb2:
            r2 = r20
            goto L2b
        Lb6:
            r7 = 0
            goto L38
        Lb8:
            r1 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadActionHelper.LJI(X.11Sd, java.lang.String, java.lang.Long):void");
    }

    public final void LJFF(final C19545211Sd c19545211Sd, Context context, final Function2<? super Boolean, ? super Pair<Integer, String>, Unit> function2) throws JSONException {
        Disposable disposableSubscribe;
        boolean z;
        IGameCPService iGameCPService;
        if (!c19545211Sd.LJIIIZ && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null) {
            iGameCPService.l(c19545211Sd.LJIIJ);
        }
        if (c19545211Sd.LJIIIZ) {
            GamePromoteTrack.LIZ(c19545211Sd.LJJZZIII, c19545211Sd.LJJJJZI, c19545211Sd.LJIIJ, null, null, null);
        } else {
            Lazy lazy = LiveBroadcastBaseClient.LIZ;
            Observable<AbstractC19782212Lh<C2532109pM>> observableObserveOn = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).checkSharkResult("download_begin_shark", c19545211Sd.LJIIJ, Long.valueOf(c19545211Sd.LJJZZIII), Long.valueOf(c19545211Sd.LJIIL)).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, c19545211Sd, 8), 13), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, c19545211Sd, 9), 13))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe, this.LIZ);
            }
        }
        int i = c19545211Sd.LJJZZIII;
        if (i != 0 && i != 5 && i != 7) {
            z = false;
        } else {
            z = true;
        }
        ALambdaS545S0200000_20 aLambdaS545S0200000_20 = new ALambdaS545S0200000_20(c19545211Sd, (C19545211Sd) function2, (Function2<? super Boolean, ? super Pair<Integer, String>, Unit>) 1);
        if (z) {
            C19601311fk c19601311fk = C19601311fk.LIZ;
            if (c19545211Sd.LJJLIIIJ <= c19601311fk.getValue().LIZLLL()) {
                aLambdaS545S0200000_20.invoke();
                if (NetworkUtils.LIZJ(context)) {
                    ToastUtil.LIZIZ(c19601311fk.getValue().LJ(), 0);
                    return;
                }
                return;
            }
            if (NetworkUtils.LIZJ(context)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("game_name", c19545211Sd.LJJJJZI);
                jSONObject.put("game_id", c19545211Sd.LJIIJ);
                jSONObject.put("url", c19545211Sd.LJJJLL);
                jSONObject.put("task_group", c19545211Sd.LJJLIIIJLLLLLLLZ);
                C19610911hI.LIZIZ(1020, jSONObject);
                FlowTipsDialog flowTipsDialog = new FlowTipsDialog(context, new C07R4() { // from class: X.11Qz
                    @Override // X.C07R4
                    public final void LIZ() throws JSONException {
                        c19545211Sd.LJJZZI = true;
                        function2.invoke(Boolean.TRUE, null);
                        LIZIZ(0);
                    }

                    @Override // X.C07R4
                    public final void onContinue() throws JSONException {
                        c19545211Sd.LJJZZI = false;
                        function2.invoke(Boolean.TRUE, null);
                        LIZIZ(1);
                    }

                    public final void LIZIZ(int i2) throws JSONException {
                        JSONObject jSONObject2 = new JSONObject();
                        C19545211Sd c19545211Sd2 = c19545211Sd;
                        jSONObject2.put("game_name", c19545211Sd2.LJJJJZI);
                        jSONObject2.put("game_id", c19545211Sd2.LJIIJ);
                        jSONObject2.put("url", c19545211Sd2.LJJJLL);
                        jSONObject2.put("task_group", c19545211Sd2.LJJLIIIJLLLLLLLZ);
                        jSONObject2.put("continue_download", i2);
                        C19610911hI.LIZIZ(1021, jSONObject2);
                    }
                });
                String strLIZJ = c19601311fk.getValue().LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String str = String.format(strLIZJ, Arrays.copyOf(new Object[]{Double.valueOf(c19545211Sd.LJJLIIIJ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String strLIZ = c19601311fk.getValue().LIZ();
                String strLIZIZ = c19601311fk.getValue().LIZIZ();
                flowTipsDialog.setContent(str);
                flowTipsDialog.setBtn1Text(strLIZ);
                flowTipsDialog.setBtn2Text(strLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(flowTipsDialog);
                return;
            }
        }
        function2.invoke(Boolean.TRUE, null);
    }

    public final void LIZ(Context context, C19545211Sd c19545211Sd, String str, final Function2<? super Boolean, ? super Pair<Integer, String>, Unit> function2) throws JSONException {
        if (GameCpTargetUtils.isSaaS()) {
            InterfaceC19535511Ok hostDownloadService = HostProxy.getHostService().getHostDownloadService();
            String str2 = c19545211Sd.LJIIJ;
            if (str2 == null) {
                str2 = "";
            }
            hostDownloadService.LJJJJJ(str2, new InterfaceC19535311Oi() { // from class: X.11PU
            });
            return;
        }
        LJ(context, c19545211Sd, str, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final android.content.Context r27, final X.C19545211Sd r28, java.lang.String r29, final kotlin.jvm.functions.Function2 r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadActionHelper.LJ(android.content.Context, X.11Sd, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r33, X.C19545211Sd r34, java.lang.String r35, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super kotlin.Pair<java.lang.Integer, java.lang.String>, kotlin.Unit> r36, boolean r37) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadActionHelper.LIZIZ(android.content.Context, X.11Sd, java.lang.String, kotlin.jvm.functions.Function2, boolean):void");
    }
}
