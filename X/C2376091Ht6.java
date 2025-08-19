package X;

import androidx.collection.RenamedArraySet;
import com.bytedance.creativex.mediaimport.repository.api.MimeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ht6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376091Ht6 {
    public static RenamedArraySet LIZ(boolean z) {
        RenamedArraySet renamedArraySetLIZ = AnonymousClass1828.LIZ(MimeType.JPG, MimeType.JPEG, MimeType.PNG, MimeType.WEBP, MimeType.HEIC, MimeType.HEIF, MimeType.BMP);
        if (z) {
            MimeType mimeType = MimeType.GIF;
            Intrinsics.checkNotNullParameter(renamedArraySetLIZ, "<this>");
            renamedArraySetLIZ.add(mimeType);
        }
        return renamedArraySetLIZ;
    }
}
