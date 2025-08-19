package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155860g4j {
    public static List<String> LIZ;

    public static String LIZ(String str) {
        if (!C1155470g46.LJII(str)) {
            return str;
        }
        Uri uriBuild = Uri.parse(str);
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_sec_link_bullet_web");
        if ((objLJIIJ instanceof Boolean) && ((Boolean) objLJIIJ).booleanValue() && uriBuild.getQueryParameter("sec_link_scene") == null) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("sec_link_scene", "luckycat").build();
        }
        String string = uriBuild.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        return string;
    }

    public static String LIZIZ(String str) {
        boolean zBooleanValue;
        try {
            String strLIZ = LIZ(str);
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "enable_add_schema_params_by_host");
            if (objLJIIJ instanceof Boolean) {
                zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                String strLIZIZ = C602202Gj.LIZIZ(strLIZ, LuckyCatConfigManager.getInstance().getAppendSchemaParams(strLIZ));
                Intrinsics.checkExpressionValueIsNotNull(strLIZIZ, "UrlUtils.appendQueryPara…tAppendSchemaParams(url))");
                strLIZ = strLIZIZ;
            }
            str = LIZLLL(strLIZ);
            return LIZJ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.ParamsHandleManager", "h", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1160410gC4.LIZJ("ParamsHandleManager", thM1869exceptionOrNullimpl.getMessage());
            }
            return str;
        }
    }

    public static String LIZJ(String str) {
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        List<C1155870g4k> abRules = luckyCatSettingsManger.LJIIIIZZ();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJFF = C1155470g46.LJFF(str);
        if (!CollectionUtils.isEmpty(abRules) && !TextUtils.isEmpty(strLJFF)) {
            Intrinsics.checkExpressionValueIsNotNull(abRules, "abRules");
            String strLIZLLL = str;
            for (C1155870g4k c1155870g4k : abRules) {
                List<String> listLJ = c1155870g4k.LJ();
                if (listLJ != null) {
                    Uri uri = Uri.parse(strLJFF);
                    Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(sUrl)");
                    if (CollectionsKt___CollectionsKt.contains(listLJ, uri.getPath())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the final url before remove");
                        sb.append(str);
                        StringBuilderCache.release(sb);
                        Boolean boolLIZIZ = c1155870g4k.LIZIZ();
                        Boolean bool = Boolean.FALSE;
                        if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                            arrayList.add("enable_prefetch");
                            linkedHashMap.put("disable_prefetch", ProfileManager.VERSION);
                        }
                        if (Intrinsics.areEqual(c1155870g4k.LIZ(), bool)) {
                            arrayList.add("enable_code_cache");
                        }
                        strLIZLLL = C602202Gj.LIZLLL(C602202Gj.LIZIZ(str, linkedHashMap), arrayList);
                        Intrinsics.checkExpressionValueIsNotNull(strLIZLLL, "UrlUtils.removeQueryPara…ist\n                    )");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("the final url after remove");
                        sb2.append(strLIZLLL);
                        StringBuilderCache.release(sb2);
                    }
                }
            }
            return strLIZLLL;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.String r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1155860g4j.LIZLLL(java.lang.String):java.lang.String");
    }
}
