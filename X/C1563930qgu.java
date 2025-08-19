package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.SchemaModel;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563930qgu {
    public static final ConcurrentHashMap<Uri, SchemaModel> LIZ = new ConcurrentHashMap<>();

    public static final SchemaModel LIZ(ISchemaData iSchemaData) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(iSchemaData, "<this>");
        Boolean value = new BooleanParam(iSchemaData, "enable_prefetch", Boolean.FALSE).getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        SchemaModel schemaModel = new SchemaModel(zBooleanValue, iSchemaData.getQueryItems().get("prefetch_business"), iSchemaData);
        schemaModel.setDevMode(Intrinsics.areEqual(iSchemaData.getQueryItems().get("__dev"), ProfileManager.VERSION));
        return schemaModel;
    }
}
