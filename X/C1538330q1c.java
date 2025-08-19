package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.container.dialog.AnnieDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538330q1c {
    public static C1538320q1b LIZ;
    public static volatile boolean LIZIZ;
    public static volatile AnnieDialog LIZJ;

    public static FragmentActivity LIZ(Context context, C1538380q1h c1538380q1h) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "wrapper.baseContext");
            return LIZ(baseContext, c1538380q1h);
        }
        c1538380q1h.LIZLLL.LIZ("AnnieInner", "get context error, context is not excepted type or null");
        return null;
    }
}
