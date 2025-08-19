package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567460M7h {
    public static final <T extends ViewModel> T LIZ(Context context, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return (T) C1727890uxM.LIZ((FragmentActivity) context).get(clazz);
    }
}
