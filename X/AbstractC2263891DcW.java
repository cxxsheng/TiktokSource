package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2263891DcW<T> {
    public final InterfaceC2263961Dcd LIZ;

    public abstract Class<T> LIZ();

    public abstract TriggerType LIZIZ();

    public abstract void LIZJ(T t2);

    public AbstractC2263891DcW(InterfaceC2263961Dcd alogProxy) {
        Intrinsics.checkNotNullParameter(alogProxy, "alogProxy");
        this.LIZ = alogProxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Object obj) {
        if (obj != 0 && !Intrinsics.areEqual(obj.getClass(), LIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type mismatched. respected ");
            sb.append(LIZ());
            sb.append(" , but is ");
            sb.append(obj.getClass());
            EnsureManager.ensureNotReachHere(new IllegalStateException(StringBuilderCache.release(sb)), "AbsTriggerStrategy");
            return;
        }
        LIZJ(obj);
    }
}
