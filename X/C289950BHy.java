package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289950BHy {
    public static final /* synthetic */ int LIZ = 0;

    public static C289940BHx LIZ(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj instanceof Context) {
            return new C289940BHx((Context) obj, name);
        }
        throw new IllegalArgumentException("must parse context arguement in Settings!");
    }
}
