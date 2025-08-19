package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.search.common.ambient.property.ECPropertyManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174530gYq extends ViewModel {
    public static final SearchHeaderBackgroundConfig e;
    public static final SearchResultBackgroundConfig f;
    public static final SearchBackgroundConfig g;
    public ECPropertyManager a;
    public ECBgScrollHelper b;
    public InterfaceC1174560gYt c;
    public boolean d;

    static {
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = new SearchHeaderBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig = new BackgroundColorConfig();
        backgroundColorConfig.setColor("#FFFFFFFF");
        searchHeaderBackgroundConfig.setBackgroundColorConfigLight(backgroundColorConfig);
        BackgroundColorConfig backgroundColorConfig2 = new BackgroundColorConfig();
        backgroundColorConfig2.setColor("#FFFFFFFF");
        searchHeaderBackgroundConfig.setBackgroundColorConfigDark(backgroundColorConfig2);
        e = searchHeaderBackgroundConfig;
        SearchResultBackgroundConfig searchResultBackgroundConfig = new SearchResultBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig3 = new BackgroundColorConfig();
        backgroundColorConfig3.setColor("#00000000");
        searchResultBackgroundConfig.setBackgroundColorConfigLight(backgroundColorConfig3);
        BackgroundColorConfig backgroundColorConfig4 = new BackgroundColorConfig();
        backgroundColorConfig4.setColor("#00000000");
        searchResultBackgroundConfig.setBackgroundColorConfigDark(backgroundColorConfig4);
        f = searchResultBackgroundConfig;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig2 = new SearchHeaderBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig5 = new BackgroundColorConfig();
        backgroundColorConfig5.setColor("#F3F4F4");
        searchHeaderBackgroundConfig2.setBackgroundColorConfigLight(backgroundColorConfig5);
        BackgroundColorConfig backgroundColorConfig6 = new BackgroundColorConfig();
        backgroundColorConfig6.setColor("#F3F4F4");
        searchHeaderBackgroundConfig2.setBackgroundColorConfigDark(backgroundColorConfig6);
        SearchResultBackgroundConfig searchResultBackgroundConfig2 = new SearchResultBackgroundConfig();
        BackgroundColorConfig backgroundColorConfig7 = new BackgroundColorConfig();
        backgroundColorConfig7.setColor("#F3F4F4");
        searchResultBackgroundConfig2.setBackgroundColorConfigLight(backgroundColorConfig7);
        BackgroundColorConfig backgroundColorConfig8 = new BackgroundColorConfig();
        backgroundColorConfig8.setColor("#F3F4F4");
        searchResultBackgroundConfig2.setBackgroundColorConfigDark(backgroundColorConfig8);
        SearchBackgroundConfig searchBackgroundConfig = new SearchBackgroundConfig();
        searchBackgroundConfig.setSearchHeaderBackgroundConfig(searchHeaderBackgroundConfig2);
        searchBackgroundConfig.setSearchResultBackgroundConfig(searchResultBackgroundConfig2);
        g = searchBackgroundConfig;
    }

    public final void Yk1(int i, String tabType) {
        ECBgScrollHelper eCBgScrollHelper;
        C1174470gYk c1174470gYk;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        ECPropertyManager eCPropertyManager = this.a;
        if (eCPropertyManager != null && (eCBgScrollHelper = eCPropertyManager.b) != null && (c1174470gYk = eCBgScrollHelper.y) != null) {
            c1174470gYk.LIZ(i, 4);
        }
        ECBgScrollHelper eCBgScrollHelper2 = this.b;
        if (eCBgScrollHelper2 != null) {
            eCBgScrollHelper2.gl1(i, tabType);
        }
    }
}
