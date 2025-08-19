package X;

import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750190vXK {
    @JvmStatic
    public static IMKevaConfig LIZ() {
        long jLIZLLL = C568800MCl.LIZLLL();
        if (IMKevaConfig.sInstance == null || jLIZLLL != IMKevaConfig.uid) {
            synchronized (IMKevaConfig.class) {
                if (IMKevaConfig.sInstance == null || jLIZLLL != IMKevaConfig.uid) {
                    IMKevaConfig.sInstance = new IMKevaConfig();
                }
            }
        }
        IMKevaConfig iMKevaConfig = IMKevaConfig.sInstance;
        Intrinsics.checkNotNull(iMKevaConfig);
        return iMKevaConfig;
    }
}
