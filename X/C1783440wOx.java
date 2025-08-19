package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.embedding.LLog;
import com.relax.loader.LibraryLoader;

/* renamed from: X.0wOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783440wOx implements LibraryLoader {
    public static boolean LIZ;

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        try {
            LLog.i("Load relax.so by internal library loader");
            new C1783440wOx().loadLibrary("relax");
            LIZ = true;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load relax.so exception: ");
            sb.append(th.getMessage());
            LLog.e(StringBuilderCache.release(sb));
            LIZ = false;
        }
    }

    @Override // com.relax.loader.LibraryLoader
    public final void loadLibrary(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load ");
            sb.append(str);
            sb.append(" async by System");
            LLog.i(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Load ");
            sb2.append(str);
            sb2.append(" async by System exception: ");
            sb2.append(th.getMessage());
            LLog.e(StringBuilderCache.release(sb2));
        }
    }
}
