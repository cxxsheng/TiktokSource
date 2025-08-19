package X;

import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8203032g extends C03O2 {
    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry entry : mapLIZIZ.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8203032g(String scene) {
        super(scene, CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}
