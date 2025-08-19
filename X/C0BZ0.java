package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceSequenceTipDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZ0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZ0 {
    @JvmStatic
    public static void LIZ(C0B46 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnounceSequenceTipDialog announceSequenceTipDialog = new AnnounceSequenceTipDialog();
            announceSequenceTipDialog.setEnterFromType(config.LIZIZ);
            AnnounceSequenceTipDialog.Companion.getClass();
            announceSequenceTipDialog.showNow(supportFragmentManager, AnnounceSequenceTipDialog.TAG);
        }
    }
}
