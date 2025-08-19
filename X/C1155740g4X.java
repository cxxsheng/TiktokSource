package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.0g4X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155740g4X {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProxySchemaV2_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static String LIZJ(String str, String str2) {
        Uri uri;
        Set<String> queryParameterNames;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (queryParameterNames = (uri = Uri.parse(str2)).getQueryParameterNames()) != null && queryParameterNames.size() != 0) {
            Uri uri2 = Uri.parse(str);
            Set<String> queryParameterNames2 = Uri.parse(str).getQueryParameterNames();
            Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("enable_toast");
            arrayList2.add("fail_tip");
            arrayList2.add("scene_key");
            if (!C633902So.LIZIZ(str)) {
                arrayList2.add("fallback_schema");
            }
            arrayList2.add("ug_activity_id");
            for (String str3 : queryParameterNames) {
                if (!arrayList2.contains(str3)) {
                    String queryParameter = uri.getQueryParameter(str3);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        builderClearQuery.appendQueryParameter(str3, queryParameter);
                        arrayList.add(str3);
                    }
                }
            }
            if (queryParameterNames2 != null && queryParameterNames2.size() > 0) {
                for (String str4 : queryParameterNames2) {
                    String queryParameter2 = uri2.getQueryParameter(str4);
                    if (!arrayList.contains(str4) && !TextUtils.isEmpty(queryParameter2)) {
                        builderClearQuery.appendQueryParameter(str4, queryParameter2);
                    }
                }
            }
            return builderClearQuery.build().toString();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1155740g4X.LIZIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016c  */
    /* JADX WARN: Type inference failed for: r1v34, types: [X.0g4Y, com.bytedance.ug.sdk.luckydog.service.SettingsListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(final android.content.Context r23, java.lang.String r24, X.C1155590g4I r25) {
        /*
            Method dump skipped, instructions count: 1171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1155740g4X.LIZ(android.content.Context, java.lang.String, X.0g4I):java.lang.String");
    }
}
