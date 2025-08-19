package X;

import com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ylE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874130ylE {
    public final VMRuntimeInstanceImpl.ItemType LIZ;
    public final String LIZIZ;
    public final List<Object> LIZJ;
    public final Object LIZLLL;

    public C1874130ylE(VMRuntimeInstanceImpl.ItemType type, String name, List list, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = type;
        this.LIZIZ = name;
        this.LIZJ = list;
        this.LIZLLL = obj;
    }
}
