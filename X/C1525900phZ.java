package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0phZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525900phZ extends SchemaInterceptor {
    public final String LIZ;

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return "AnnieXLiteGlobalPropsInterceptor";
    }

    public C1525900phZ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = bid;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        List<? extends String> value = new C1512050pLE(schemaData, "append_global_props", CollectionsKt__CollectionsKt.emptyList()).getValue();
        if (value != null && (!value.isEmpty())) {
            GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
            String str = this.LIZ;
            Uri originUrl = schemaData.getOriginUrl();
            globalPropsHelper.getClass();
            Map mapLJ = GlobalPropsHelper.LJ(originUrl, str, value);
            Uri.Builder builderBuildUpon = schemaData.getOriginUrl().buildUpon();
            builderBuildUpon.appendQueryParameter("appended_global_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLJ)));
            Uri appendedUrl = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(appendedUrl, "appendedUrl");
            schemaData.LIZIZ(appendedUrl);
        }
        return true;
    }
}
