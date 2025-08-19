package X;

import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hHK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202110hHK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String buttonPosition, String str, Boolean bool, Map map) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
        aiInputButtonShowEvent.LJLJLLL(buttonPosition);
        aiInputButtonShowEvent.LJLL("douyin_ai_think");
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        aiInputButtonShowEvent.LJLJLJ(SearchAiDeepThinkConfigSettings.LIZ().LJI());
        aiInputButtonShowEvent.LJLJL(bool);
        aiInputButtonShowEvent.LJJIJIIJI(str);
        aiInputButtonShowEvent.LJJIIZ(map);
        aiInputButtonShowEvent.post();
    }

    public static void LJFF(String buttonPosition, String str, Boolean bool, Map map) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
        aiInputButtonShowEvent.LJLJLLL(buttonPosition);
        aiInputButtonShowEvent.LJLL("network_mode_panel");
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        aiInputButtonShowEvent.LJLJLJ(SearchAiDeepThinkConfigSettings.LIZ().LJI());
        aiInputButtonShowEvent.LJLJL(bool);
        aiInputButtonShowEvent.LJJIJIIJI(str);
        aiInputButtonShowEvent.LJJIIZ(map);
        aiInputButtonShowEvent.post();
    }

    public static void LIZ(String buttonPosition, String buttonType, Boolean bool, Map map, String str) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
        aiInputButtonClickEvent.LJLJLLL(buttonPosition);
        aiInputButtonClickEvent.LJLL(buttonType);
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        aiInputButtonClickEvent.LJLJLJ(SearchAiDeepThinkConfigSettings.LIZ().LJI());
        aiInputButtonClickEvent.LJLJL(bool);
        aiInputButtonClickEvent.LJJIJIIJI(str);
        aiInputButtonClickEvent.LJJIIZ(map);
        aiInputButtonClickEvent.post();
    }

    public static void LIZIZ(String buttonPosition, String str, Boolean bool, Map map, String str2) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
        aiInputButtonClickEvent.LJLJLLL(buttonPosition);
        aiInputButtonClickEvent.LJLL("network_mode");
        aiInputButtonClickEvent.LJJI("sub_button_type", str);
        Intrinsics.checkNotNull(aiInputButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        aiInputButtonClickEvent.LJLJLJ(SearchAiDeepThinkConfigSettings.LIZ().LJI());
        aiInputButtonClickEvent.LJLJL(bool);
        aiInputButtonClickEvent.LJJIJIIJI(str2);
        aiInputButtonClickEvent.LJJIIZ(map);
        aiInputButtonClickEvent.post();
    }

    public static void LIZJ(String buttonPosition, String str, Boolean bool, Map map, String str2) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
        aiInputButtonClickEvent.LJLJLLL(buttonPosition);
        aiInputButtonClickEvent.LJLL("network_mode_panel");
        aiInputButtonClickEvent.LJJI("sub_button_type", str);
        Intrinsics.checkNotNull(aiInputButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        aiInputButtonClickEvent.LJLJLJ(SearchAiDeepThinkConfigSettings.LIZ().LJI());
        aiInputButtonClickEvent.LJLJL(bool);
        aiInputButtonClickEvent.LJJIJIIJI(str2);
        aiInputButtonClickEvent.LJJIIZ(map);
        aiInputButtonClickEvent.post();
    }

    public static void LJ(String buttonPosition, String str, Boolean bool, Map map, String str2) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
        aiInputButtonShowEvent.LJLJLLL(buttonPosition);
        aiInputButtonShowEvent.LJLL("network_mode");
        aiInputButtonShowEvent.LJJI("sub_button_type", str);
        Intrinsics.checkNotNull(aiInputButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        aiInputButtonShowEvent.LJLJLJ(SearchAiDeepThinkConfigSettings.LIZ().LJI());
        aiInputButtonShowEvent.LJLJL(bool);
        aiInputButtonShowEvent.LJJIJIIJI(str2);
        aiInputButtonShowEvent.LJJIIZ(map);
        aiInputButtonShowEvent.post();
    }
}
