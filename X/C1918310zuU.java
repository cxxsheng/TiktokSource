package X;

import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918310zuU {
    public static void LIZ(boolean z, IPoiLynxKitDelegate iPoiLynxKitDelegate, CubeInternalSchemaModel schemaModel, Map data, Map globalProps) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        if (z) {
            if (iPoiLynxKitDelegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateDataWithGlobalProps$default(iPoiLynxKitDelegate, schemaModel, data, null, globalProps, 4, null);
            }
        } else {
            if (iPoiLynxKitDelegate == null) {
                return;
            }
            iPoiLynxKitDelegate.updateGlobalProps(globalProps, schemaModel);
            IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, schemaModel, data, null, 4, null);
        }
    }
}
