package X;

import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyNameValuePair;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4G {
    public static void LIZ(List list, Map param) {
        List<NearbyNameValuePair> mutableList;
        Intrinsics.checkNotNullParameter(param, "param");
        if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            for (NearbyNameValuePair nearbyNameValuePair : mutableList) {
                String name = nearbyNameValuePair.getName();
                if (name != null) {
                    Map<String, Boolean> map = NearbyMultiPoiDetailCardModulePresenter.P0;
                    if (map.containsKey(name)) {
                        if (Intrinsics.areEqual(map.get(name), Boolean.TRUE)) {
                            ((HashMap) param).put(name, nearbyNameValuePair.getValue());
                        }
                    } else {
                        ((HashMap) param).put(name, nearbyNameValuePair.getValue());
                    }
                }
            }
        }
    }
}
