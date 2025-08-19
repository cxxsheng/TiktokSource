package X;

import com.GlobalProxyLancet;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759730vmi {
    public static final void LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (FilesKt__UtilsKt.deleteRecursively(file)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }
}
