package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.data.network.model.LocalizeInnerException;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ejh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377100Ejh {
    public static final void LIZ(C377120Ejj c377120Ejj, C377080Ejf param) {
        Intrinsics.checkNotNullParameter(c377120Ejj, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        String currentUserId = c377120Ejj.getCurrentUserId();
        if (currentUserId != null && currentUserId.length() != 0 && !Intrinsics.areEqual(c377120Ejj.getCurrentUserId(), param.LIZIZ)) {
            C376950EjS c376950EjSLIZ = LocalizeLog.LIZ();
            C376880EjL c376880EjL = C376880EjL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error, local uid not match with remote, ");
            sb.append(param);
            c376950EjSLIZ.LIZ(c376880EjL, StringBuilderCache.release(sb));
            C377030Eja.LIZ(param);
            if (OutAbilityKt.LIZIZ().getConfig().LIZ()) {
                LocalizeInnerException.Companion.getClass();
                throw new LocalizeInnerException(2, "local uid not match with remote", null);
            }
        }
    }
}
