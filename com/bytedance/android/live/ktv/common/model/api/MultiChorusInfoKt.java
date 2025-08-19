package com.bytedance.android.live.ktv.common.model.api;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiChorusInfoKt {
    public static final List<String> getViceSingerList(MultiChorusInfo multiChorusInfo) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(multiChorusInfo, "<this>");
        List<String> listLIZ = multiChorusInfo.LIZ();
        if (listLIZ == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.remove(multiChorusInfo.getLeadUserIdString());
        return arrayList;
    }
}
