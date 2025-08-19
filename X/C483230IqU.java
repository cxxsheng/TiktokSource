package X;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import java.io.File;

/* renamed from: X.0IqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483230IqU {
    public static File LIZ;

    public static File LIZ(Context context) {
        if (LIZ == null) {
            LIZ = MglStorageUtils.getCtxFilesDir(context, "minigame");
        }
        if (!LIZ.exists()) {
            LIZ.mkdirs();
        }
        return LIZ;
    }
}
