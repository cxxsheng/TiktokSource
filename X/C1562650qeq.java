package X;

import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562650qeq {
    public static C1563370qg0 LIZ;

    public static String LIZ(IResourceService iResourceService, C1563470qgA c1563470qgA, String str, String str2, String str3, TaskConfig taskConfig) {
        Object next;
        List<String> list = c1563470qgA.LIZ;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.startsWith$default(str, (String) next, false, 2, null)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str4 = (String) next;
        if (str4 == null) {
            return null;
        }
        int length = str4.length();
        if (str != null) {
            String strSubstring = str.substring(length);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
            String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(strSubstring, '?', (String) null, 2, (Object) null);
            if (strSubstringBefore$default == null) {
                return null;
            }
            if (str3 != null && str3.length() != 0) {
                strSubstringBefore$default = StringsKt__StringsKt.replaceAfterLast$default(strSubstringBefore$default, '.', str3, (String) null, 4, (Object) null);
            }
            if (iResourceService == null) {
                return null;
            }
            String string = C1562950qfK.LIZIZ(str2).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "makeRelativeUri(resGroup).toString()");
            ResourceInfo resourceInfoLoadSync = iResourceService.loadSync(string, taskConfig);
            if (resourceInfoLoadSync == null) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(resourceInfoLoadSync.getFilePath());
            sb.append(File.separator);
            sb.append(strSubstringBefore$default);
            File file = new File(StringBuilderCache.release(sb));
            if (!file.exists()) {
                return null;
            }
            return file.getAbsolutePath();
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
