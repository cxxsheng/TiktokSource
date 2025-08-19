package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MDW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()), "offlineCache");
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0060 A[PHI: r1
      0x0060: PHI (r1v2 java.io.File) = (r1v1 java.io.File), (r1v10 java.io.File) binds: [B:3:0x0030, B:5:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.FeedItemList LIZJ() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MDW.LIZJ():com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }

    public static void LIZIZ(int i, FeedItemList feedItemList) {
        Integer numValueOf;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        List<Aweme> listSubList;
        if (feedItemList != null && feedItemList.getItems() != null) {
            List<Aweme> items = feedItemList.getItems();
            Intrinsics.checkNotNull(items);
            if (items.size() > 0) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext()).getAbsolutePath();
                if (absolutePath == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                String str = File.separator;
                sb.append(str);
                sb.append("offlineCache");
                String strRelease = StringBuilderCache.release(sb);
                if (!new File(strRelease).exists()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()).getAbsolutePath());
                    sb2.append(str);
                    sb2.append("offlineCache");
                    strRelease = StringBuilderCache.release(sb2);
                    File file = new File(strRelease);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                }
                FileOutputStream fileOutputStream3 = null;
                if (i != -1) {
                    int i2 = i / 20;
                    List<Aweme> items2 = feedItemList.getItems();
                    if (items2 != null) {
                        numValueOf2 = Integer.valueOf(items2.size());
                    } else {
                        numValueOf2 = null;
                    }
                    Intrinsics.checkNotNull(numValueOf2);
                    int iIntValue = numValueOf2.intValue() / 20;
                    while (i2 <= iIntValue) {
                        FeedItemList feedItemListM841clone = feedItemList.m841clone();
                        Intrinsics.checkNotNullExpressionValue(feedItemListM841clone, "clone(...)");
                        List<Aweme> items3 = feedItemListM841clone.getItems();
                        if (items3 != null) {
                            numValueOf3 = Integer.valueOf(items3.size());
                        } else {
                            numValueOf3 = null;
                        }
                        Intrinsics.checkNotNull(numValueOf3);
                        int i3 = i2 + 1;
                        int i4 = i3 * 20;
                        if (numValueOf3.intValue() > i4) {
                            listSubList = C0G0D.LIZIZ(feedItemListM841clone.getItems()).subList(i2 * 20, i4);
                        } else {
                            List listLIZIZ = C0G0D.LIZIZ(feedItemListM841clone.getItems());
                            int i5 = i2 * 20;
                            List<Aweme> items4 = feedItemListM841clone.getItems();
                            if (items4 != null) {
                                numValueOf4 = Integer.valueOf(items4.size());
                            } else {
                                numValueOf4 = null;
                            }
                            Intrinsics.checkNotNull(numValueOf4);
                            listSubList = listLIZIZ.subList(i5, numValueOf4.intValue());
                        }
                        feedItemListM841clone.setItems(listSubList);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(File.separator);
                        sb3.append(i2);
                        sb3.append("feed.pb");
                        File file2 = new File(StringBuilderCache.release(sb3));
                        if (!file2.exists()) {
                            try {
                                file2.createNewFile();
                                try {
                                    fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        FeedItemList.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) feedItemListM841clone);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.off10", "capbferewr", "java/lang/Throwable", ProfileManager.VERSION);
                                            i2 = i3;
                                        } finally {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = null;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.loa.off10", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            fileOutputStream = new FileOutputStream(file2);
                            FeedItemList.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) feedItemListM841clone);
                        }
                        i2 = i3;
                    }
                    return;
                }
                int size = (feedItemList.size() - 1) / 20;
                List listLIZIZ2 = C0G0D.LIZIZ(feedItemList.getItems());
                int i6 = size * 20;
                List<Aweme> items5 = feedItemList.getItems();
                if (items5 != null) {
                    numValueOf = Integer.valueOf(items5.size());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                feedItemList.setItems(listLIZIZ2.subList(i6, numValueOf.intValue()));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(str);
                sb4.append(size);
                sb4.append("feed.pb");
                File file3 = new File(StringBuilderCache.release(sb4));
                if (!file3.exists()) {
                    try {
                        file3.createNewFile();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ca.loa.off10", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                try {
                    fileOutputStream2 = new FileOutputStream(file3);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    FeedItemList.ADAPTER.encode((OutputStream) fileOutputStream2, (FileOutputStream) feedItemList);
                    FileUtils.LIZIZ(fileOutputStream2);
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream3 = fileOutputStream2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.off10", "capbfe", "java/lang/Throwable", ProfileManager.VERSION);
                    } finally {
                    }
                }
            }
        }
    }
}
