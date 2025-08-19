package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.File;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1564410qhg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public final C1540650q5M LJ;

    public final boolean LJ() {
        if (!this.LIZLLL) {
            if (ResLoadUtils.checkExist(new File(this.LIZJ), this.LIZIZ, this.LIZ)) {
                this.LIZLLL = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public final Bitmap LIZIZ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(LIZLLL(fileName));
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, "decodeStream(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
    }

    public AbstractC1564410qhg(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.LIZ = channelName;
        C1565560qjX.LIZIZ();
        String str = C1565560qjX.LIZ;
        this.LIZIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(UGFileUtilsKt.getContext()).getCanonicalPath());
        sb.append("/offlineX/");
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ = strRelease;
        this.LJ = new C1540650q5M(UGFileUtilsKt.getContext(), new File(strRelease), str);
    }

    public final boolean LIZ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        boolean zLIZ = false;
        if (TextUtils.isEmpty(fileName)) {
            return false;
        }
        try {
            C1540650q5M c1540650q5M = this.LJ;
            new StringBuilder();
            zLIZ = c1540650q5M.LIZ.LIZ(O.C(this.LIZ, File.separator, fileName));
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ge.ta.ITask", "checkResExists", "java/lang/Exception", ProfileManager.VERSION);
            return zLIZ;
        }
    }

    public final Drawable LIZJ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            return Drawable.createFromStream(LIZLLL(fileName), fileName);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ge.ta.ITask", "gdra1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "ResLoader", e.getMessage());
            return null;
        }
    }

    public final InputStream LIZLLL(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        C1540650q5M c1540650q5M = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(File.separator);
        sb.append(fileName);
        InputStream inputStreamLIZ = c1540650q5M.LIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(inputStreamLIZ, "getInputStream(...)");
        return inputStreamLIZ;
    }
}
