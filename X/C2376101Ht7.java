package X;

import com.ss.ugc.android.editor.components.album.data.model.MimeType;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* renamed from: X.1Ht7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376101Ht7 {
    public static String[] LIZ(boolean z) {
        String[] strArr = {MimeType.JPG.getMimeType(), MimeType.JPEG.getMimeType(), MimeType.PNG.getMimeType(), MimeType.WEBP.getMimeType(), MimeType.HEIC.getMimeType(), MimeType.HEIF.getMimeType(), MimeType.BMP.getMimeType()};
        if (z) {
            return (String[]) ArraysKt___ArraysJvmKt.plus(strArr, MimeType.GIF.getMimeType());
        }
        return strArr;
    }
}
