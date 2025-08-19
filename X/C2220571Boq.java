package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.LinkRuleConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.LinkRules;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@SettingsKey("search_ai_schema_white_list")
/* renamed from: X.1Boq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220571Boq {
    public static final C2220571Boq LIZ = new C2220571Boq();
    public static final LinkRuleConfig LIZIZ;

    static {
        LinkRuleConfig linkRuleConfig = new LinkRuleConfig(true, new LinkRules(CollectionsKt__CollectionsJVMKt.listOf("aweme://lynxview_popup"), CollectionsKt__CollectionsJVMKt.listOf("aweme://webview_popup"), CollectionsKt__CollectionsJVMKt.listOf("url=https%3A%2F%2Fm.baike.com")));
        LinkRuleConfig linkRuleConfig2 = (LinkRuleConfig) SettingsManager.getInstance().getValueSafely("search_ai_schema_white_list", LinkRuleConfig.class, linkRuleConfig);
        if (linkRuleConfig2 != null) {
            linkRuleConfig = linkRuleConfig2;
        }
        LIZIZ = linkRuleConfig;
    }
}
