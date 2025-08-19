package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0HOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444470HOg {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZ(String contentStr) throws Throwable {
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        Throwable th = null;
        try {
            byte[] bytes = contentStr.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            CloseableKt.closeFinally(gZIPOutputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.sec.PetAICompressUtil", "compressGzip", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(gZIPOutputStream, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static byte[] LIZIZ(byte[] content) throws Throwable {
        Intrinsics.checkNotNullParameter(content, "content");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(content);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        Throwable th = null;
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = gZIPInputStream.read(bArr, 0, 4096);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    CloseableKt.closeFinally(gZIPInputStream, null);
                    return byteArray;
                }
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.sec.PetAICompressUtil", "unCompressGzip", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(gZIPInputStream, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}
