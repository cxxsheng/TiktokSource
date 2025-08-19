package X;

import com.bytedance.android.ug.expore.lowmau.ab.LowMauWidgetAutoInstallExp;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ewG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112170ewG {
    public static String LIZ() {
        return LowMauWidgetAutoInstallExp.LIZ().getWidgetName();
    }

    public static long LIZJ() {
        Keva keva = C1112150ewE.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto_install_widget_install_timestamp_");
        sb.append(LIZ());
        return keva.getLong(StringBuilderCache.release(sb), -1L);
    }

    public static void LJ() {
        CrashlyticsWrapper.log(4, "LowMauWidgetAutoInstall", "tryMarkValidWidget() called");
        Keva keva = C1112150ewE.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto_install_widget_invalid_mask_id_");
        sb.append(LIZ());
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public static List LIZIZ() {
        List listEmptyList;
        Keva keva = C1112150ewE.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto_install_widget_click_timestamp_");
        sb.append(LIZ());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (string == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{','}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(Long.parseLong((String) it.next())));
        }
        return arrayList2;
    }

    public static boolean LIZLLL(long j, List clickTimestampList) {
        Intrinsics.checkNotNullParameter(clickTimestampList, "clickTimestampList");
        int minExistsClickCount = LowMauWidgetAutoInstallExp.LIZ().getMinExistsClickCount();
        long maxIdleExistsDays = LowMauWidgetAutoInstallExp.LIZ().getMaxIdleExistsDays() * 86400000;
        if (clickTimestampList.size() < minExistsClickCount || ((Number) clickTimestampList.get(minExistsClickCount - 1)).longValue() - j > maxIdleExistsDays) {
            return false;
        }
        return true;
    }
}
