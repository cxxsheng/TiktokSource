package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.UGColdStartRequest;

/* renamed from: X.0KqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534080KqJ {
    public static final UGColdStartRequest LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getApplication().LJIIIZ());
        LIZ = (UGColdStartRequest) platformAbility.getNetwork().LIZ(UGColdStartRequest.class, StringBuilderCache.release(sb));
    }
}
