package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C716902kG {
    public static final C716902kG LIZ = new C716902kG();
    public static final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static String LIZJ;

    public final synchronized String LIZ() {
        boolean z;
        String str = LIZJ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return LIZJ;
        }
        return LIZIZ();
    }

    public static String LIZIZ() {
        boolean z;
        BufferedReader bufferedReader;
        String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), "gecko_hybrid_prefetch_config");
        if (TextUtils.isEmpty(channelPath)) {
            return null;
        }
        File file = new File(channelPath);
        if (file.exists() && file.listFiles() != null) {
            File[] fileArrListFiles = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
            if (fileArrListFiles.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Iterator it = ArrayIteratorKt.iterator(file.listFiles());
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    if (StringsKt__StringsJVMKt.equals("prefetch.json", file2.getName(), true)) {
                        try {
                            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file2.getAbsolutePath()), Charsets.UTF_8);
                            if (inputStreamReader instanceof BufferedReader) {
                                bufferedReader = (BufferedReader) inputStreamReader;
                            } else {
                                bufferedReader = new BufferedReader(inputStreamReader, 8192);
                            }
                            try {
                                String text = TextStreamsKt.readText(bufferedReader);
                                CloseableKt.closeFinally(bufferedReader, null);
                                LIZJ = text;
                                return text;
                            } finally {
                                th = th;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.hyb11", "lopre3confgecx", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                        }
                    }
                }
            }
        }
        return null;
    }
}
