package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GB5, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GB5 implements InterfaceC1483060oaT {
    public final Map<String, C1GBA> LIZ = new HashMap();

    public final C1GBA LIZIZ(String str) {
        C1GBA c1gba = (C1GBA) ((HashMap) this.LIZ).get(str);
        if (c1gba == null) {
            return new C1GBA();
        }
        return c1gba;
    }

    @Override // X.InterfaceC1483060oaT
    public final void LIZ(C1GBA c1gba) {
        C1GB9 c1gb9 = C1GB9.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EnvService] initialize cost: start=");
        sb.append(c1gb9.LIZ);
        sb.append(", end=");
        sb.append(c1gb9.LIZIZ);
        sb.append(".");
        C1GBK.LJFF(StringBuilderCache.release(sb));
        if (c1gba == null) {
            return;
        }
        String str = c1gba.LIZ;
        if (!TextUtils.isEmpty(str)) {
            ((HashMap) this.LIZ).put(str, c1gba);
            return;
        }
        throw null;
    }
}
