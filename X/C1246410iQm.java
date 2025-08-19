package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246410iQm {
    public static final /* synthetic */ int LIZ = 0;

    public static C805880Vcd LIZ(C775970UPg c775970UPg) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Type[] typeArr;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(c775970UPg.LIZLLL());
        Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "Class.forName(typeInfo.rawTypeName)");
        String strLIZJ = c775970UPg.LIZJ();
        if (strLIZJ != null) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLIZJ);
        } else {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        List<C775970UPg> listLIZ = c775970UPg.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(LIZ((C775970UPg) it.next()));
            }
            Object[] array = arrayList.toArray(new Type[0]);
            if (array != null) {
                typeArr = (Type[]) array;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        } else {
            typeArr = new Type[0];
        }
        return new C805880Vcd(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, typeArr);
    }

    public static Pair LIZIZ(int i, boolean z, String str, C1246460iQr c1246460iQr) {
        boolean z2;
        String strLIZIZ;
        C775970UPg c775970UPgLIZLLL;
        Object objLIZ;
        Object objLIZIZ;
        boolean z3 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleInterceptResult id=");
            sb.append(i);
            sb.append(" returnType is null");
            C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb));
            return null;
        }
        if (i != 102600 && i != 102601) {
            if (Intrinsics.areEqual(str, "void")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleInterceptResult id=");
                sb2.append(i);
                sb2.append(" returnType is void");
                C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb2));
                return new Pair(Boolean.TRUE, null);
            }
            if (c1246460iQr != null) {
                strLIZIZ = c1246460iQr.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (c1246460iQr != null) {
                c775970UPgLIZLLL = c1246460iQr.LIZLLL();
            } else {
                c775970UPgLIZLLL = null;
            }
            if (c1246460iQr != null) {
                objLIZ = c1246460iQr.LIZ();
            } else {
                objLIZ = null;
            }
            if (strLIZIZ == null || StringsKt__StringsKt.isBlank(strLIZIZ)) {
                z3 = true;
            }
            if (!z3) {
                try {
                    if (c775970UPgLIZLLL != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("handleInterceptResult id=");
                        sb3.append(i);
                        sb3.append(" defaultValue=");
                        sb3.append(strLIZIZ);
                        sb3.append(" typeInfo=");
                        sb3.append(c775970UPgLIZLLL);
                        C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb3));
                        if (Intrinsics.areEqual(c775970UPgLIZLLL.LIZLLL(), "null")) {
                            objLIZIZ = null;
                        } else {
                            objLIZIZ = GsonUtils.LIZIZ(strLIZIZ, LIZ(c775970UPgLIZLLL));
                        }
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("handleInterceptResult id=");
                        sb4.append(i);
                        sb4.append(" defaultValue=");
                        sb4.append(strLIZIZ);
                        sb4.append(" returnType=");
                        sb4.append(str);
                        C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb4));
                        objLIZIZ = C1278540jGb.LIZIZ(strLIZIZ, str);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("handleInterceptResult id=");
                    sb5.append(i);
                    sb5.append(" config result=");
                    sb5.append(objLIZIZ);
                    C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb5));
                    return new Pair(Boolean.TRUE, objLIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.hel2.sd.rul1.deg.InterceptUtil", "handleInterceptResult", "java/lang/Exception", ProfileManager.VERSION);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("apiId", String.valueOf(i));
                    linkedHashMap.put("isReflection", String.valueOf(z));
                    C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_intercept_api", linkedHashMap, 17));
                    return null;
                }
            }
            Object objLIZ2 = C1278540jGb.LIZ(objLIZ, str);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("handleInterceptResult id=");
            sb6.append(i);
            sb6.append(" defaultResult=");
            sb6.append(objLIZ);
            sb6.append(" returnType=");
            sb6.append(str);
            sb6.append(" default result=");
            sb6.append(objLIZ2);
            C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb6));
            return new Pair(Boolean.TRUE, objLIZ2);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("handleInterceptResult id=");
        sb7.append(i);
        sb7.append(" ignore because replace parameter");
        C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb7));
        return null;
    }
}
