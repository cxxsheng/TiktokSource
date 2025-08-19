package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.share.sharelist.fetch.GetShareListResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856490yIm {
    public static GetShareListResponse LIZ;
    public static final ConcurrentHashMap<String, C1856530yIq> LIZIZ = new ConcurrentHashMap<>();
    public static Long LIZJ;
    public static ConcurrentHashMap<String, Long> LIZLLL;
    public static ConcurrentHashMap<String, Integer> LJ;
    public static Keva LJFF;

    public static Keva LIZJ() {
        IMKevaConfig.Companion.getClass();
        Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
        Keva keva = LJFF;
        if (keva != null && keva.hashCode() == uidKeva.hashCode()) {
            return uidKeva;
        }
        LIZ = null;
        LIZIZ.clear();
        LIZJ = null;
        LIZLLL = null;
        LJ = null;
        LJFF = uidKeva;
        return uidKeva;
    }

    public static GetShareListResponse LIZIZ() {
        GetShareListResponse getShareListResponse = LIZ;
        if (getShareListResponse != null) {
            return getShareListResponse;
        }
        Keva kevaLIZJ = LIZJ();
        GetShareListResponse getShareListResponse2 = null;
        objFromJson = null;
        objFromJson = null;
        Object objFromJson = null;
        if (kevaLIZJ != null) {
            String string = kevaLIZJ.getString("im_share_contact_list_response", "");
            if (string != null) {
                try {
                    if (!StringsKt__StringsKt.isBlank(string)) {
                        objFromJson = GsonUtil.getGson().fromJson(string, new TypeToken<GetShareListResponse>() { // from class: X.0yIo
                        }.getType());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.sharelist.dat.IMShareStore", "getShareListResponse", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("CommonKevaUtils", O.C("can not read or parse data to GetShareListResponse, content=", string), e);
                }
            }
            getShareListResponse2 = (GetShareListResponse) objFromJson;
        }
        LIZ = getShareListResponse2;
        return getShareListResponse2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1856530yIq LIZ(java.lang.String r7) {
        /*
            java.lang.String r0 = "sourceKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "im_share_contact_list_"
            java.lang.String r5 = O.O.C(r0, r7)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yIq> r1 = X.C1856490yIm.LIZIZ
            boolean r0 = r1.containsKey(r5)
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.get(r5)
            X.0yIq r0 = (X.C1856530yIq) r0
            return r0
        L1a:
            com.bytedance.keva.Keva r1 = LIZJ()
            r7 = 0
            if (r1 == 0) goto L6b
            java.lang.String r0 = ""
            java.lang.String r6 = r1.getString(r5, r0)
            if (r6 == 0) goto L60
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L41
            if (r0 != 0) goto L60
            X.0yIn r0 = new X.0yIn     // Catch: java.lang.Exception -> L41
            r0.<init>()     // Catch: java.lang.Exception -> L41
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L41
            java.lang.Object r1 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L41
            goto L61
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sha.sharelist.dat.IMShareStore"
            java.lang.String r2 = "gshd"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<X.0yIq> r0 = X.C1856530yIq.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r6)
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L60:
            r1 = r7
        L61:
            X.0yIq r1 = (X.C1856530yIq) r1
            if (r1 == 0) goto L6b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yIq> r0 = X.C1856490yIm.LIZIZ
            r0.put(r5, r1)
            return r1
        L6b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1856490yIm.LIZ(java.lang.String):X.0yIq");
    }

    public static void LJ(String sourceKey, C1856530yIq data) {
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        Intrinsics.checkNotNullParameter(data, "data");
        String strC = O.C("im_share_contact_list_", sourceKey);
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            try {
                kevaLIZJ.storeString(strC, GsonUtil.toJson(data));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.sharelist.dat.IMShareStore", "updateShareData", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("CommonKevaUtils", O.C("can storeGsonObject ", C1856530yIq.class.getSimpleName(), ", key=", strC), e);
            }
        }
        LIZIZ.put(strC, data);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r11, java.lang.String r12) {
        /*
            java.lang.String r0 = "sourceKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = X.C1856490yIm.LJ
            java.lang.String r4 = "CommonKevaUtils"
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "updateContactDataRetryTimes"
            java.lang.String r2 = "c.s.a.u.aw.i.sha.sharelist.dat.IMShareStore"
            java.lang.String r3 = "im_share_contact_data_retry_times"
            if (r0 != 0) goto L5c
            com.bytedance.keva.Keva r1 = LIZJ()
            if (r1 == 0) goto L55
            java.lang.String r0 = ""
            java.lang.String r10 = r1.getString(r3, r0)
            if (r10 == 0) goto L50
            boolean r0 = kotlin.text.StringsKt.isBlank(r10)     // Catch: java.lang.Exception -> L3b
            if (r0 != 0) goto L50
            X.01nu r0 = new X.01nu     // Catch: java.lang.Exception -> L3b
            r0.<init>()     // Catch: java.lang.Exception -> L3b
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L3b
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L3b
            java.lang.Object r0 = r1.fromJson(r10, r0)     // Catch: java.lang.Exception -> L3b
            goto L51
        L3b:
            r9 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r2, r5, r6, r7)
            java.lang.String r8 = "can not read or parse data to "
            java.lang.Class<java.util.concurrent.ConcurrentHashMap> r0 = java.util.concurrent.ConcurrentHashMap.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r0 = O.O.C(r8, r1, r0, r10)
            com.ss.android.agilelogger.ALog.w(r4, r0, r9)
        L50:
            r0 = 0
        L51:
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            if (r0 != 0) goto L5a
        L55:
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
        L5a:
            X.C1856490yIm.LJ = r0
        L5c:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r1 = X.C1856490yIm.LJ
            if (r1 == 0) goto L67
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1.put(r12, r0)
        L67:
            com.bytedance.keva.Keva r1 = LIZJ()
            if (r1 == 0) goto L92
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = X.C1856490yIm.LJ
            if (r0 != 0) goto L75
            r1.erase(r3)     // Catch: java.lang.Exception -> L7d
            return
        L75:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)     // Catch: java.lang.Exception -> L7d
            r1.storeString(r3, r0)     // Catch: java.lang.Exception -> L7d
            return
        L7d:
            r3 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r5, r6, r7)
            java.lang.String r2 = "can storeGsonObject "
            java.lang.Class<java.util.concurrent.ConcurrentHashMap> r0 = java.util.concurrent.ConcurrentHashMap.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", key=im_share_contact_data_retry_times"
            java.lang.String r0 = O.O.C(r2, r1, r0)
            com.ss.android.agilelogger.ALog.w(r4, r0, r3)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1856490yIm.LIZLLL(int, java.lang.String):void");
    }
}
