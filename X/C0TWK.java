package X;

import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.reflect.KMutableProperty0;

/* renamed from: X.0TWK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWK {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static C0TWT LIZ(KMutableProperty0 pathProperty, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(pathProperty, "pathProperty");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        return new C0TWT((String) pathProperty.get(), null, resourceType, false, new ALambdaS902S0100000_18(pathProperty, (KMutableProperty0<String>) 31));
    }

    @JvmStatic
    public static C0TWU LIZIZ(MutablePropertyReference0Impl pathProperty, DraftResourceType resourceType) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(pathProperty, "pathProperty");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Object[] objArr = (Object[]) pathProperty.get();
        if (objArr == null || (listEmptyList = ArraysKt___ArraysKt.toList(objArr)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0TWU(listEmptyList, null, resourceType, false, new ALambdaS902S0100000_18((KMutableProperty0) pathProperty, (KMutableProperty0<String>) 32));
    }

    @JvmStatic
    public static C0TWT LIZJ(String str, String str2, DraftResourceType resourceType, Function1 onSavedCallback) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(onSavedCallback, "onSavedCallback");
        return new C0TWT(str, str2, resourceType, false, onSavedCallback);
    }

    @JvmStatic
    public static C0TWT LJ(MutablePropertyReference0Impl pathProperty, String str, DraftResourceType resourceType, boolean z) {
        Intrinsics.checkNotNullParameter(pathProperty, "pathProperty");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        return new C0TWT((String) pathProperty.get(), str, resourceType, z, new ALambdaS902S0100000_18((KMutableProperty0) pathProperty, (KMutableProperty0<String>) 33));
    }

    @JvmStatic
    public static C0TWU LIZLLL(List oldPaths, List list, DraftResourceType resourceType, boolean z, Function1 onSavedCallback) {
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(onSavedCallback, "onSavedCallback");
        return new C0TWU(oldPaths, list, resourceType, z, onSavedCallback);
    }
}
