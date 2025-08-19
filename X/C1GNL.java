package X;

import com.ss.android.ugc.core.fastloader.cache.CacheDataWrap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GNL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNL {
    public static final CacheDataWrap LIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String name = data.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "data.javaClass.name");
        return new CacheDataWrap(System.currentTimeMillis(), data, "", name);
    }
}
