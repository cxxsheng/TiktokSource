package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903000zVn {
    public static String LIZ(PoiBundle poiBundle) {
        Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(poiBundle.poiId);
        sb.append(poiBundle.enterMethod);
        sb.append(poiBundle.previousEnterFrom);
        return StringBuilderCache.release(sb);
    }
}
