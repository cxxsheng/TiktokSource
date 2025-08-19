package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceRepeatWeekChooseDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212772188h {
    @JvmStatic
    public static void LIZ(C212773188i config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            new AnnounceRepeatWeekChooseDialog().showNow(supportFragmentManager, "AnnounceRepeatWeekChooseDialogOpt");
        }
    }
}
