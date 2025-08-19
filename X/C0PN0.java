package X;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bef.avatarsdk.AvatarManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PN0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PN0 {
    public static boolean LIZJ = C648110PNm.LIZJ();
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final int LIZIZ = 640;

    public final void LIZ() {
        boolean zBooleanValue;
        String absolutePath;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1162204ZtHl1 = c0pn5LIZ.hl1()) != null) {
            zBooleanValue = interfaceC1162204ZtHl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            ALogger.i("HamletAvatar", "AvatarManager init, return cause model not not downloaded");
            return;
        }
        Context contextLJI = C1621630sBy.LJI();
        String absolutePath2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(contextLJI, ""), "hamlet_avatar").getAbsolutePath();
        File file = new File(absolutePath2, "lip_sync_config");
        AvatarManager avatarManager = AvatarManager.LJ;
        Intrinsics.checkNotNullExpressionValue(avatarManager, "getInstance(...)");
        LIZJ = C648110PNm.LIZJ();
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJI);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            avatarManager.LIZJ(contextLJI, absolutePath2, absolutePath, file.getAbsolutePath());
            avatarManager.LIZLLL(AlgorithmResourceManager.Companion.getInstance().getResourceFinder().getNativeResourceFinder());
            avatarManager.LIZ();
            this.LIZ.set(true);
            C647790PMg.LIZ.LIZ("lip_sync_init", 1, 0, "", null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ble14.ham4", "in", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AvatarManager init occur a exception, exception=");
            sb.append(Log.getStackTraceString(e));
            ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        }
    }

    public static String LIZIZ(float[] fArr) {
        if (fArr.length < 20) {
            return null;
        }
        int length = fArr.length - 1;
        String strRelease = "";
        int i = 0;
        do {
            float f = fArr[length - (19 - i)];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString((int) (f * 255)));
            while (sb2.length() < 2) {
                sb2.insert(0, '0');
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
            i++;
        } while (i < 20);
        return strRelease;
    }
}
