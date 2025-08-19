package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx.DynamicDocumentModuleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModuleConfig;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901110ZGo {
    public static final /* synthetic */ int LIZ = 0;

    public static C0Z2H LIZ(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C0Z2H c0z2h = new C0Z2H(tabType);
        c0z2h.LIZJ = tabType;
        c0z2h.LIZLLL = tabType;
        c0z2h.LJFF = "search_result";
        CardConfig cardConfig = new CardConfig();
        cardConfig.setEnableAmbient(false);
        c0z2h.LJIIIIZZ = cardConfig;
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = new DynamicDocumentModuleConfig(true, true, null, null, null, false, true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("DynamicDocumentConfig", "", null));
        Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
        String str = c0z2h.LIZ;
        Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C0ZHG c0zhg = (C0ZHG) linkedHashMap.get(str);
        if (c0zhg == null) {
            c0zhg = new C0ZHG();
            map2.put(str, c0zhg);
        }
        c0zhg.LIZ("DynamicDocumentConfig", dynamicDocumentModuleConfig);
        FeedViewConfig feedViewConfig = new FeedViewConfig();
        Boolean bool = Boolean.TRUE;
        feedViewConfig.setDisableFooter(bool);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("feed_view", tabType, null));
        String str2 = c0z2h.LIZ;
        C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str2);
        if (c0zhg2 == null) {
            c0zhg2 = new C0ZHG();
            map2.put(str2, c0zhg2);
        }
        c0zhg2.LIZ("feed_view", feedViewConfig);
        c0z2h.LIZ("LynxEnvModule", "");
        SearchWebViewModuleConfig searchWebViewModuleConfig = new SearchWebViewModuleConfig();
        searchWebViewModuleConfig.setHandleScrollConflict(bool);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("WebViewModule", "general", null));
        String str3 = c0z2h.LIZ;
        C0ZHG c0zhg3 = (C0ZHG) linkedHashMap.get(str3);
        if (c0zhg3 == null) {
            c0zhg3 = new C0ZHG();
            map2.put(str3, c0zhg3);
        }
        c0zhg3.LIZ("WebViewModule", searchWebViewModuleConfig);
        if (SearchAbstractPanelVlmExp.LIZ()) {
            c0z2h.LIZ("search_abstract_panel", "general_abstract");
        }
        return c0z2h;
    }
}
