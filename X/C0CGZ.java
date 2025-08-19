package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0CGZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CGZ {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    public static File LIZ() {
        File[] fileArrListFiles = LIZIZ().listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            return (File) ArraysKt___ArraysKt.first(fileArrListFiles);
        }
        return null;
    }

    public static File LIZIZ() {
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(File.separator);
        sb.append(strLJJJJZI);
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI()), StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("digitAvatar");
        String str = File.separator;
        sb.append(str);
        sb.append("avatarCapture");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("digitAvatar");
        sb2.append(str);
        sb2.append("avatarCapture_tmp");
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("digitAvatar");
        sb3.append(str);
        sb3.append("videoAvatarBg");
        LIZJ = StringBuilderCache.release(sb3);
    }
}
