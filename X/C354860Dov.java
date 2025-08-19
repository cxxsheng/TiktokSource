package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354860Dov {
    public static final void LIZ(InterfaceC355370Dpk yataAbility, InterfaceC355760DqN bizState, String opportunity) {
        Intrinsics.checkNotNullParameter(yataAbility, "yataAbility");
        Intrinsics.checkNotNullParameter(bizState, "bizState");
        Intrinsics.checkNotNullParameter(opportunity, "opportunity");
        C354870Dow c354870Dow = bizState.LJIIIIZZ().get(opportunity);
        if (c354870Dow == null) {
            return;
        }
        String str = c354870Dow.LIZLLL;
        String str2 = c354870Dow.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEvent_");
        sb.append(c354870Dow.LIZIZ);
        yataAbility.LJII(null, str, str2, null, StringBuilderCache.release(sb));
        if (!c354870Dow.LIZJ) {
            bizState.LJIIIIZZ().remove(opportunity);
        }
    }
}
