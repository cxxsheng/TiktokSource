package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.ButtonBuilder;
import com.ss.android.ugc.aweme.local_test.services.IPanelController;
import com.ss.android.ugc.aweme.local_test.services.PanelItemInfo;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203960hKJ {
    public static final boolean LIZ = SearchTool.LJIIJJI();
    public static boolean LIZIZ = C178400fb.LIZ;
    public static boolean LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_search_debug", 1).getBoolean("enable_debug", false);

    public static void LIZ(final FragmentActivity activity) {
        IPanelController searchPanel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((LIZ || C1203120hIx.LIZ) && (searchPanel = LocalTest.get().getSearchPanel()) != null) {
            searchPanel.registerCustomView(activity, new ButtonBuilder() { // from class: X.0hMU
                @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                public final PanelItemInfo initPanelInfo() {
                    return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS857S0100000_26(activity, 773), "展示语音播放测试弹窗", "", "jiangzilai.zilai");
                }
            });
        }
    }
}
