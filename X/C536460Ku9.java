package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ku9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536460Ku9 {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static void LIZ(IComposerService composerService, String callbackTag) {
        Intrinsics.checkNotNullParameter(composerService, "composerService");
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterFlowCallback, ");
        sb.append(callbackTag);
        sb.append(", isContain=");
        Set<String> set = LIZ;
        sb.append(set.contains(callbackTag));
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
        set.remove(callbackTag);
        composerService.unRegisterFlowControlCallback(callbackTag);
    }
}
