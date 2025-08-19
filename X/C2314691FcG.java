package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314691FcG implements C12NU {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C2314931Fce LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;

    @Override // X.C12NU
    public final void onProgress(int i, long j) {
    }

    public final void LIZ(C2315911FeE result) {
        Intrinsics.checkNotNullParameter(result, "result");
        String message = null;
        if (result.LIZ()) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[预加载][文件下载][成功][");
            sb.append(this.LIZ);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
            C2314651FcC c2314651FcC = this.LIZIZ.LJIILIIL;
            String resourceKey = this.LIZJ;
            long j = result.LJ / 1024;
            c2314651FcC.getClass();
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            ((ArrayList) c2314651FcC.LJ).add(resourceKey);
            c2314651FcC.LIZLLL += j;
            C1793080weV c1793080weV = c2314651FcC.LJFF;
            if (c1793080weV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDown");
                c1793080weV = null;
            }
            if (c1793080weV.LIZ() == 0) {
                c2314651FcC.LIZ();
            }
            C2207331BKm<C2314931Fce> c2207331BKm = C2315551Fde.LIZ;
            C2314931Fce task = this.LIZIZ;
            Intrinsics.checkNotNullParameter(task, "task");
            C2315551Fde.LIZ.remove(task);
            C2314931Fce c2314931Fce = this.LIZIZ;
            boolean zLIZ = result.LIZ();
            Exception exc = result.LJFF;
            if (exc != null) {
                message = exc.getMessage();
            }
            c2314931Fce.LJIIIZ(message, this.LIZJ, this.LIZLLL, zLIZ);
        } else {
            long j2 = result.LJ;
            if (j2 == -2) {
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[预加载][文件下载][暂停][");
                sb2.append(this.LIZ);
                sb2.append(']');
                String strRelease2 = StringBuilderCache.release(sb2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease2);
            } else if (j2 == -3) {
                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[预加载][文件下载][取消][");
                sb3.append(this.LIZ);
                sb3.append(']');
                String strRelease3 = StringBuilderCache.release(sb3);
                c2318031Fhe3.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease3);
            } else {
                C2314651FcC c2314651FcC2 = this.LIZIZ.LJIILIIL;
                C1793080weV c1793080weV2 = c2314651FcC2.LJFF;
                if (c1793080weV2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countDown");
                    c1793080weV2 = null;
                }
                if (c1793080weV2.LIZ() == 0) {
                    c2314651FcC2.LIZ();
                }
                C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[预加载][文件下载][失败][");
                sb4.append(this.LIZ);
                sb4.append(']');
                String strRelease4 = StringBuilderCache.release(sb4);
                c2318031Fhe4.getClass();
                C2318031Fhe.LIZIZ("JKL", strRelease4, null);
                Exception exc2 = result.LJFF;
                if (exc2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc2);
                }
                C2207331BKm<C2314931Fce> c2207331BKm2 = C2315551Fde.LIZ;
                C2314931Fce task2 = this.LIZIZ;
                Intrinsics.checkNotNullParameter(task2, "task");
                C2315551Fde.LIZ.remove(task2);
                C2314931Fce c2314931Fce2 = this.LIZIZ;
                boolean zLIZ2 = result.LIZ();
                Exception exc3 = result.LJFF;
                if (exc3 != null) {
                    message = exc3.getMessage();
                }
                c2314931Fce2.LJIIIZ(message, this.LIZJ, this.LIZLLL, zLIZ2);
            }
        }
        C2314491Fbw.LIZ(this.LIZLLL, this.LJ);
    }

    public C2314691FcG(String str, C2314931Fce c2314931Fce, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = c2314931Fce;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
