package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11P4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11P4 {
    public static final C11XF LIZJ(JSONObject jSONObject) {
        boolean z;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject.optInt("event_v3", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        C11PC c11pc = new C11PC();
        c11pc.LIZ.LIZIZ = LIZ(jSONObject);
        String strLIZ = LIZ(jSONObject);
        C11XF c11xf = c11pc.LIZ;
        c11xf.LIZ = strLIZ;
        c11xf.LJIIIIZZ = 0;
        c11xf.LJIIIZ = true;
        c11xf.LJIIJ = z;
        return c11xf;
    }

    public static final String LIZ(JSONObject downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        String str = null;
        String strOptString = downloadInfo.optString("event_tag", null);
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        String strOptString2 = downloadInfo.optString("source");
        if (strOptString2 != null) {
            int iHashCode = strOptString2.hashCode();
            if (iHashCode != 110924) {
                if (iHashCode != 989204668) {
                    if (iHashCode == 1001100552 && strOptString2.equals("game_room")) {
                        str = "game_room_app_ad";
                    }
                } else if (strOptString2.equals("recommend")) {
                    str = "article_match_app_ad";
                }
            } else if (strOptString2.equals("pgc")) {
                str = "article_card_app_ad";
            }
        }
        String strOptString3 = downloadInfo.optString("card_type");
        if (str == null && !TextUtils.isEmpty(strOptString3) && TextUtils.isDigitsOnly(strOptString3)) {
            Intrinsics.checkNotNull(strOptString3);
            if (Integer.parseInt(strOptString3) == 3) {
                return "game_room_app_ad";
            }
        }
        return str;
    }

    public static final C11XE LIZIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (C11LQ.LIZ().optInt("enable_show_compliance_dialog", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C11LQ.LIZIZ().optInt("add_to_download_manager", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zOptBoolean = jSONObject.optBoolean("enable_click_start_opt");
        C11PB c11pb = new C11PB();
        C11XE c11xe = c11pb.LIZ;
        c11xe.LIZ = 0;
        c11xe.LIZIZ = 0;
        c11xe.LIZJ = true;
        c11xe.LIZLLL = z2;
        c11xe.LJ = false;
        c11xe.LJII = z;
        boolean zOptBoolean2 = jSONObject.optBoolean("enable_new_activity", false);
        if (!GameCpTargetUtils.isSaaS()) {
            c11pb.LIZ.LJIILL = zOptBoolean;
        }
        c11pb.LIZ.LJIIIZ = zOptBoolean2;
        try {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            String strLJIIJ = HostProxy.getHostService().getHostRouteOutCertDataService().LJIIJ(null);
            if (strLJIIJ == null) {
                strLJIIJ = "1026220034";
            }
            InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            }
            String strLIZ = C1753206n1.LIZ(hostRouteOutCertDataService.LJIILIIL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ""));
            C11XE c11xe2 = c11pb.LIZ;
            c11xe2.LJIJ = strLJIIJ;
            c11xe2.LJIJI = strLIZ;
            Result.m1866constructorimpl(c11pb);
            objCreateFailure = c11pb;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.downloadopt.GameDownloadExtKt", "toAppDownloadController", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GameCPLogger.LIZIZ("AppDownloadControllerBuilder", "setCertId or setBizParamsJson exception = " + thM1869exceptionOrNullimpl);
        }
        C11XE c11xe3 = c11pb.LIZ;
        Intrinsics.checkNotNullExpressionValue(c11xe3, "build(...)");
        return c11xe3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x05a7, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04b9 A[Catch: JSONException -> 0x04f0, TryCatch #23 {JSONException -> 0x04f0, blocks: (B:150:0x0456, B:152:0x04b9, B:153:0x04be), top: B:327:0x0456 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x040c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x054a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017d A[Catch: all -> 0x033e, TryCatch #22 {all -> 0x033e, blocks: (B:57:0x0174, B:62:0x01cf, B:64:0x01e5, B:66:0x01ee, B:71:0x021a, B:76:0x025d, B:78:0x0265, B:80:0x026f, B:82:0x027b, B:84:0x0281, B:85:0x02b4, B:87:0x02ba, B:90:0x02c8, B:92:0x02d4, B:93:0x02d9, B:95:0x02e5, B:96:0x02ea, B:98:0x02fa, B:99:0x02ff, B:89:0x02c0, B:73:0x0222, B:75:0x022a, B:69:0x0210, B:59:0x017d, B:61:0x019c), top: B:325:0x0174 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair LIZLLL(android.content.Context r41, X.C19545211Sd r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 1932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11P4.LIZLLL(android.content.Context, X.11Sd, boolean):kotlin.Pair");
    }
}
