package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301660BlJ {
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-live_anchor_preview_camera_and_audio_permission");
    public static final int LIZIZ = -1;
    public static final int LIZJ = 1;
    public static final int LIZLLL = 2;
    public static final int LJ = 3;

    public static String LIZ(LiveMode liveMode, Context context) {
        if (context == null) {
            return null;
        }
        int iLIZLLL = LIZLLL(liveMode, context);
        if (iLIZLLL == LIZJ) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f11ab72);
        }
        if (iLIZLLL == LIZLLL) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f11ab75);
        }
        if (iLIZLLL != LJ) {
            return null;
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f11ab6f);
    }

    public static List LIZIZ(LiveMode liveMode, Context context) {
        ArrayList arrayList = new ArrayList();
        if (context == null) {
            return arrayList;
        }
        int iLIZLLL = LIZLLL(liveMode, context);
        if (iLIZLLL == LIZJ) {
            arrayList.add("android.permission.CAMERA");
            arrayList.add("android.permission.RECORD_AUDIO");
        } else {
            if (iLIZLLL == LIZLLL) {
                arrayList.add("android.permission.CAMERA");
                return arrayList;
            }
            if (iLIZLLL == LJ) {
                arrayList.add("android.permission.RECORD_AUDIO");
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.bytedance.android.livesdkapi.depend.model.live.LiveMode r3, android.content.Context r4) {
        /*
            r2 = 1
            if (r4 != 0) goto L4
            return r2
        L4:
            if (r3 == 0) goto L1c
            int[] r1 = X.C04PI.LIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L41
            r0 = 2
            if (r1 == r0) goto L32
            r0 = 3
            if (r1 == r0) goto L2b
            r0 = 4
            if (r1 == r0) goto L2b
            r0 = 5
            if (r1 == r0) goto L2a
        L1c:
            com.bytedance.bpea.cert.token.TokenCert r1 = X.C301660BlJ.LIZ
            boolean r0 = X.C197309121o.LIZJ(r4, r1)
            if (r0 == 0) goto L96
            boolean r0 = X.C197309121o.LIZIZ(r4, r1)
            if (r0 == 0) goto L96
        L2a:
            return r2
        L2b:
            com.bytedance.bpea.cert.token.TokenCert r0 = X.C301660BlJ.LIZ
            boolean r2 = X.C197309121o.LIZIZ(r4, r0)
            return r2
        L32:
            com.bytedance.bpea.cert.token.TokenCert r1 = X.C301660BlJ.LIZ
            boolean r0 = X.C197309121o.LIZJ(r4, r1)
            if (r0 == 0) goto L96
            boolean r0 = X.C197309121o.LIZIZ(r4, r1)
            if (r0 == 0) goto L96
            return r2
        L41:
            X.0BlK r0 = X.C301670BlK.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L87
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            if (r0 == 0) goto L78
            X.0PLW r1 = r0.getLiveByteCastSinkService()
            if (r1 == 0) goto L78
            boolean r0 = r1.isConnected()
            if (r0 != r2) goto L78
            java.lang.String r1 = r1.getCurrentScene()
            java.lang.String r0 = "douyin_camera"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
            com.bytedance.bpea.cert.token.TokenCert r0 = X.C301660BlJ.LIZ
            boolean r2 = X.C197309121o.LIZIZ(r4, r0)
            return r2
        L78:
            com.bytedance.bpea.cert.token.TokenCert r1 = X.C301660BlJ.LIZ
            boolean r0 = X.C197309121o.LIZJ(r4, r1)
            if (r0 == 0) goto L96
            boolean r0 = X.C197309121o.LIZIZ(r4, r1)
            if (r0 == 0) goto L96
            return r2
        L87:
            com.bytedance.bpea.cert.token.TokenCert r1 = X.C301660BlJ.LIZ
            boolean r0 = X.C197309121o.LIZJ(r4, r1)
            if (r0 == 0) goto L96
            boolean r0 = X.C197309121o.LIZIZ(r4, r1)
            if (r0 == 0) goto L96
            return r2
        L96:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C301660BlJ.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.LiveMode, android.content.Context):boolean");
    }

    public static int LIZLLL(LiveMode liveMode, Context context) {
        IBroadcastService iBroadcastService;
        C0PLW liveByteCastSinkService;
        if (liveMode != null) {
            int i = C04PI.LIZ[liveMode.ordinal()];
            boolean zLIZJ = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        if (i == 5) {
                            return LIZIZ;
                        }
                    } else {
                        if (C197309121o.LIZIZ(context, LIZ)) {
                            return LIZIZ;
                        }
                        return LJ;
                    }
                } else {
                    TokenCert tokenCert = LIZ;
                    boolean zLIZJ2 = C197309121o.LIZJ(context, tokenCert);
                    boolean zLIZIZ = C197309121o.LIZIZ(context, tokenCert);
                    if (!zLIZJ2) {
                        if (!zLIZIZ) {
                            return LIZJ;
                        }
                        return LIZLLL;
                    }
                    if (!zLIZIZ) {
                        return LJ;
                    }
                    return LIZIZ;
                }
            } else {
                if (!C301670BlK.LIZ.getValue().booleanValue() || (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) == null || (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) == null || !liveByteCastSinkService.isConnected() || Intrinsics.areEqual(liveByteCastSinkService.getCurrentScene(), "external_camera")) {
                    zLIZJ = C197309121o.LIZJ(context, LIZ);
                }
                boolean zLIZIZ2 = C197309121o.LIZIZ(context, LIZ);
                if (!zLIZJ) {
                    if (!zLIZIZ2) {
                        return LIZJ;
                    }
                    return LIZLLL;
                }
                if (!zLIZIZ2) {
                    return LJ;
                }
                return LIZIZ;
            }
        }
        TokenCert tokenCert2 = LIZ;
        boolean zLIZJ3 = C197309121o.LIZJ(context, tokenCert2);
        boolean zLIZIZ3 = C197309121o.LIZIZ(context, tokenCert2);
        if (!zLIZJ3) {
            if (!zLIZIZ3) {
                return LIZJ;
            }
            return LIZLLL;
        }
        if (!zLIZIZ3) {
            return LJ;
        }
        return LIZIZ;
    }

    public static void LJ(Context context, LiveMode liveMode, int i) {
        String strConvertLiveModeToString;
        if (context == null) {
            return;
        }
        String str = "undefined";
        if (liveMode == null || (strConvertLiveModeToString = LiveMode.convertLiveModeToString(liveMode)) == null) {
            strConvertLiveModeToString = "undefined";
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("live_type", strConvertLiveModeToString);
        int iLIZLLL = LIZLLL(liveMode, context);
        if (iLIZLLL == LIZJ) {
            str = "camera_and_voice_record";
        } else if (iLIZLLL == LIZLLL) {
            str = "camera";
        } else if (iLIZLLL == LJ) {
            str = "voice_record";
        }
        pairArr[1] = TuplesKt.to("permission_type", str);
        pairArr[2] = TuplesKt.to("action_type", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLog("live_take_grantpermission_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.android.livesdk.widget.LiveDialog r6, android.content.Context r7, com.bytedance.android.livesdkapi.depend.model.live.LiveMode r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 != 0) goto L8
            return
        L8:
            if (r8 != 0) goto Lb
            return
        Lb:
            boolean r0 = r6.isShowing()
            if (r0 != 0) goto L63
            boolean r0 = LIZJ(r8, r7)
            if (r0 != 0) goto L63
            int r1 = LIZLLL(r8, r7)
            int r5 = X.C301660BlJ.LIZJ
            if (r1 != r5) goto L72
            r1 = 2131864433(0x7f11ab71, float:1.9362823E38)
            r0 = 2131864432(0x7f11ab70, float:1.9362821E38)
        L25:
            r6.setTitle(r1)
            r6.setMessage(r0)
        L2b:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r6)
            java.lang.String r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.convertLiveModeToString(r8)
            java.lang.String r3 = "undefined"
            if (r1 != 0) goto L37
            r1 = r3
        L37:
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "live_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4 = 0
            r2[r4] = r0
            int r1 = LIZLLL(r8, r7)
            if (r1 != r5) goto L64
            java.lang.String r3 = "camera_and_voice_record"
        L4b:
            java.lang.String r0 = "permission_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 1
            r2[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r2)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.String r1 = "live_take_grantpermission_show"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.sendLog(r1, r3, r0)
        L63:
            return
        L64:
            int r0 = X.C301660BlJ.LIZLLL
            if (r1 != r0) goto L6b
            java.lang.String r3 = "camera"
            goto L4b
        L6b:
            int r0 = X.C301660BlJ.LJ
            if (r1 != r0) goto L4b
            java.lang.String r3 = "voice_record"
            goto L4b
        L72:
            int r0 = X.C301660BlJ.LIZLLL
            if (r1 != r0) goto L7d
            r1 = 2131864436(0x7f11ab74, float:1.936283E38)
            r0 = 2131864435(0x7f11ab73, float:1.9362827E38)
            goto L25
        L7d:
            int r0 = X.C301660BlJ.LJ
            if (r1 != r0) goto L2b
            r1 = 2131864430(0x7f11ab6e, float:1.9362817E38)
            r0 = 2131864429(0x7f11ab6d, float:1.9362815E38)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C301660BlJ.LJFF(com.bytedance.android.livesdk.widget.LiveDialog, android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.LiveMode):void");
    }
}
