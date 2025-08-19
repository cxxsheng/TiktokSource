package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0tY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673760tY3 implements InterfaceC1673770tY4 {
    public static C1673760tY3 LIZ;

    @Override // X.InterfaceC1673770tY4
    public final String LIZ(String str) {
        boolean z;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String canonicalPath = null;
        if (!(applicationContext instanceof Application)) {
            applicationContext = null;
        }
        if (applicationContext != null) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    if (StringsKt__StringsJVMKt.equals("innovation_DouyinSansBold", str, true)) {
                        String hostGeckoAccessKey = DuxComponentServiceImpl.LIZ().getHostGeckoAccessKey();
                        StringBuilder sb = StringBuilderCache.get();
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                            canonicalPath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getCanonicalPath();
                        }
                        sb.append(canonicalPath);
                        sb.append("/offlineX/");
                        C1540640q5L c1540640q5L = new C1540640q5L(applicationContext, new File(StringBuilderCache.release(sb)), hostGeckoAccessKey);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dux_typeface");
                        sb2.append(File.separator);
                        sb2.append("DouyinSansBold.otf");
                        String strLIZIZ = c1540640q5L.LIZIZ(StringBuilderCache.release(sb2));
                        Intrinsics.checkNotNull(strLIZIZ);
                        return strLIZIZ;
                    }
                    AdALogHelper.LIZIZ("LynxPlayableFontProvider", "getLocalFontUrlByFamilyName failed, familyName is not innovation_DouyinSansBold");
                    return "";
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.inn27.lyn90", "glocfonurbfam2na", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getLocalFontUrlByFamilyName failed, e = ");
                    sb3.append(e);
                    AdALogHelper.LIZJ("LynxPlayableFontProvider", StringBuilderCache.release(sb3));
                    return "";
                }
            }
        }
        AdALogHelper.LIZIZ("LynxPlayableFontProvider", "getLocalFontUrlByFamilyName failed, application is null or familyName is null");
        return "";
    }
}
