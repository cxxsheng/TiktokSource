package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354610DoW {
    public final List<String> LIZ;
    public final Map<String, String> LIZIZ;
    public final List<String> LIZJ;

    public C354610DoW(List<String> specItemIdList, Map<String, String> specItemIdToNameMap, List<String> otherSpecSelectedItemIdList) {
        Intrinsics.checkNotNullParameter(specItemIdList, "specItemIdList");
        Intrinsics.checkNotNullParameter(specItemIdToNameMap, "specItemIdToNameMap");
        Intrinsics.checkNotNullParameter(otherSpecSelectedItemIdList, "otherSpecSelectedItemIdList");
        this.LIZ = specItemIdList;
        this.LIZIZ = specItemIdToNameMap;
        this.LIZJ = otherSpecSelectedItemIdList;
    }
}
