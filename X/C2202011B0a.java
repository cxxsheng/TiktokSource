package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1B0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202011B0a {
    @JvmStatic
    public static final C1B22 LIZIZ(int i) {
        C1B22 c1b22 = new C1B22();
        c1b22.setArguments(LIZ(i));
        PlayletTabDataPreload.LIZ.LJ(c1b22.getArguments(), "fragment_create");
        return c1b22;
    }

    public static Bundle LIZ(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("FullFeedExtensionsFactoryKey", "homepage_playlet_stream");
        bundle.putInt("rank_num", i);
        bundle.putString("tab_name", "短剧");
        bundle.putString("tab_type", "homepage_playlet_stream");
        bundle.putString("enter_way", PlayletTabLogger.LIZ().get("enter_way"));
        return bundle;
    }
}
