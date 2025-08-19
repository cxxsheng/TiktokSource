package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217291BjY {
    public static Keva LIZJ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("novel_reader", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static String LIZ(C2217191BjO catalogData) {
        List<C2217181BjN> listLJ;
        List<C02TU> listLJFF;
        Intrinsics.checkNotNullParameter(catalogData, "catalogData");
        C2217211BjQ c2217211BjQLIZJ = catalogData.LIZJ();
        String strLJIIJ = null;
        if (c2217211BjQLIZJ != null) {
            strLJIIJ = c2217211BjQLIZJ.LJIIJ();
        }
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            return "second";
        }
        C2217211BjQ c2217211BjQLIZJ2 = catalogData.LIZJ();
        if (c2217211BjQLIZJ2 != null && (listLJFF = c2217211BjQLIZJ2.LJFF()) != null && !listLJFF.isEmpty()) {
            return "first_selector";
        }
        C2217211BjQ c2217211BjQLIZJ3 = catalogData.LIZJ();
        if (c2217211BjQLIZJ3 != null && (listLJ = c2217211BjQLIZJ3.LJ()) != null && !listLJ.isEmpty()) {
            return "first_all";
        }
        return "unknown";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2217301BjZ LIZLLL(java.lang.String r6) {
        /*
            X.1BjZ r5 = new X.1BjZ
            r0 = 0
            r5.<init>(r0, r0, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.length()
            if (r0 == 0) goto L66
            com.bytedance.keva.Keva r2 = LIZJ()
            java.lang.String r1 = "chapter_store_data"
            com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
            java.lang.String r0 = r0.tryGetDeviceId()
            java.lang.String r1 = O.O.C(r1, r0, r6)
            java.lang.String r0 = ""
            java.lang.String r6 = r2.getString(r1, r0)
            if (r6 == 0) goto L60
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L41
            if (r0 != 0) goto L60
            X.1BaK r0 = new X.1BaK     // Catch: java.lang.Exception -> L41
            r0.<init>()     // Catch: java.lang.Exception -> L41
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L41
            java.lang.Object r0 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L41
            goto L61
        L41:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bul.nov.sea187"
            java.lang.String r0 = "gloccha5sto1d"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<X.1BjZ> r0 = X.C2217301BjZ.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r6)
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L60:
            r0 = 0
        L61:
            X.1BjZ r0 = (X.C2217301BjZ) r0
            if (r0 == 0) goto L66
            return r0
        L66:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2217291BjY.LIZLLL(java.lang.String):X.1BjZ");
    }

    public static boolean LIZIZ(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                Uri uri = Uri.parse(str);
                Uri uri2 = Uri.parse(str2);
                if (uri.getPath() == null && uri2.getPath() == null) {
                    return Intrinsics.areEqual(uri.getHost(), uri2.getHost());
                }
                if (uri.getPath() == null && uri2.getPath() != null) {
                    return false;
                }
                if ((uri.getPath() != null && uri2.getPath() == null) || !Intrinsics.areEqual(uri.getHost(), uri2.getHost())) {
                    return false;
                }
                if (!Intrinsics.areEqual(uri.getPath(), uri2.getPath())) {
                    if (!Intrinsics.areEqual(uri.getPath(), uri2.getPath() + '/')) {
                        if (!Intrinsics.areEqual(uri2.getPath(), uri.getPath() + '/')) {
                            return false;
                        }
                    }
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.nov.sea187", "compareUrlWithoutQuery", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
