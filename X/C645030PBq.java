package X;

import com.bytedance.android.livesdk.model.SpatialPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645030PBq {
    public static final C641810Ozg LIZ(SpatialPosition spatialPosition) {
        Intrinsics.checkNotNullParameter(spatialPosition, "<this>");
        return new C641810Ozg(spatialPosition.getX(), spatialPosition.getY(), spatialPosition.getZ());
    }
}
