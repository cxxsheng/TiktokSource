package X;

import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418870GNu {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;
    public final List<C0GPW> LIZJ;
    public boolean LIZLLL;
    public AIGCCoreMobParams LJ;

    public C418870GNu() {
        this(null);
    }

    public C418870GNu(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<C0GPW> aigcSceneList = CollectionsKt__CollectionsKt.mutableListOf(C418890GNw.LIZIZ);
        Intrinsics.checkNotNullParameter(aigcSceneList, "aigcSceneList");
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap2;
        this.LIZJ = aigcSceneList;
        this.LIZLLL = false;
        this.LJ = null;
    }
}
