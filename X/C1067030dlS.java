package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067030dlS {
    public static void LIZ(SharePackage sharePackage, Map eventMap) {
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"poi_inner_poi_enter_page", "poi_inner_poi_enter_method", "poi_inner_personal_enter_page", "poi_inner_personal_enter_method"})) {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(str)) != null && StringExtKt.isNotNullOrEmpty(string)) {
                eventMap.put(str, string);
            }
        }
    }
}
