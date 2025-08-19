package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512070pLG extends SchemaInterceptor {
    public final String LIZ = "AnniePro";

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Boolean value = new BooleanParam(schemaData, "enable_annie_pro", Boolean.FALSE).getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            return true;
        }
        schemaData.addParam("__x_param_annie_pro", new BooleanParam(bool), false);
        String str = schemaData.getQueryItems().get(Constants.APP_ID);
        if (str != null) {
            String path = schemaData.getQueryItems().get("local_host");
            String str2 = schemaData.getQueryItems().get("start_page");
            if (path != null && path.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String strRelease2 = "";
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                if (!StringsKt__StringsKt.isBlank("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/annie/pro/application/")) {
                    if (StringsKt__StringsJVMKt.endsWith$default("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/annie/pro/application/", "/", false, 2, null)) {
                        strRelease2 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/annie/pro/application/";
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/annie/pro/application/");
                        sb2.append('/');
                        strRelease2 = StringBuilderCache.release(sb2);
                    }
                }
                sb.append(strRelease2);
                sb.append(str);
                sb.append(C601502Gc.LIZ(str2));
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                Intrinsics.checkNotNullParameter(path, "path");
                if (!StringsKt__StringsKt.isBlank(path)) {
                    if (StringsKt__StringsJVMKt.endsWith$default(path, "/", false, 2, null)) {
                        path = path.substring(0, path.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(path, "substring(...)");
                    }
                    strRelease2 = path;
                }
                sb3.append(strRelease2);
                sb3.append(C601502Gc.LIZ(str2));
                strRelease = StringBuilderCache.release(sb3);
            }
            schemaData.removeParam("surl");
            schemaData.addParam("url", new UrlParam(Uri.parse(strRelease)), true);
            schemaData.addParam("bdhm_bid", new StringParam(str), true);
            schemaData.addParam("group", new StringParam(str), true);
        }
        return true;
    }
}
