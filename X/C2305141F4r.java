package X;

import com.bytedance.android.live.browser.schema.core.RedirectRuleCreator;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305141F4r implements InterfaceC2305191F4w {
    public static final C2302791EyA LIZJ = new C2302791EyA(new C938030aPO(-1, "miss placeholder"), null, null);
    public final InterfaceC2305191F4w LIZ;
    public final Map<String, C2302791EyA> LIZIZ;

    public C2305141F4r(RedirectRuleCreator provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = new HashMap();
    }

    @Override // X.InterfaceC2305191F4w
    public final C2302791EyA get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this) {
            C2302791EyA c2302791EyA = (C2302791EyA) ((HashMap) this.LIZIZ).get(key);
            C2302791EyA c2302791EyA2 = null;
            if (c2302791EyA != null) {
                if (c2302791EyA == LIZJ) {
                    c2302791EyA = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hit cache for ");
                sb.append(key);
                C937270aOA.LIZ("RedirectRuleCache", StringBuilderCache.release(sb));
                return c2302791EyA;
            }
            C2302791EyA c2302791EyA3 = this.LIZ.get(key);
            if (c2302791EyA3 != null) {
                ((HashMap) this.LIZIZ).put(key, c2302791EyA3);
                c2302791EyA2 = c2302791EyA3;
            } else {
                ((HashMap) this.LIZIZ).put(key, LIZJ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("miss cache for ");
            sb2.append(key);
            C937270aOA.LIZ("RedirectRuleCache", StringBuilderCache.release(sb2));
            return c2302791EyA2;
        }
    }
}
