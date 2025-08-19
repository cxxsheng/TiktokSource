package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireInfoDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212796189f {
    @JvmStatic
    public static void LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnounceExpireInfoDialog announceExpireInfoDialog = new AnnounceExpireInfoDialog();
            announceExpireInfoDialog.setEnterFromType(i);
            AnnounceExpireInfoDialog.Companion.getClass();
            announceExpireInfoDialog.showNow(supportFragmentManager, AnnounceExpireInfoDialog.TAG);
        }
    }
}
