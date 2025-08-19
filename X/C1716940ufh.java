package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716940ufh {
    public static int LIZJ() {
        if (C568870MCs.LIZ) {
            InputUI.Companion.getClass();
            return LIZ(true);
        }
        return R.drawable.im_selector_bg_input_has_sub_draft_title_chat_full_bg;
    }

    public static int LIZ(boolean z) {
        if (C568870MCs.LIZ && z) {
            return R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full_ref;
        }
        return R.drawable.im_selector_bg_edittext_input_greet_emoji_chat_bg_full;
    }

    public static int LIZIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C568870MCs.LIZ && z) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060eb1);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060eb0);
    }
}
