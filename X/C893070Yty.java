package X;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893070Yty extends C893060Ytx {
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
    public final Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Map<String, Object> mapLIZIZ = super.LIZIZ(context, dynamicData);
        mapLIZIZ.put("appTheme", "light");
        return mapLIZIZ;
    }
}
