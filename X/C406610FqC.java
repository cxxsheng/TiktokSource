package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.multicdn.GMultiCDNDownloadOpt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406610FqC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ(String str) {
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Uri.parse(str).getHost());
            sb.append(Uri.parse(str).getPath());
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static void LIZJ(List list) {
        String string;
        Object[] array;
        Object[] array2;
        if (list != null && ((ArrayList) list).isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildV1BackUpUrls before ");
        String string2 = null;
        if (list != null && (array2 = list.toArray(new String[0])) != null) {
            string = Arrays.toString(array2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) "lf9-apk-open.bytesmanager.com", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = (ArrayList) list;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("buildV1BackUpUrls after ");
        if (list != null && (array = list.toArray(new String[0])) != null) {
            string2 = Arrays.toString(array);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        }
        sb2.append(string2);
        StringBuilderCache.release(sb2);
    }

    public static void LIZIZ(String str, List list) {
        Lazy lazy = GMultiCDNDownloadOpt.LIZ;
        if (list != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("backUpUrlList before:");
                String string = Arrays.toString(list.toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                StringBuilderCache.release(sb);
                int iLIZJ = C19533711Ns.LIZJ();
                if (iLIZJ != 1 && iLIZJ != 2) {
                    if (iLIZJ == 3) {
                        GMultiCDNDownloadOpt.LIZIZ(str, list);
                    }
                } else {
                    GMultiCDNDownloadOpt.LIZ(str, list);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("backUpUrlList after:");
                String string2 = Arrays.toString(list.toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb2.append(string2);
                StringBuilderCache.release(sb2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.mul26.gm", "bubacupurli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZ(String str, List list, String str2, List list2, String str3, List list3, String str4, List list4) {
        String[] strArr;
        String string;
        String[] strArr2;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildBackUpUrlList before ");
            String string2 = null;
            if (list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
                string = null;
            } else {
                string = Arrays.toString(strArr);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            sb.append(string);
            StringBuilderCache.release(sb);
            int iLIZLLL = C19533711Ns.LIZLLL();
            if (iLIZLLL != 0) {
                if (iLIZLLL != 1) {
                    if (iLIZLLL == 2) {
                        LIZLLL(str, list, str2, list2, str3, list3, str4, list4);
                    }
                } else {
                    LIZJ(list);
                }
            } else {
                LIZIZ(str, list);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("backUpUrlList after:");
            if (list != null && (strArr2 = (String[]) list.toArray(new String[0])) != null) {
                string2 = Arrays.toString(strArr2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            }
            sb2.append(string2);
            StringBuilderCache.release(sb2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.mul26.gmu", "bubacupurli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(String str, List list, String str2, List list2, String str3, List list3, String str4, List list4) {
        if (str != null && str.length() != 0) {
            String strLJ = LJ(str);
            String strLJ2 = LJ(str2);
            String strLJ3 = LJ(str3);
            String strLJ4 = LJ(str4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadUrlHostPath ");
            sb.append(strLJ);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("compressedDownloadUrlHostPath ");
            sb2.append(strLJ2);
            StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("microDownloadUrlHostPath ");
            sb3.append(strLJ3);
            StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("patchDownloadUrlHostPath ");
            sb4.append(strLJ4);
            StringBuilderCache.release(sb4);
            if (Intrinsics.areEqual(strLJ, strLJ2)) {
                if (list2 != null && list != null) {
                    ((ArrayList) list).clear();
                    ((ArrayList) list).addAll(list2);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(strLJ, strLJ3)) {
                if (list3 == null || list == null) {
                    return;
                }
                ((ArrayList) list).clear();
                ((ArrayList) list).addAll(list3);
                return;
            }
            if (!Intrinsics.areEqual(strLJ, strLJ4) || list4 == null || list == null) {
                return;
            }
            ((ArrayList) list).clear();
            ((ArrayList) list).addAll(list4);
        }
    }
}
