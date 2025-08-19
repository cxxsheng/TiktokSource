package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.121j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197304121j {
    public static final C197304121j LIZ = new C197304121j();
    public static String LIZIZ = "";
    public static String LIZJ = "";

    public static void LIZJ(C197304121j c197304121j) {
        AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = AFLambdaS337S0000000_39.get$arr$(555);
        c197304121j.getClass();
        C197301121g.LIZ(LIZIZ, LIZJ, new ALambdaS870S0100000_39((Function0) aFLambdaS337S0000000_39, (Function0<Unit>) 499), AFLambdaS397S0000000_39.get$arr$(215));
    }

    public static boolean LIZIZ(String resChannel) {
        Intrinsics.checkNotNullParameter(resChannel, "resChannel");
        Lazy lazy = UnslidableGeckoHelper.LIZ;
        boolean zCheckExist = GeckoUtils.checkExist(UnslidableGeckoHelper.LIZ(), resChannel);
        if (!zCheckExist) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append("UnslidableResManager");
            sb.append("][");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append("] ");
            sb.append("resource verify failure, it doesn't exist");
            ALog.w("UNSLIDABLE_FEED", StringBuilderCache.release(sb));
            return false;
        }
        C444930HQa.LIZ("UnslidableResManager", "resource verify success, exist");
        return zCheckExist;
    }

    public final String LIZ(String str) {
        if (LIZIZ(LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            String channel = LIZIZ;
            Lazy lazy = UnslidableGeckoHelper.LIZ;
            Intrinsics.checkNotNullParameter(channel, "channel");
            sb.append(GeckoUtils.getRnResPath(UnslidableGeckoHelper.LIZ(), channel));
            sb.append('/');
            sb.append(str);
            String filePath = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            if (!TextUtils.isEmpty(filePath) && new File(filePath).exists()) {
                return filePath;
            }
            return null;
        }
        LIZJ(this);
        return null;
    }
}
