package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g3I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154970g3I {
    public static volatile boolean LIZ;
    public static final List<C1154980g3J> LIZIZ = new ArrayList();

    public static String LIZJ() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(LIZIZ)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((C1154980g3J) obj).LIZ);
            if (i == ((ArrayList) LIZIZ).size() - 1) {
                str = "";
            } else {
                str = "#";
            }
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "stringBuild.toString()");
        return string;
    }

    public static String LIZLLL() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(LIZIZ)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((C1154980g3J) obj).toString());
            if (i == ((ArrayList) LIZIZ).size() - 1) {
                str = "";
            } else {
                str = "#";
            }
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "stringBuild.toString()");
        return string;
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
            String path = uri.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path == null) {
                    path = "unknow";
                }
                LIZ(new C1154980g3J(path, System.currentTimeMillis()));
            }
        }
    }

    public static void LJ(String str) {
        ArrayList arrayList = (ArrayList) LIZIZ;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.areEqual(((C1154980g3J) listIterator.previous()).LIZ, str)) {
                int iNextIndex = listIterator.nextIndex();
                if (iNextIndex >= 0) {
                    ArrayList arrayList2 = (ArrayList) LIZIZ;
                    if (iNextIndex < arrayList2.size()) {
                        arrayList2.remove(iNextIndex);
                        if (arrayList2.size() == 1) {
                            arrayList2.clear();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public static void LIZ(C1154980g3J c1154980g3J) {
        ArrayList arrayList = (ArrayList) LIZIZ;
        int size = arrayList.size();
        C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
        c1150310fvmLIZ.LJ("session_id_length");
        if (size > c1150310fvmLIZ.LIZ.getInt("session_id_length", 5)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("size > max, sessionIdList.size=");
            sb.append(arrayList.size());
            sb.append(", getSessionIdLength=");
            C1150310fvm c1150310fvmLIZ2 = C1150310fvm.LIZ();
            c1150310fvmLIZ2.LJ("session_id_length");
            sb.append(c1150310fvmLIZ2.LIZ.getInt("session_id_length", 5));
            C1160410gC4.LIZJ("ActivityRebuildManager", StringBuilderCache.release(sb));
            return;
        }
        arrayList.add(c1154980g3J);
    }
}
