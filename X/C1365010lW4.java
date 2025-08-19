package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.0lW4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365010lW4 {
    public static boolean LIZ(Context context, String str) {
        if (!(context instanceof FragmentActivity)) {
            return true;
        }
        return !TextUtils.equals(C21626919dg.Yk1((FragmentActivity) context).getEventType(), str);
    }
}
