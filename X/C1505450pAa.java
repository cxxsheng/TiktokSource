package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505450pAa {
    @JvmStatic
    public static final Map LIZ(String str) {
        Object[] objArr;
        boolean zAreEqual = Intrinsics.areEqual(PermissionGroup.PUBLIC.toString(), str);
        List list = null;
        if (zAreEqual) {
            Object value = SettingsManager.getInstance().getValue("aweme_appinfo_safehost_fields", String[].class);
            if ((value instanceof String[]) && (objArr = (Object[]) value) != null) {
                list = ArraysKt___ArraysKt.toList(objArr);
            }
        }
        Map<String, String> mapLIZ = C1551980qNd.LIZ(list);
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getAppInfo(...)");
        return mapLIZ;
    }
}
