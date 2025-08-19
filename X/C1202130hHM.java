package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202130hHM {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_ai_search", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static InputMode LIZ() {
        int i = LIZIZ().getInt("input_mode", InputMode.UNDEFINE.getValue());
        for (InputMode inputMode : InputMode.values()) {
            if (i == inputMode.getValue()) {
                return inputMode;
            }
        }
        return InputMode.MANUAL;
    }
}
