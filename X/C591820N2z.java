package X;

import com.bytedance.forest.utils.LoaderUtils;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591820N2z {
    public static final C591820N2z LIZ = new C591820N2z();
    public static Map<String, Object> LIZIZ;

    public static String LIZ(Map schemaMap, boolean z, int i, Function0 onFailure) {
        Intrinsics.checkNotNullParameter(schemaMap, "schemaMap");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        String str = "";
        if (z) {
            if (schemaMap.containsKey("product_click") && LoaderUtils.INSTANCE.isNotNullOrEmpty((String) schemaMap.get("product_click"))) {
                String str2 = (String) schemaMap.get("product_click");
                if (str2 != null) {
                    str = str2;
                }
                return new C279260AqH(str, new C279270AqI(i, LIZIZ)).LIZ();
            }
        } else if (schemaMap.containsKey("video_click") && LoaderUtils.INSTANCE.isNotNullOrEmpty("video_click")) {
            String str3 = (String) schemaMap.get("video_click");
            if (str3 != null) {
                str = str3;
            }
            return new C279260AqH(str, new C279270AqI(i, LIZIZ)).LIZ();
        }
        return (String) onFailure.invoke();
    }
}
