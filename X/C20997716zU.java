package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20997716zU {
    public final InterfaceC20923716nY LIZ;

    public static boolean LIZIZ() {
        Map<Integer, InterfaceC20998116zY> configs;
        InterfaceC20998016zX interfaceC20998016zXLIZIZ = C21000516zw.LIZ.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC20998016zXLIZIZ, "<this>");
        if ((interfaceC20998016zXLIZIZ.getEnable() && interfaceC20998016zXLIZIZ.getForce() && (configs = interfaceC20998016zXLIZIZ.getConfigs()) != null && (!configs.isEmpty())) || C20884316hC.LIZIZ() || C20884316hC.LIZ()) {
            return true;
        }
        return false;
    }

    public C20997716zU(InterfaceC20923716nY interfaceC20923716nY) {
        this.LIZ = interfaceC20923716nY;
    }

    public static String LJ(String rtcExtInfo) {
        JSONObject jSONObjectOptJSONObject;
        InterfaceC20998116zY interfaceC20998116zYLIZJ;
        Collection<InterfaceC20998116zY> collectionValues;
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        C21000516zw c21000516zw = C21000516zw.LIZ;
        if (!C20997916zW.LIZJ(c21000516zw.LIZIZ()) || !LIZIZ()) {
            return rtcExtInfo;
        }
        try {
            JSONObject jSONObject = new JSONObject(rtcExtInfo);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("live_rtc_video_param");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("rtc_video_param_1v1_client")) != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("width", -1);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("height", -1);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("bitparseLiveRtcOtherrate_kbps", -1);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("bitrate_kbps", -1);
                if (iOptInt > 0 && iOptInt2 > 0 && iOptInt3 > 0 && iOptInt4 > 0) {
                    Map<Integer, InterfaceC20998116zY> configs = c21000516zw.LIZIZ().getConfigs();
                    if (configs != null && (collectionValues = configs.values()) != null) {
                        interfaceC20998116zYLIZJ = LIZJ(iOptInt, CollectionsKt___CollectionsKt.toList(collectionValues), iOptInt2);
                    } else {
                        interfaceC20998116zYLIZJ = null;
                    }
                    if (interfaceC20998116zYLIZJ != null) {
                        jSONObjectOptJSONObject.put("width", interfaceC20998116zYLIZJ.getW());
                        jSONObjectOptJSONObject.put("height", interfaceC20998116zYLIZJ.getH());
                        jSONObjectOptJSONObject.put("bitparseLiveRtcOtherrate_kbps", interfaceC20998116zYLIZJ.getBitrateKbps());
                        jSONObjectOptJSONObject.put("bitrate_kbps", interfaceC20998116zYLIZJ.getBitrateKbps());
                        jSONObjectOptJSONObject2.put("rtc_video_param_1v1_client", jSONObjectOptJSONObject);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("rtc_video_param_1v1_server");
                        if (jSONObjectOptJSONObject3 != null) {
                            jSONObjectOptJSONObject3.put("width", interfaceC20998116zYLIZJ.getW());
                            jSONObjectOptJSONObject3.put("height", interfaceC20998116zYLIZJ.getH());
                            jSONObjectOptJSONObject3.put("bitparseLiveRtcOtherrate_kbps", interfaceC20998116zYLIZJ.getBitrateKbps());
                            jSONObjectOptJSONObject3.put("bitrate_kbps", interfaceC20998116zYLIZJ.getBitrateKbps());
                            jSONObjectOptJSONObject2.put("rtc_video_param_1v1_server", jSONObjectOptJSONObject3);
                        }
                        jSONObject.put("live_rtc_video_param", jSONObjectOptJSONObject2);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.ut.RevLinkParamsAdjuster", "hrtext1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptRtcExt error");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            C21223317um.LIZJ(4, "RevLinkParamsAdjustUtils", StringBuilderCache.release(sb), null);
        }
        return rtcExtInfo;
    }

    public final String LIZLLL(String liveCoreInfo) {
        InterfaceC20998116zY interfaceC20998116zYLIZJ;
        Collection<InterfaceC20998116zY> collectionValues;
        Intrinsics.checkNotNullParameter(liveCoreInfo, "liveCoreInfo");
        C21000516zw c21000516zw = C21000516zw.LIZ;
        if (C20997916zW.LIZIZ(c21000516zw.LIZIZ()) && LIZIZ()) {
            try {
                JSONObject jSONObject = new JSONObject(liveCoreInfo);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("PushBase");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("cap_adapted_width", -1);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("cap_adapted_height", -1);
                    if (iOptInt > 0 && iOptInt2 > 0) {
                        Map<Integer, InterfaceC20998116zY> liveCoreConfigs = c21000516zw.LIZIZ().getLiveCoreConfigs();
                        if (liveCoreConfigs != null && (collectionValues = liveCoreConfigs.values()) != null) {
                            interfaceC20998116zYLIZJ = LIZJ(iOptInt, CollectionsKt___CollectionsKt.toList(collectionValues), iOptInt2);
                        } else {
                            interfaceC20998116zYLIZJ = null;
                        }
                        if (interfaceC20998116zYLIZJ != null) {
                            jSONObjectOptJSONObject.put("cap_adapted_width", interfaceC20998116zYLIZJ.getW());
                            jSONObjectOptJSONObject.put("cap_adapted_height", interfaceC20998116zYLIZJ.getH());
                            jSONObject.put("PushBase", jSONObjectOptJSONObject);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.ut.RevLinkParamsAdjuster", "hlivcorext1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptLiveCoreExt error");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                C21223317um.LIZJ(4, "RevLinkParamsAdjustUtils", StringBuilderCache.release(sb), null);
            }
            return liveCoreInfo;
        }
        return LIZ(liveCoreInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(java.lang.String r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20997716zU.LIZ(java.lang.String):java.lang.String");
    }

    public static InterfaceC20998116zY LIZJ(int i, Collection collection, int i2) {
        InterfaceC20998116zY interfaceC20998116zY = null;
        if (i2 == 0) {
            return null;
        }
        float f = i / i2;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC20998116zY interfaceC20998116zY2 = (InterfaceC20998116zY) it.next();
            if (C20997916zW.LIZLLL(interfaceC20998116zY2) && interfaceC20998116zY2.getW() <= i && interfaceC20998116zY2.getH() <= i2 && interfaceC20998116zY2.getH() != 0 && f == interfaceC20998116zY2.getW() / interfaceC20998116zY2.getH() && (interfaceC20998116zY == null || interfaceC20998116zY.getW() < interfaceC20998116zY2.getW())) {
                interfaceC20998116zY = interfaceC20998116zY2;
            }
        }
        return interfaceC20998116zY;
    }
}
