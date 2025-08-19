package X;

import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525890phY {
    public static final LruCache<String, AnnieXWebModel> LIZ = new LruCache<>(10);
    public static final LruCache<String, SchemaModelUnion> LIZIZ = new LruCache<>(10);

    public static AnnieXWebModel LIZJ(Uri schema, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AnnieXWebModel annieXWebModel = LIZ.get(sessionId);
        if (annieXWebModel == null) {
            return LIZ(schema, bid, sessionId);
        }
        return annieXWebModel;
    }

    public static AnnieXWebModel LIZ(Uri uri, String str, String str2) {
        MonitorManager.LIZ.getClass();
        MonitorManager.LJJJJ(str, str2, null);
        AnnieXWebModel annieXWebModelLIZ = new AnnieXWebModelBuilder(null, str, null, 5, null).LIZ(str2, uri, LIZIZ(uri, str, str2), null, true, true, "AnnieXCard");
        LIZ.put(str2, annieXWebModelLIZ);
        return annieXWebModelLIZ;
    }

    public static SchemaModelUnion LIZIZ(Uri schema, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LruCache<String, SchemaModelUnion> lruCache = LIZIZ;
        SchemaModelUnion schemaModelUnion = lruCache.get(sessionId);
        if (schemaModelUnion != null) {
            return schemaModelUnion;
        }
        SchemaService.Companion companion = SchemaService.Companion;
        SchemaService companion2 = companion.getInstance();
        SchemaConfig schemaConfig = new SchemaConfig();
        schemaConfig.addInterceptor(new C1525900phZ(bid));
        schemaConfig.addInterceptor(new C1523340pdR(bid));
        companion2.bindConfig(schema, schemaConfig);
        SchemaModelUnion schemaModelUnion2 = new SchemaModelUnion(companion.getInstance().generateSchemaData(bid, schema, true));
        lruCache.put(sessionId, schemaModelUnion2);
        MonitorManager monitorManager = MonitorManager.LIZ;
        String string = schemaModelUnion2.LIZ.getQueryItems().get("url");
        if (string == null) {
            string = schema.toString();
            Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
        }
        Uri uri = Uri.parse(string);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this.schemaData.qu…_URL]?:schema.toString())");
        monitorManager.getClass();
        MonitorManager.LJJLI(uri, sessionId);
        return schemaModelUnion2;
    }
}
