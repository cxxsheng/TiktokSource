package X;

import X.C826370WNc;
import X.C826380WNd;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0WNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826360WNb extends C0WNY<Map<String, ? extends String>> {
    public final Map LIZIZ(final String str, final String str2, final String str3) {
        final String str4 = "detail";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C826370WNc.LIZ(str));
        sb.append(':');
        sb.append(C826370WNc.LIZ(str2));
        sb.append('_');
        sb.append(C826370WNc.LIZ(str3));
        sb.append(':');
        sb.append(C826370WNc.LIZ("detail"));
        return LIZ(StringBuilderCache.release(sb), new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.ies.ugc.aweme.photos.state.PushRuleMather$match$query$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                Map<String, Map<String, String>> map;
                this.this$0.getClass();
                Map<String, Map<String, Map<String, String>>> mapLIZJ = C826380WNd.LIZIZ.LIZJ();
                String str5 = str;
                String str6 = str2;
                Map<String, String> map2 = null;
                if (mapLIZJ == null) {
                    map = null;
                } else {
                    String strLIZ = C826370WNc.LIZ(str5);
                    String strLIZ2 = C826370WNc.LIZ(str6);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZ);
                    sb2.append(':');
                    sb2.append(strLIZ2);
                    map = mapLIZJ.get(StringBuilderCache.release(sb2));
                    if (map == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strLIZ);
                        sb3.append(":*");
                        map = mapLIZJ.get(StringBuilderCache.release(sb3));
                        if (map == null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("*:");
                            sb4.append(strLIZ2);
                            map = mapLIZJ.get(StringBuilderCache.release(sb4));
                            if (map == null) {
                                map = mapLIZJ.get("*:*");
                            }
                        }
                    }
                }
                Map<String, Map<String, String>> map3 = map;
                String str7 = str3;
                String str8 = str4;
                if (map3 != null) {
                    String strLIZ3 = C826370WNc.LIZ(str7);
                    String strLIZ4 = C826370WNc.LIZ(str8);
                    map2 = map3.get(strLIZ3 + ':' + strLIZ4);
                    if (map2 == null) {
                        map2 = map3.get(strLIZ3 + ":*");
                        if (map2 == null) {
                            map2 = map3.get("*:" + strLIZ4);
                            if (map2 == null) {
                                map2 = map3.get("*:*");
                            }
                        }
                    }
                }
                return map2;
            }
        });
    }
}
