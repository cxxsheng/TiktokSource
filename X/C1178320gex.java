package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178320gex extends ViewModel {
    public final Map<String, Map<String, String>> a = Collections.synchronizedMap(new LinkedHashMap());

    public final void Yk1(IconInfo iconInfo) {
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        if (iconInfo.getTabType() == null) {
            return;
        }
        Map<String, Map<String, String>> tabGuideExtraMap = this.a;
        Intrinsics.checkNotNullExpressionValue(tabGuideExtraMap, "tabGuideExtraMap");
        tabGuideExtraMap.put(iconInfo.getTabType(), iconInfo.getTabGuideExtra());
    }
}
