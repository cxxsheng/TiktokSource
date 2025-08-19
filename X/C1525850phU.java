package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525850phU {
    public static final String LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "a_surl");
            if (strSafeGetQueryParameter == null) {
                String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "surl");
                if (strSafeGetQueryParameter2 == null) {
                    return ExtKt.safeGetQueryParameter(uri, "url");
                }
                return strSafeGetQueryParameter2;
            }
            return strSafeGetQueryParameter;
        }
        return uri.toString();
    }

    public static final boolean LIZJ(SchemaModelUnion schemaModelUnion) {
        BDXWebKitModel bDXWebKitModel;
        ISchemaModel kitModel = null;
        if (schemaModelUnion != null) {
            kitModel = schemaModelUnion.getKitModel();
        }
        if ((kitModel instanceof BDXWebKitModel) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null) {
            BooleanParam booleanParam = bDXWebKitModel.LJIJJ;
            if (booleanParam != null) {
                Boolean value = booleanParam.getValue();
                if (value != null) {
                    return value.booleanValue();
                }
                return true;
            }
            Intrinsics.throwUninitializedPropertyAccessException("compactMode");
            return true;
        }
        return true;
    }

    public static final String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String strLIZIZ = LIZIZ(uri);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        if (strLIZIZ.length() == 0) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
            String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "bundle");
            if (strSafeGetQueryParameter != null && strSafeGetQueryParameter.length() != 0 && strSafeGetQueryParameter2 != null && strSafeGetQueryParameter2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSafeGetQueryParameter);
                sb.append('_');
                sb.append(strSafeGetQueryParameter2);
                return StringBuilderCache.release(sb);
            }
            if (strLIZIZ.length() == 0) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "this.toString()");
                return string;
            }
            return strLIZIZ;
        }
        String string2 = Uri.parse(strLIZIZ).buildUpon().clearQuery().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "parse(result).buildUpon().clearQuery().toString()");
        return string2;
    }
}
