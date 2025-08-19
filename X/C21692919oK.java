package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.link.settings.TokePrefixBean;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("share_reflow_link_pasteboard_pattern_config")
/* renamed from: X.19oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21692919oK {
    public static final C21692919oK LIZ = new C21692919oK();

    @Group(isDefault = true)
    public static final TokePrefixBean LIZIZ;
    public static TokePrefixBean LIZJ;

    static {
        TokePrefixBean tokePrefixBean = new TokePrefixBean(0, 0, 0, 0, null);
        LIZIZ = tokePrefixBean.copy(1, 1, tokePrefixBean.flight, tokePrefixBean.money, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4, 5, 7, 9, 10, 11, 16, 17, 18, 20, 21, 22, 24, 31, 33, 34, 35, 36, 38, 39, 41, 43, 45, 64, 66, 71}));
    }
}
