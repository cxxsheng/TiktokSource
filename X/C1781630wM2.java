package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.io.File;

/* renamed from: X.0wM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781630wM2 {
    public static Uri LIZ(Context context, Intent intent, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            Uri uriForFile = FileProvider.getUriForFile(context, HostAppInfoUtil.getInstance().getFileProvider(), file);
            intent.addFlags(1);
            return uriForFile;
        }
        return Uri.fromFile(file);
    }
}
