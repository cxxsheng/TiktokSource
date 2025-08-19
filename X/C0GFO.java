package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GFO {
    public static final SceneParam LIZIZ(AbstractC417120GHb abstractC417120GHb) {
        Intrinsics.checkNotNullParameter(abstractC417120GHb, "<this>");
        return new SceneParam(abstractC417120GHb.LIZ, abstractC417120GHb.LIZIZ, abstractC417120GHb.LIZJ);
    }

    public static final CustomParams LIZ(String str, Map<String, ? extends Serializable> map) {
        boolean zAreEqual;
        if (map != null) {
            zAreEqual = Intrinsics.areEqual(map.get("use_old_interaction"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Map mutableMap = null;
        if (zAreEqual) {
            return null;
        }
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            mutableMap.remove("use_old_interaction");
        }
        return new CustomParams("true", Boolean.FALSE, str, mutableMap, "false", null, null, null);
    }
}
