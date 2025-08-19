package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C638002Ud implements InterfaceC638102Ue {
    public final HashMap<String, File> LIZ = new HashMap<>();

    @Override // X.InterfaceC638102Ue
    public final File LIZ(Uri uri) throws IOException {
        String encodedPath = uri.getEncodedPath();
        if (encodedPath == null) {
            Intrinsics.throwNpe();
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) encodedPath, '/', 1, false, 4, (Object) null);
        String strSubstring = encodedPath.substring(1, iIndexOf$default);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String strDecode = Uri.decode(strSubstring);
        String strSubstring2 = encodedPath.substring(iIndexOf$default + 1);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        String strDecode2 = Uri.decode(strSubstring2);
        File file = this.LIZ.get(strDecode);
        if (file != null) {
            if (strDecode2 == null) {
                Intrinsics.throwNpe();
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                Intrinsics.checkExpressionValueIsNotNull(canonicalFile, "file.canonicalFile");
                String path = canonicalFile.getPath();
                Intrinsics.checkExpressionValueIsNotNull(path, "file.path");
                String path2 = file.getPath();
                Intrinsics.checkExpressionValueIsNotNull(path2, "root.path");
                if (StringsKt__StringsJVMKt.startsWith$default(path, path2, false, 2, null)) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to resolve canonical path for ");
                sb.append(file2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unable to find configured root for ");
        sb2.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
