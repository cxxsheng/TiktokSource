package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Deprecated;

/* renamed from: X.0YET, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YET {
    public static final /* synthetic */ C0YET LIZ = new C0YET();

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
                return "general_search";
            case 4:
                return UGCMonitor.TYPE_VIDEO;
            case 5:
                return "poi";
            case 6:
            case 8:
            case 11:
            case 12:
            default:
                if (SearchPageConfigSettings.INSTANCE.getIS_OPEN()) {
                    return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLIL(i);
                }
                return "";
            case 7:
                return "goods";
            case 9:
                return "live";
            case 10:
                return "others_homepage";
            case 13:
                return "experience";
            case 14:
                return "image";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Deprecated(message = "直接使用tabType字段来标识垂搜")
    public static int LIZIZ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -85567126:
                    if (str.equals("experience")) {
                        return 13;
                    }
                    break;
                case -80148248:
                    if (str.equals("general")) {
                        return 3;
                    }
                    break;
                case 111178:
                    if (str.equals("poi")) {
                        return 5;
                    }
                    break;
                case 114586:
                    if (str.equals("tag")) {
                        return 2;
                    }
                    break;
                case 3322092:
                    if (str.equals("live")) {
                        return 9;
                    }
                    break;
                case 3599307:
                    if (str.equals("user")) {
                        return 0;
                    }
                    break;
                case 100313435:
                    if (str.equals("image")) {
                        return 14;
                    }
                    break;
                case 104263205:
                    if (str.equals("music")) {
                        return 1;
                    }
                    break;
                case 112202875:
                    if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                        return 4;
                    }
                    break;
                case 809483594:
                    if (str.equals("others_homepage")) {
                        return 10;
                    }
                    break;
                case 998835423:
                    if (str.equals("general_search")) {
                        return 3;
                    }
                    break;
                case 1528280640:
                    if (str.equals("ecommerce")) {
                        return 7;
                    }
                    break;
            }
        }
        if (SearchPageConfigSettings.INSTANCE.getIS_OPEN()) {
            return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLL(str);
        }
        return -1;
    }
}
