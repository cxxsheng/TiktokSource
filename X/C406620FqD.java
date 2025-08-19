package X;

import android.net.Uri;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.orderdownload.multicdn.GameOrderMultiCDNDownloadOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406620FqD {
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
        if (list != null && list.isEmpty()) {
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
        C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb));
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) "lf9-apk-open.bytesmanager.com", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("buildV1BackUpUrls after ");
        if (list != null && (array = list.toArray(new String[0])) != null) {
            string2 = Arrays.toString(array);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        }
        sb2.append(string2);
        C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(String str, List list) {
        Lazy lazy = GameOrderMultiCDNDownloadOpt.LIZ;
        if (list != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("backUpUrlList before:");
                String string = Arrays.toString(list.toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                C11LO.LIZ("GMultiCDNDownloadOpt", StringBuilderCache.release(sb));
                int iLIZLLL = C19533811Nt.LIZLLL();
                if (iLIZLLL != 1 && iLIZLLL != 2) {
                    if (iLIZLLL == 3) {
                        GameOrderMultiCDNDownloadOpt.LIZIZ(str, list);
                    }
                } else {
                    GameOrderMultiCDNDownloadOpt.LIZ(str, list);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("backUpUrlList after:");
                String string2 = Arrays.toString(list.toArray(new String[0]));
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb2.append(string2);
                C11LO.LIZ("GMultiCDNDownloadOpt", StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.mul26.GameOrderMultiCDNDownloadOpt", "bubacupurli", "java/lang/Exception", ProfileManager.VERSION);
                C11LO.LIZIZ("GMultiCDNDownloadOpt", "buildBackUpUrlList exception:", e);
            }
        }
    }

    public static void LJFF(String str, List list, List list2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBackupUrls() for ");
        sb.append(str);
        sb.append(' ');
        C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("【backup_urls】");
        sb2.append(str);
        sb2.append(" 下载，先清空默认的backup_urls");
        GameCPLogger.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb2));
        if (list != null) {
            list.clear();
        }
        if (list2 != null) {
            if (list != null) {
                list.addAll(list2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("【backup_urls】】");
            sb3.append(str);
            sb3.append(" 下载，使用");
            sb3.append(str);
            sb3.append(" 的backup_urls：");
            sb3.append(list2);
            GameCPLogger.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb3));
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
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildBackUpUrlList before GameOrderDownloadSettingUtils.getMultiCdnSupGamesOpt():");
            sb2.append(C19533811Nt.LJ());
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb2));
            int iLJ = C19533811Nt.LJ();
            if (iLJ != 0) {
                if (iLJ != 1) {
                    if (iLJ == 2) {
                        LIZLLL(str, list, str2, list2, str3, list3, str4, list4);
                    }
                } else {
                    LIZJ(list);
                }
            } else {
                LIZIZ(str, list);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("backUpUrlList after:");
            if (list != null && (strArr2 = (String[]) list.toArray(new String[0])) != null) {
                string2 = Arrays.toString(strArr2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            }
            sb3.append(string2);
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.mul26.GameOrderMultiCDNSupAllGameOPt", "bubacupurli", "java/lang/Exception", ProfileManager.VERSION);
            C11LO.LIZIZ("GMultiCDNSupAllGameOPt", "buildBackUpUrlList exception:", e);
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
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("compressedDownloadUrlHostPath ");
            sb2.append(strLJ2);
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("microDownloadUrlHostPath ");
            sb3.append(strLJ3);
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("patchDownloadUrlHostPath ");
            sb4.append(strLJ4);
            C11LO.LIZ("GMultiCDNSupAllGameOPt", StringBuilderCache.release(sb4));
            if (Intrinsics.areEqual(strLJ, strLJ2)) {
                LJFF("空压", list, list2);
            } else if (Intrinsics.areEqual(strLJ, strLJ3)) {
                LJFF("微端", list, list3);
            } else {
                if (!Intrinsics.areEqual(strLJ, strLJ4)) {
                    return;
                }
                LJFF("增量", list, list4);
            }
        }
    }
}
