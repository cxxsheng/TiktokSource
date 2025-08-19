package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0je2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293070je2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(TypedInput typedInput) {
        if (typedInput == null || !(typedInput instanceof TypedByteArray)) {
            return null;
        }
        try {
            String charset = "UTF-8";
            if (typedInput.mimeType() != null) {
                charset = MimeUtil.parseCharset(typedInput.mimeType(), "UTF-8");
            }
            byte[] bytes = ((TypedByteArray) typedInput).getBytes();
            Intrinsics.checkNotNullExpressionValue(bytes, "value.bytes");
            Charset charsetForName = Charset.forName(charset);
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charset)");
            return new String(bytes, charsetForName);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.str34", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
