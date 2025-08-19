package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.util.Locale;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431530GpI {
    public static final Bitmap.CompressFormat LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String extension = FilesKt__UtilsKt.getExtension(file);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "png")) {
            return Bitmap.CompressFormat.PNG;
        }
        if (Intrinsics.areEqual(lowerCase, LiveAudienceAvatarConfig.V2)) {
            return Bitmap.CompressFormat.WEBP;
        }
        return Bitmap.CompressFormat.JPEG;
    }
}
