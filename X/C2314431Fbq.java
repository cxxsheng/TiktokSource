package X;

import bytekn.foundation.io.file.FileManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314431Fbq {
    public static final List<InterfaceC2314441Fbr> LIZ = new ArrayList();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static void LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getPath());
            String str = File.separator;
            sb.append((Object) str);
            FileManager.LIZ.getClass();
            sb.append(FileManager.LJ);
            boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(file.getPath());
            sb2.append((Object) str);
            sb2.append(FileManager.LIZLLL);
            boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb2)));
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[Remove][TagFile][");
            sb3.append((Object) file.getPath());
            sb3.append("][Result:");
            sb3.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
            sb3.append(" - ");
            sb3.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2);
            sb3.append(']');
            String strRelease = StringBuilderCache.release(sb3);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZLLL("JKL", strRelease);
            Intrinsics.checkNotNullExpressionValue(file.getPath(), "file.path");
            Iterator it = ((ArrayList) LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC2314441Fbr) it.next()).LIZ();
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
