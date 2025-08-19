package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Deprecated;

/* renamed from: X.0YEU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YEU {
    public static final /* synthetic */ C0YEU LIZ = new C0YEU();

    @Deprecated(message = "直接使用tabType字段来标识垂搜")
    public static String LIZ(int i) {
        switch (i) {
            case 0:
                return "user";
            case 1:
                return "music";
            case 2:
                return "challenge";
            case 3:
                return "general";
            case 4:
                return UGCMonitor.TYPE_VIDEO;
            case 5:
                return "poi";
            case 6:
            case 8:
            case 16:
            case 18:
            case 20:
            default:
                if (SearchPageConfigSettings.INSTANCE.getIS_OPEN()) {
                    return ISearchService.Companion.LIZ(ISearchService.LIZ).K(i);
                }
                return "general";
            case 7:
                return "goods";
            case 9:
                return "live";
            case 10:
                return "others_homepage";
            case 11:
                return "homepage_fresh_search";
            case 12:
                return "url";
            case 13:
                return "experience";
            case 14:
                return "image";
            case 15:
                return "new_commodity";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "live_commodity";
            case 19:
                return "on_sale";
            case 21:
                return "ecom_content";
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return "ecom_instant";
        }
    }
}
