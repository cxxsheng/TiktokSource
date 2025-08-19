package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1676290tc8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ InterfaceC1659530tB6 b;
    public final /* synthetic */ String c;

    public RunnableC1676290tc8(InterfaceC1659530tB6 interfaceC1659530tB6, String str, String str2) {
        this.a = str;
        this.b = interfaceC1659530tB6;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Aweme aweme;
        Iterator<Map.Entry<String, C1676200tbz>> it = C1676310tcA.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, C1676200tbz> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C1676200tbz value = next.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            C1676200tbz c1676200tbz = value;
            if (Intrinsics.areEqual(c1676200tbz.LIZJ.getAppId(), this.a) && (aweme = c1676200tbz.LIZIZ) != null) {
                C1676310tcA.LJFF(DeleteCardType.GAME_PROCESS_RELEASED, aweme, this.b, this.c, null, c1676200tbz, 16);
            }
            it.remove();
        }
    }
}
