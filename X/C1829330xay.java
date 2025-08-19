package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.sdk.share.token.TextTokenDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829330xay {
    @JvmStatic
    public static TextTokenDialogFragment LIZ(TextTokenDialogFragment.EnterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle bundle = new Bundle();
        bundle.putSerializable("params", params);
        TextTokenDialogFragment textTokenDialogFragment = new TextTokenDialogFragment();
        textTokenDialogFragment.setArguments(bundle);
        return textTokenDialogFragment;
    }
}
