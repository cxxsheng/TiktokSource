package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444230HNi {
    public static volatile AtomicInteger LIZ = new AtomicInteger(0);

    public static byte[] LIZ(String str) throws Throwable {
        boolean z;
        GZIPOutputStream gZIPOutputStream;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        GZIPOutputStream gZIPOutputStream2 = null;
        if (z) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            gZIPOutputStream = gZIPOutputStream2;
        }
        try {
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
        } catch (IOException e2) {
            e = e2;
            gZIPOutputStream2 = gZIPOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.pas5", "com3", "java/io/IOException", ProfileManager.VERSION);
            e.getMessage();
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
