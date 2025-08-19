package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.util.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097480eYZ {
    public static String LIZ = "";

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(LIZ) || !new File(LIZ).exists()) {
            String strLIZIZ = TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.MEDIA_CACHE);
            FileUtils.LIZ.getClass();
            if (FileUtils.LJII(strLIZIZ, false)) {
                LIZ = strLIZIZ;
            }
        }
    }
}
