package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.kit.fs.FileIllegalArgumentException;
import com.bytedance.squirtle.security.kit.fs.SecureFile;
import java.io.File;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241040iI7 {
    public static SecureFile LIZIZ(String str) {
        try {
            return new SecureFile(str);
        } catch (FileIllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.squirtle.sec.ki.fs.SecureFile$Companion", "safetyCreate", "com/bytedance/squirtle/security/kit/fs/FileIllegalArgumentException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZ(String str) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("..");
            sb.append(File.separator);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                throw new FileIllegalArgumentException("file risk");
            }
            return str;
        }
        return "";
    }
}
