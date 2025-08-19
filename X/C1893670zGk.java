package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.io.File;
import javax.xml.transform.Transformer;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893670zGk implements ImageInterceptor {
    public Uri a;

    @Override // com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
    }

    @Override // com.lynx.tasm.behavior.ImageInterceptor
    public final String shouldRedirectImageUrl(String str) {
        Uri uri;
        String path;
        File parentFile;
        if (str != null && (uri = this.a) != null && Intrinsics.areEqual(uri.getScheme(), "file") && (path = uri.getPath()) != null && (parentFile = new File(path).getParentFile()) != null) {
            File fileResolve = FilesKt__UtilsKt.resolve(parentFile, str);
            if (fileResolve.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(fileResolve.getCanonicalPath());
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }
}
