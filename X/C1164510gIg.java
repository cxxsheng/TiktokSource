package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.settings.SearchPageIndexSettings;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164510gIg {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(int i, FragmentActivity fragmentActivity) {
        TabFeedModel tabFeedModelAl1;
        if (i == C1165780gKj.LIZIZ) {
            return "general";
        }
        if (i == C1165780gKj.LIZJ) {
            return UGCMonitor.TYPE_VIDEO;
        }
        if (i == C1165780gKj.LIZLLL) {
            return "user";
        }
        if (i == C1165780gKj.LJFF) {
            return "music";
        }
        if (i == C1165780gKj.LJI) {
            return "tag";
        }
        if (i == C1165780gKj.LJ) {
            return "poi";
        }
        if (i == C1165780gKj.LJII) {
            return "goods";
        }
        if (i == C1165780gKj.LJIIIIZZ) {
            return "live";
        }
        if (!((Boolean) SearchPageIndexSettings.LIZ.getValue()).booleanValue() || fragmentActivity == null || (tabFeedModelAl1 = C1163990gHq.LIZ(fragmentActivity).al1(i)) == null) {
            return null;
        }
        return tabFeedModelAl1.tabType;
    }
}
