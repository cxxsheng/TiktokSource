package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSY extends AbsSimpleTask {
    public final String LIZJ;

    @Override // X.InterfaceC2336721GSd
    public final String key() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unit_");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2336721GSd
    public final InterfaceC2336751GSg LJI(Map<String, ? extends Object> map) {
        return new C1GSX(this, map);
    }

    public C1GSY(String unitKey) {
        Intrinsics.checkNotNullParameter(unitKey, "unitKey");
        this.LIZJ = unitKey;
    }
}
