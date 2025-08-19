package X;

import com.bytedance.android.goldboxentrance.api.EntranceResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHM {
    public static final C0AHN LIZ(EntranceResult entranceResult) {
        Intrinsics.checkNotNullParameter(entranceResult, "<this>");
        return new C0AHN(entranceResult.url, entranceResult.items, entranceResult.alienRules);
    }
}
