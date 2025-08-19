package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122590fD4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        File file = new File(filePath);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        File file = new File(str);
        if (file.isDirectory()) {
            try {
                Iterator<File> it = FilesKt__FileTreeWalkKt.walk$default(file, null, 1, null).maxDepth(1).iterator();
                while (it.hasNext()) {
                    File next = it.next();
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ttf", "otf", "ttc"});
                    String extension = FilesKt__UtilsKt.getExtension(next);
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    String lowerCase = extension.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (listListOf.contains(lowerCase)) {
                        return next.getAbsolutePath();
                    }
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            } catch (NoSuchElementException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.nlemediajava.ut.NLEFileUtil", "gabs1fonpat", "java/util/NoSuchElementException", ProfileManager.VERSION);
                return null;
            }
        }
        return file.getAbsolutePath();
    }
}
