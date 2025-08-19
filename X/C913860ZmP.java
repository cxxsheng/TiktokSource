package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ZmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C913860ZmP implements InterfaceC913870ZmQ {
    public static final C913860ZmP LIZLLL = new C913860ZmP();
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final C913850ZmO LIZIZ = new C913850ZmO(this);
    public final Deque<String> LIZJ = new ArrayDeque();

    public final void LIZIZ() {
        this.LIZ.set(false);
        LIZJ();
    }

    public final void LIZJ() {
        if (!((ArrayDeque) this.LIZJ).isEmpty() && !this.LIZ.get()) {
            String str = (String) ((ArrayDeque) this.LIZJ).poll();
            if (!FileUtils.checkFileExists(str)) {
                return;
            }
            this.LIZ.set(true);
            String strSubstring = str.substring(str.lastIndexOf(47) + 1);
            if (strSubstring.contains(".")) {
                strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(46));
            }
            C913920ZmV.c = strSubstring;
            Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(str);
            if (bitmapFromSD == null) {
                LIZIZ();
            } else {
                this.LIZIZ.LIZJ(bitmapFromSD, null);
            }
        }
    }

    public static void LIZ(String str, String str2, String str3) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(simpleDateFormat.format(new Date()));
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(".txt");
        try {
            FileUtils.writeFile(new File(file, StringBuilderCache.release(sb2)).getAbsolutePath(), str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.ocr8", "cnefiandwr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
