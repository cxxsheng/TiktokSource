package X;

import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Imk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480910Imk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linkConfig : ");
        sb.append(content);
        BdpLogger.i("UnityNativeGameJsConfiger", StringBuilderCache.release(sb));
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        Lazy lazy = MglPathUtil.LIZ;
        File extScFilesDir = MglStorageUtils.getExtScFilesDir(hostApplication, "StarkContainer");
        if (!extScFilesDir.exists()) {
            extScFilesDir.mkdirs();
        }
        if (C491680J9v.LJI(extScFilesDir.getAbsolutePath())) {
            String absolutePath = extScFilesDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "dir.absolutePath");
            String strLIZIZ = C480980Imr.LIZIZ(absolutePath, "_nativeGame/native_settings.txt");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("write file filePath： ");
            sb2.append(strLIZIZ);
            BdpLogger.d("UnityNativeGameJsConfiger", StringBuilderCache.release(sb2));
            C491680J9v.LIZJ(new File(strLIZIZ));
            C491680J9v.LJIIIZ(strLIZIZ, content);
            return;
        }
        BdpLogger.e("UnityNativeGameJsConfiger", "write file error");
    }
}
