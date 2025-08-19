package X;

import com.GlobalProxyLancet;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrApiUtilsKt;
import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0xNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821040xNb {
    public static final C1821040xNb LIZ = new C1821040xNb();

    public static void LIZIZ(C1821040xNb c1821040xNb, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        c1821040xNb.getClass();
        JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject4 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        IXQAppLogApi iXQAppLogApiLIZ = XrApiUtilsKt.LIZ();
        if (iXQAppLogApiLIZ != null) {
            iXQAppLogApiLIZ.onEventV3(str, jSONObject);
        }
        C1825070xU6.LIZ().LIZLLL(str, jSONObject2, null, jSONObject3);
        C1825070xU6.LIZ().LIZJ(str, jSONObject2, null, jSONObject4);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key->");
        sb.append(str);
        sb.append(',');
        sb.append(jSONObject);
        xrRtcLogger.LJI("InteractionMonitorHelper", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0142 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0149 A[Catch: JSONException -> 0x0153, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b9 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c4 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e5 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011a A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121 A[Catch: JSONException -> 0x0153, TryCatch #0 {JSONException -> 0x0153, blocks: (B:73:0x00b0, B:75:0x00b9, B:77:0x00c4, B:79:0x00cf, B:81:0x00da, B:83:0x00e5, B:85:0x00ec, B:87:0x00f3, B:89:0x00fe, B:91:0x0105, B:93:0x010c, B:95:0x0113, B:97:0x011a, B:99:0x0121, B:101:0x012c, B:103:0x0137, B:105:0x0142, B:107:0x0149), top: B:114:0x00b0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1821040xNb r13, java.lang.String r14, java.lang.Long r15, java.lang.Integer r16, java.lang.Integer r17, java.lang.Long r18, java.lang.Integer r19, java.lang.String r20, java.lang.String r21, java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Long r28, java.lang.Integer r29, java.lang.Integer r30, java.lang.String r31, java.lang.Long r32, int r33) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821040xNb.LIZ(X.0xNb, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.Long, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Long, int):void");
    }
}
