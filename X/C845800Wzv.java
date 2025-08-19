package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;

/* renamed from: X.0Wzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845800Wzv {
    public static final LruCache<Class, String> LIZ = new LruCache<>(100);
    public static SparseArray<String> LIZIZ;
    public static Set<Integer> LIZJ;

    public static String LIZIZ(Class cls) {
        LruCache<Class, String> lruCache = LIZ;
        String simpleName = lruCache.get(cls);
        if (TextUtils.isEmpty(simpleName)) {
            simpleName = cls.getSimpleName();
            if (TextUtils.isEmpty(simpleName)) {
                simpleName = "Anonymous";
            }
            lruCache.put(cls, simpleName);
        }
        return simpleName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0467 A[EDGE_INSN: B:230:0x0467->B:217:0x0467 BREAK  A[LOOP:1: B:77:0x014b->B:95:0x01cb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cb A[LOOP:1: B:77:0x014b->B:95:0x01cb, LOOP_END] */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.view.View r21) {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C845800Wzv.LIZJ(android.view.View):java.lang.String");
    }

    public static String LIZ(int i, Resources resources) throws Resources.NotFoundException {
        String resourcePackageName;
        String str;
        if (resources == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#");
            sb.append(Integer.toHexString(i));
            return StringBuilderCache.release(sb);
        }
        if (((i >>> 24) & 255) != 127) {
            resourcePackageName = resources.getResourcePackageName(i);
            str = Constants.COLON_SEPARATOR;
        } else {
            resourcePackageName = "";
            str = "";
        }
        String resourceTypeName = resources.getResourceTypeName(i);
        String resourceEntryName = resources.getResourceEntryName(i);
        StringBuilder sb2 = new StringBuilder(resourcePackageName.length() + 1 + str.length() + resourceTypeName.length() + 1 + resourceEntryName.length());
        sb2.append("@");
        sb2.append(resourcePackageName);
        sb2.append(str);
        sb2.append(resourceTypeName);
        sb2.append("/");
        sb2.append(resourceEntryName);
        return sb2.toString();
    }
}
