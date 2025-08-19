package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.0g4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155810g4e {
    public static final TransmitHandler LIZJ;
    public static long LIZLLL;
    public static final C1155810g4e LJ = new C1155810g4e();
    public static final List<String> LIZ = new ArrayList();
    public static final List<String> LIZIZ = new ArrayList();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCatBulletOptimizer_<clinit>_bulletOptimizerHandler");
        LIZJ = transmitHandler;
    }

    public static List LIZIZ(JSONArray jSONArray) {
        int length;
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return arrayList;
        }
        int i = 0;
        do {
            String originSchema = jSONArray.optString(i);
            Intrinsics.checkExpressionValueIsNotNull(originSchema, "originSchema");
            if (!StringsKt__StringsKt.isBlank(originSchema)) {
                if (C633902So.LIZIZ(originSchema)) {
                    originSchema = C1155740g4X.LIZIZ(originSchema, null);
                }
                if (!C633902So.LIZIZ(originSchema) && (C1155470g46.LJIIL(originSchema) || C1155470g46.LJIIJJI(originSchema) || C1155470g46.LJII(originSchema))) {
                    String schema = C602202Gj.LIZIZ(originSchema, LuckyCatConfigManager.getInstance().getAppendSchemaParams(originSchema));
                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", schema);
                    Intrinsics.checkExpressionValueIsNotNull(schema, "schema");
                    arrayList.add(schema);
                }
            }
            i++;
        } while (i < length);
        return arrayList;
    }

    public static boolean LIZ(String str, List list, Function1 function1) {
        List<String> listLJ;
        Boolean bool;
        boolean zBooleanValue = true;
        if (list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rules is empty, return true, schema : ");
            sb.append(str);
            C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", StringBuilderCache.release(sb));
            return true;
        }
        String strLJFF = C1155470g46.LJFF(str);
        if (TextUtils.isEmpty(strLJFF)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url is nul, return true, schema : ");
            sb2.append(str);
            C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", StringBuilderCache.release(sb2));
            return true;
        }
        Uri uri = Uri.parse(strLJFF);
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        String path = uri.getPath();
        if (path != null && !StringsKt__StringsKt.isBlank(path)) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C1155870g4k c1155870g4k = (C1155870g4k) next;
                if (c1155870g4k != null && (listLJ = c1155870g4k.LJ()) != null && listLJ.contains(path)) {
                    if (next != null && (bool = (Boolean) function1.invoke(next)) != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                }
            }
            C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "enable: " + zBooleanValue + ", schema: " + str);
            return zBooleanValue;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("path is null or blank, schema : ");
        sb3.append(str);
        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", StringBuilderCache.release(sb3));
        return true;
    }
}
