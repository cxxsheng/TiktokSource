package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640810sgu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1641610siC schemaUri) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        ReadOnlyProperty readOnlyProperty = C1640800sgt.LJIIIZ;
        KProperty<?>[] kPropertyArr = C1640800sgt.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[8])).booleanValue()) {
            schemaUri.LIZIZ.remove("enable_dynamic_v8");
        }
        if (((Boolean) C1640800sgt.LJIIJ.getValue(null, kPropertyArr[9])).booleanValue()) {
            schemaUri.LIZIZ("enable_dynamic_v8", ProfileManager.VERSION);
        }
    }
}
