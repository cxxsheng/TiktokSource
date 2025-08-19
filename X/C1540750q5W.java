package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GkFSUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0q5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540750q5W {
    public final Map<String, C1540760q5X> LIZ = new HashMap();
    public final String LIZIZ;
    public final String LIZJ;

    public final Map<String, Long> LIZLLL() {
        HashMap map = new HashMap();
        synchronized (this.LIZ) {
            Collection<C1540760q5X> collectionValues = ((HashMap) this.LIZ).values();
            if (collectionValues == null) {
                return map;
            }
            for (C1540760q5X c1540760q5X : collectionValues) {
                map.put(c1540760q5X.LIZJ, c1540760q5X.LJ);
            }
            return map;
        }
    }

    public final void LJFF() {
        synchronized (this.LIZ) {
            Iterator it = ((HashMap) this.LIZ).values().iterator();
            while (it.hasNext()) {
                ((C1540760q5X) it.next()).LJFF();
            }
            ((HashMap) this.LIZ).clear();
        }
    }

    public final boolean LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return LIZJ(str.trim()).LIZ(str);
        }
        throw new RuntimeException("relativePath is empty");
    }

    public final String LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return LIZJ(str.trim()).LIZIZ(str);
        }
        throw new RuntimeException("relativePath is empty");
    }

    public final C1540760q5X LIZJ(String str) {
        C1540760q5X c1540760q5X;
        int iIndexOf = str.indexOf("/");
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            synchronized (this.LIZ) {
                c1540760q5X = (C1540760q5X) ((HashMap) this.LIZ).get(strSubstring);
                if (c1540760q5X == null) {
                    c1540760q5X = new C1540760q5X(this.LIZIZ, this.LIZJ, strSubstring);
                    ((HashMap) this.LIZ).put(strSubstring, c1540760q5X);
                }
            }
            return c1540760q5X;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel is needed：");
        sb.append(str);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final InputStream LJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            C1540760q5X c1540760q5XLIZJ = LIZJ(str.trim());
            if (GkFSUtils.LIZJ()) {
                String strLJ = C1540760q5X.LJ(c1540760q5XLIZJ.LIZJ, str);
                String strLIZIZ = GkFSUtils.LIZIZ(c1540760q5XLIZJ.LIZ, c1540760q5XLIZJ.LIZJ, strLJ);
                try {
                    C1540770q5Y c1540770q5YLIZLLL = c1540760q5XLIZJ.LIZLLL(c1540760q5XLIZJ.LIZJ, true);
                    if (strLIZIZ != null) {
                        strLJ = strLIZIZ;
                    }
                    return c1540770q5YLIZLLL.LIZLLL(strLJ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gec5.loa.ChannelVerLoader", "ginpstr1", "java/lang/Throwable", ProfileManager.VERSION);
                    return c1540760q5XLIZJ.LIZLLL(c1540760q5XLIZJ.LIZJ, true).LIZLLL(C1540760q5X.LJ(c1540760q5XLIZJ.LIZJ, str));
                }
            }
            return c1540760q5XLIZJ.LIZLLL(c1540760q5XLIZJ.LIZJ, true).LIZLLL(C1540760q5X.LJ(c1540760q5XLIZJ.LIZJ, str));
        }
        throw new RuntimeException("relativePath is empty");
    }

    public C1540750q5W(Context context, File file, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZIZ = str;
            if (file == null) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gecko_offline_res_x");
                sb.append(File.separator);
                sb.append(str);
                this.LIZJ = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb)).getAbsolutePath();
                return;
            }
            this.LIZJ = new File(file, str).getAbsolutePath();
            return;
        }
        throw new RuntimeException("access key is empty");
    }
}
