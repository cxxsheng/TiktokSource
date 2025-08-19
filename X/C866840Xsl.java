package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Xsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866840Xsl {
    @JvmStatic
    public static final String LIZ(String str, String str2) {
        String schema;
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("to_user_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("keyword", str2);
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.host(SchemaInfo.Host.MICROAPP);
        builder.appId("tt2bdc5d61b4f69b9e");
        builder.startPageAndQuery("pages/index/index", map);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            return "";
        }
        return schema;
    }
}
