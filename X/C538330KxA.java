package X;

import android.net.Uri;
import android.provider.MediaStore;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0KxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538330KxA {
    public static final /* synthetic */ int LIZ = 0;

    public static MediaPickType LIZ(Uri uri) {
        String string = uri.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        String string2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "MediaStore.Images.Media.…AL_CONTENT_URI.toString()");
        if (!StringsKt__StringsJVMKt.startsWith$default(string, string2, false, 2, null)) {
            String string3 = MediaStore.Images.Media.getContentUri("external_primary").toString();
            Intrinsics.checkExpressionValueIsNotNull(string3, "MediaStore.Images.Media.…ERNAL_PRIMARY).toString()");
            if (!StringsKt__StringsJVMKt.startsWith$default(string, string3, false, 2, null)) {
                String string4 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI.toString();
                Intrinsics.checkExpressionValueIsNotNull(string4, "MediaStore.Video.Media.E…AL_CONTENT_URI.toString()");
                if (!StringsKt__StringsJVMKt.startsWith$default(string, string4, false, 2, null)) {
                    String string5 = MediaStore.Video.Media.getContentUri("external_primary").toString();
                    Intrinsics.checkExpressionValueIsNotNull(string5, "MediaStore.Video.Media.g…ERNAL_PRIMARY).toString()");
                    if (!StringsKt__StringsJVMKt.startsWith$default(string, string5, false, 2, null)) {
                        String string6 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.toString();
                        Intrinsics.checkExpressionValueIsNotNull(string6, "MediaStore.Audio.Media.E…AL_CONTENT_URI.toString()");
                        if (!StringsKt__StringsJVMKt.startsWith$default(string, string6, false, 2, null)) {
                            String string7 = MediaStore.Audio.Media.getContentUri("external_primary").toString();
                            Intrinsics.checkExpressionValueIsNotNull(string7, "MediaStore.Audio.Media.g…ERNAL_PRIMARY).toString()");
                            if (!StringsKt__StringsJVMKt.startsWith$default(string, string7, false, 2, null)) {
                                return MediaPickType.TYPE_ALL;
                            }
                        }
                        return MediaPickType.TYPE_AUDIO;
                    }
                }
                return MediaPickType.TYPE_VIDEO;
            }
        }
        return MediaPickType.TYPE_IMAGE;
    }
}
