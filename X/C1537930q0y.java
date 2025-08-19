package X;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537930q0y {
    public static final Boolean LIZ = AnnieConfigSettingKeys.FIX_LYNX_FILE_STREAM_CLOSE.LIZ();

    public static byte[] LIZ(InputStream inputStream) {
        Throwable th = null;
        if (inputStream == null) {
            return null;
        }
        Boolean closeStream = LIZ;
        Intrinsics.checkNotNullExpressionValue(closeStream, "closeStream");
        if (closeStream.booleanValue()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
                try {
                    ByteStreamsKt.copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    CloseableKt.closeFinally(inputStream, null);
                    return byteArray;
                } finally {
                    th = th;
                }
            } finally {
            }
        } else {
            return ByteStreamsKt.readBytes(inputStream);
        }
    }
}
