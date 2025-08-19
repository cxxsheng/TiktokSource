package X;

import Y.ACallableS9S2000000_37;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310951FRa {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String resName) {
        Intrinsics.checkNotNullParameter(resName, "resName");
        String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), "comment_common_resource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channelPath);
        sb.append(File.separator);
        sb.append(resName);
        String filePath = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (GeckoUtils.checkIsExists("comment_common_resource") && new File(filePath).exists()) {
            return filePath;
        }
        return null;
    }

    public static void LIZIZ(String jsonDirPath, final InterfaceC1038570d1Y listener) {
        Intrinsics.checkNotNullParameter(jsonDirPath, "jsonDirPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0HV5<LottieComposition> c0hv5LIZ = C1900210zRI.LIZ(null, new ACallableS9S2000000_37(jsonDirPath, null, 1));
        c0hv5LIZ.LIZIZ(new C0HV8() { // from class: X.1FRf
            @Override // X.C0HV8
            public final void onResult(Object obj) {
                LottieComposition lottieComposition = (LottieComposition) obj;
                InterfaceC1038570d1Y interfaceC1038570d1Y = listener;
                Intrinsics.checkNotNull(lottieComposition);
                interfaceC1038570d1Y.LIZIZ(lottieComposition);
            }
        });
        c0hv5LIZ.LIZ(new C0HV8() { // from class: X.1FRb
            @Override // X.C0HV8
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                InterfaceC1038570d1Y interfaceC1038570d1Y = listener;
                Intrinsics.checkNotNull(th);
                interfaceC1038570d1Y.LIZ(th);
            }
        });
    }
}
