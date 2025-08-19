package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AcbAnnounceDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C188Y {
    public static void LIZ(C188V config) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context != null && (context instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AcbAnnounceDialog acbAnnounceDialog = new AcbAnnounceDialog();
            acbAnnounceDialog.config = config;
            acbAnnounceDialog.showNow(supportFragmentManager, "AnnounceAcbChooseDialog");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create AnnounceAcbChooseDialog, invalid context: ");
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.e("AnnounceAcbChooseDialog", StringBuilderCache.release(sb));
    }
}
