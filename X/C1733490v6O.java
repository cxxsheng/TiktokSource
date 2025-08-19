package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733490v6O {
    @JvmStatic
    public static ReplyKeyboardDialogFragment LIZ(CharSequence charSequence, int i, boolean z, boolean z2, UrlModel urlModel, boolean z3, CharSequence text, String enterFrom, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ReplyKeyboardDialogFragment replyKeyboardDialogFragment = new ReplyKeyboardDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putCharSequence("hint", charSequence);
        bundle.putInt("maxLength", i);
        bundle.putBoolean("showAt", z);
        bundle.putBoolean("showEmojiPanel", z2);
        bundle.putBoolean("isGroupChat", z3);
        bundle.putCharSequence("text", text);
        bundle.putSerializable("avatarString", urlModel);
        bundle.putString("enterFrom", enterFrom);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle.putBoolean("enableRecentEmoji", zBooleanValue);
        replyKeyboardDialogFragment.setArguments(bundle);
        return replyKeyboardDialogFragment;
    }
}
