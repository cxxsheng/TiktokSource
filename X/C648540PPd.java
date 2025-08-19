package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.FileUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0PPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648540PPd {
    public static final C648540PPd LIZ = new C648540PPd();

    @JvmStatic
    public static final void LIZ() throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0PPl
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                synchronized (C648540PPd.LIZ) {
                    File file = new File(C648630PPm.LIZ());
                    if (file.exists() && file.isDirectory()) {
                        File[] fileArrListFiles = file.listFiles();
                        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                        List list = ArraysKt___ArraysKt.toList(fileArrListFiles);
                        int size = list.size();
                        if (size <= 100) {
                            return;
                        }
                        int i = size - 100;
                        if (!list.isEmpty()) {
                            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02QH
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t2, T t3) {
                                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                                }
                            });
                            if (i > list.size()) {
                                return;
                            }
                            for (int i2 = 0; i2 < i; i2++) {
                                File file2 = (File) listSortedWith.get(i2);
                                if (file2 != null && file2.exists()) {
                                    FileUtil.removeDir(file2);
                                }
                            }
                        }
                    }
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
    }

    @JvmStatic
    public static final String LIZLLL(long j) {
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "musicPack", str, Long.valueOf(j), str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    @JvmStatic
    public static final String LJ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            String strSubstring = filePath.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    @JvmStatic
    public static final String LJII(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            String strSubstring = filePath.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    public static String LIZIZ(MusicPanel musicPanel) throws JSONException {
        String str;
        boolean z;
        String message;
        File[] fileArrListFiles;
        File file;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (new File(musicPanel.getAccompanimentTrackLocalPath()).exists()) {
            return musicPanel.getAccompanimentTrackLocalPath();
        }
        C268450AXg c268450AXgLJIIIZ = musicPanel.getMusic().LJIIIZ();
        if (c268450AXgLJIIIZ == null || (str = c268450AXgLJIIIZ.LJFF) == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(LIZLLL(musicPanel.getMusic().LJIILIIL()));
        sb.append("accompaniment");
        String str2 = File.separator;
        sb.append(str2);
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append(str);
            sb.append(str2);
        }
        try {
            fileArrListFiles = new File(sb.toString()).listFiles();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mu.do.ktv6", "gact3acc6res4", "java/lang/Exception", ProfileManager.VERSION);
            C0PQD.LJIILL(musicPanel, "accompaniment resource exception: " + e.getMessage());
            message = e.getMessage();
            if (message == null) {
            }
        }
        if (fileArrListFiles != null && (file = (File) ArraysKt___ArraysKt.firstOrNull(fileArrListFiles)) != null) {
            message = file.getAbsolutePath();
            if (message == null) {
                return "";
            }
            return message;
        }
        return "";
    }

    public static String LIZJ(MusicPanel musicPanel) throws JSONException {
        String str;
        boolean z;
        String message;
        File[] fileArrListFiles;
        File file;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (new File(musicPanel.getFullTrackLocalPath()).exists()) {
            return musicPanel.getFullTrackLocalPath();
        }
        C268450AXg c268450AXgLJIIL = musicPanel.getMusic().LJIIL();
        if (c268450AXgLJIIL == null || (str = c268450AXgLJIIL.LJFF) == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(LIZLLL(musicPanel.getMusic().LJIILIIL()));
        sb.append("fullTrack");
        String str2 = File.separator;
        sb.append(str2);
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append(str);
            sb.append(str2);
        }
        try {
            fileArrListFiles = new File(sb.toString()).listFiles();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mu.do.ktv6", "gact3fures4", "java/lang/Exception", ProfileManager.VERSION);
            C0PQD.LJIILL(musicPanel, "full track resource exception: " + e.getMessage());
            message = e.getMessage();
            if (message == null) {
            }
        }
        if (fileArrListFiles != null && (file = (File) ArraysKt___ArraysKt.firstOrNull(fileArrListFiles)) != null) {
            message = file.getAbsolutePath();
            if (message == null) {
                return "";
            }
            return message;
        }
        return "";
    }

    public static String LJFF(long j, String str) {
        String strLIZ = C648550PPe.LIZ(j);
        File file = new File(strLIZ);
        if (!file.exists()) {
            if (file.mkdirs()) {
                LIZ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mkdirs return false, dir=");
                sb.append(file);
                ALogger.e("KtvFileUtil", StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZ);
        sb2.append(C648550PPe.LIZIZ(j, str));
        return StringBuilderCache.release(sb2);
    }

    public static String LJI(long j, String str) {
        String strSubstring;
        Integer numValueOf;
        int iIntValue;
        StringBuilder sb = new StringBuilder(KtvCommonConfigParams.LIZ());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("musicPack");
        sb.append(str2);
        sb.append(j);
        sb.append(str2);
        sb.append("midi");
        sb.append(str2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        File file = new File(string);
        if (!file.exists()) {
            if (file.mkdirs()) {
                LIZ();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mkdirs return false, dir=");
                sb2.append(file);
                ALogger.e("KtvFileUtil", StringBuilderCache.release(sb2));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(string);
        if (str != null && (iIntValue = (numValueOf = Integer.valueOf(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null))).intValue()) > -1 && iIntValue < str.length()) {
            strSubstring = str.substring(numValueOf.intValue() + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        sb3.append(strSubstring);
        return StringBuilderCache.release(sb3);
    }
}
