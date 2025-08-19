package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.dialog.PosterGenerateDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445590nc2 {
    public static void LIZ(Context context, C1410530mhU posterInfo) {
        Intrinsics.checkNotNullParameter(posterInfo, "posterInfo");
        if (context != null && (context instanceof FragmentActivity)) {
            PosterGenerateDialog posterGenerateDialog = new PosterGenerateDialog();
            posterGenerateDialog.posterInfo = posterInfo;
            posterGenerateDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "PosterGenerateDialog");
        }
    }
}
