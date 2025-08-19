package X;

import android.os.Bundle;
import com.bytedance.android.xr.business.chat.view.XrBottomDialogFragment;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828010xYq {
    @JvmStatic
    public static XrBottomDialogFragment LIZ(CharSequence charSequence, int i, String text, ArrayList msgList) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        XrBottomDialogFragment xrBottomDialogFragment = new XrBottomDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putCharSequence("hint", charSequence);
        bundle.putInt("maxLength", i);
        bundle.putString("text", text);
        bundle.putParcelableArrayList("msgList", msgList);
        xrBottomDialogFragment.setArguments(bundle);
        return xrBottomDialogFragment;
    }
}
