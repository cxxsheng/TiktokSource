package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743060vLp {
    public static final C1743060vLp LIZ = new C1743060vLp();
    public static final String LIZIZ;
    public static final int LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/data/data/");
        sb.append(C1740710vI2.LIZJ().getPackageName());
        sb.append('/');
        String strRelease = StringBuilderCache.release(sb);
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ).getParent() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ).getParent());
            sb2.append('/');
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("path = ");
        sb3.append(strRelease);
        IMLog.i("OnlineEmojiFileHelper", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("small_emoji_res/");
        LIZIZ = StringBuilderCache.release(sb4);
        LIZJ = UnitUtils.dp2px(32.0d);
    }

    public static String LIZIZ(String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ);
        sb.append(md5);
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        File file = new File(LIZIZ(md5));
        if (file.exists() && file.isDirectory()) {
            return false;
        }
        return true;
    }

    public static void LJFF(String path) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(path, "path");
        if (TextUtils.isEmpty(path)) {
            return;
        }
        File file = new File(path);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                String path2 = file2.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                LJFF(path2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public final synchronized void LIZ(final String... whiteMd5) {
        Intrinsics.checkNotNullParameter(whiteMd5, "whiteMd5");
        File file = new File(LIZIZ);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.02Rb
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    String[] strArr = whiteMd5;
                    Intrinsics.checkNotNull(str);
                    return !ArraysKt___ArraysKt.contains(strArr, StringsKt__StringsKt.removeSuffix(str, (CharSequence) ".zip"));
                }
            });
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    LJFF(absolutePath);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
    }

    public static OnlineSmallEmojiResInfo LJ(String md5) throws Throwable {
        OnlineSmallEmojiResInfo onlineSmallEmojiResInfo;
        Intrinsics.checkNotNullParameter(md5, "md5");
        File file = new File(LIZIZ(md5));
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                File file2 = fileArrListFiles[0];
                File file3 = new File(file2, "info.json");
                if (file3.exists() && file3.isFile()) {
                    String strLIZ = C2177331A3c.LIZ(file3);
                    if (TextUtils.isEmpty(strLIZ)) {
                        CrashlyticsWrapper.log("OnlineEmojiFileHelper loadCache, infoJsonStr is empty");
                        return null;
                    }
                    try {
                        onlineSmallEmojiResInfo = (OnlineSmallEmojiResInfo) C1742360vKh.LIZ(OnlineSmallEmojiResInfo.class, strLIZ);
                        try {
                            onlineSmallEmojiResInfo.setMd5(md5);
                            String absolutePath = file2.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            onlineSmallEmojiResInfo.setResDirPath(absolutePath);
                            String absolutePath2 = new File(file2, "static/").getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            onlineSmallEmojiResInfo.setPicFileDirPath(absolutePath2);
                            IIMInternalService.Companion.getClass();
                            InterfaceC1743090vLs spService = C1844710xzm.LIZ().getSpService();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("OnlineSmallEmojiResInfo_");
                            sb.append(md5);
                            spService.LJIIJJI(StringBuilderCache.release(sb), onlineSmallEmojiResInfo);
                            return onlineSmallEmojiResInfo;
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sma3.onl.onl1", "lodis3cai", "java/lang/Throwable", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(th);
                            if (onlineSmallEmojiResInfo == null) {
                                CrashlyticsWrapper.log("OnlineEmojiFileHelper loadCache resultResInfo is null");
                                return null;
                            }
                            return onlineSmallEmojiResInfo;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        onlineSmallEmojiResInfo = null;
                    }
                } else {
                    CrashlyticsWrapper.log("OnlineEmojiFileHelper loadCache, infoFile not exist");
                    return null;
                }
            } else {
                CrashlyticsWrapper.log("OnlineEmojiFileHelper loadCache, cacheDirFileList is empty");
                return null;
            }
        } else {
            CrashlyticsWrapper.log("OnlineEmojiFileHelper loadCache, cacheDir not exist");
            return null;
        }
    }

    public static Bitmap LIZLLL(String picFileDirPath, String picFileName) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(picFileDirPath, "picFileDirPath");
        Intrinsics.checkNotNullParameter(picFileName, "picFileName");
        final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(picFileName);
        if (!listMutableListOf.isEmpty()) {
            File file = new File(picFileDirPath);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0es2
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return listMutableListOf.contains(str);
                }
            })) != null && fileArrListFiles.length != 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (File file2 : fileArrListFiles) {
                    Intrinsics.checkNotNull(file2);
                    Bitmap bitmapDecodeBitmap = BitmapUtils.decodeBitmap(file2, LIZJ);
                    if (bitmapDecodeBitmap != null) {
                        linkedHashMap.put(file2.getName(), bitmapDecodeBitmap);
                    }
                }
                if (linkedHashMap.size() == 1) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Map.Entry) it.next()).getValue());
                    }
                    return (Bitmap) arrayList.get(0);
                }
            }
        }
        return null;
    }
}
