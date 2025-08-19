package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.PackagesInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526650pim {
    @JvmStatic
    public static final String LIZ(String str) {
        Uri uriBuild = Uri.parse(str);
        if (uriBuild != null) {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            Intrinsics.checkExpressionValueIsNotNull(builderBuildUpon, "uri.buildUpon()");
            if (TextUtils.isEmpty(uriBuild.getQueryParameter("hybrid_sdk_version"))) {
                if (!TextUtils.isEmpty(null)) {
                    builderBuildUpon.appendQueryParameter(Constants.PACKAGE_NAME, null);
                }
                builderBuildUpon.appendQueryParameter("hybrid_sdk_version", "bullet");
                uriBuild = builderBuildUpon.build();
            }
        }
        return String.valueOf(uriBuild);
    }

    @JvmStatic
    public static final Uri LIZJ(Uri uri, String str) {
        if (TextUtils.isEmpty(uri.getQueryParameter("url"))) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkExpressionValueIsNotNull(builderBuildUpon, "uri.buildUpon()");
        builderBuildUpon.clearQuery();
        for (String str2 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str2, "url")) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str2, it.next());
                }
            } else {
                builderBuildUpon.appendQueryParameter(str2, str);
            }
        }
        return builderBuildUpon.build();
    }

    @JvmStatic
    public static final Uri LIZIZ(String str, List<String> list, Bundle bundle, final InterfaceC1526680pip interfaceC1526680pip) {
        final Uri uri = Uri.parse(str);
        SchemaConfig schemaConfig = new SchemaConfig();
        if (list != null) {
            schemaConfig.addInterceptor(new PackagesInterceptor(list));
        }
        if (bundle != null) {
            schemaConfig.addInterceptor(new BundleInterceptor(bundle));
        }
        schemaConfig.addInterceptor(new SchemaInterceptor() { // from class: X.0pin
            /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData r7) {
                /*
                    r6 = this;
                    java.lang.String r1 = r7.getScheme()
                    java.lang.String r0 = "http"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r5 = 1
                    if (r0 != 0) goto L2a
                    java.lang.String r1 = r7.getScheme()
                    java.lang.String r0 = "https"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L2a
                    java.lang.String r4 = r7.getHost()
                    if (r4 == 0) goto L4b
                    r3 = 2
                    r2 = 0
                    java.lang.String r1 = "webview"
                    r0 = 0
                    boolean r0 = kotlin.text.StringsKt.contains$default(r4, r1, r0, r3, r2)
                    if (r0 != r5) goto L4b
                L2a:
                    X.0pip r2 = r1
                    if (r2 == 0) goto L4c
                    android.net.Uri r0 = r2
                    java.lang.String r1 = r0.toString()
                    java.lang.String r0 = "uri.toString()"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    android.os.Bundle r0 = r7.getBundle()
                    android.net.Uri r1 = r2.LIZ(r0, r1)
                    if (r1 == 0) goto L4c
                L43:
                    java.lang.String r0 = "newUri"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    r7.LIZIZ(r1)
                L4b:
                    return r5
                L4c:
                    android.net.Uri r1 = r2
                    goto L43
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1526660pin.convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData):boolean");
            }
        });
        SchemaService companion = SchemaService.Companion.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        companion.generateSchemaDataInCache("Rifle", uri, schemaConfig);
        return uri;
    }
}
