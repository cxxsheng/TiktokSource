package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0KW4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KW4 {
    public static final boolean LIZIZ(List<String> list) {
        String str;
        if (list != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) list);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        return !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null);
    }

    public static final File LIZ(String str, String str2) throws Throwable {
        try {
            File file = new File(str);
            File file2 = new File(str2);
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdir();
            }
            C212748187j.LIZ(file, file2);
            return file2;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.FileUtilKt", "copfi", "java/io/IOException", ProfileManager.VERSION);
            throw new IOException(e);
        }
    }
}
