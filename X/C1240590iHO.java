package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnreadFixRequestId;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iHO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240590iHO {
    public final String LIZ = "feedrestore";
    public final String LIZIZ = "feed.pb";

    public final void LIZIZ() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append(File.separator);
        sb.append(this.LIZ);
        FilesKt__UtilsKt.deleteRecursively(new File(StringBuilderCache.release(sb)));
    }

    public final boolean LIZLLL() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append(this.LIZIZ);
        File file = new File(StringBuilderCache.release(sb2));
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        return true;
    }

    public final FeedItemList LIZJ() {
        String absolutePath;
        FileInputStream fileInputStream;
        if (!LIZLLL() || (absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath()) == null) {
            return null;
        }
        new StringBuilder();
        String str = File.separator;
        String strC = O.C(absolutePath, str, this.LIZ);
        new StringBuilder();
        try {
            fileInputStream = new FileInputStream(new File(O.C(strC, str, this.LIZIZ)));
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
            if (awemeDecode == null) {
                return null;
            }
            FeedItemList feedItemList = new FeedItemList();
            ArrayList arrayList = new ArrayList();
            arrayList.add(awemeDecode);
            feedItemList.setItems(arrayList);
            feedItemList.setLogPb(awemeDecode.logPb);
            feedItemList.setHasMore(1);
            if (((Boolean) UnreadFixRequestId.LIZ.getValue()).booleanValue()) {
                feedItemList.setRequestId(awemeDecode.getRequestId());
            }
            feedItemList.setRefreshClear(1);
            return feedItemList;
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.loa.BaseFeedLoader", "getRestoreFeed$common_feed_release", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
                return null;
            } finally {
                FileUtils.LIZIZ(fileInputStream);
            }
        }
    }

    public final boolean LIZ(Aweme aweme) throws IOException {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(strRelease + str + this.LIZIZ);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.loa.BaseFeedLoader", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme);
                FileUtils.LIZIZ(fileOutputStream);
                return true;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.loa.BaseFeedLoader", "capbfe", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                } finally {
                    FileUtils.LIZIZ(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }
}
