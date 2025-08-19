package X;

import com.bytedance.ies.bullet.service.base.test.TEventFrom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UW1, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0UW1 {
    public final Map<String, Object> LIZ;

    public C0UW1(String tag, TEventFrom from) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(from, "from");
        System.currentTimeMillis();
        this.LIZ = new ConcurrentHashMap();
    }
}
