package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272060j69 extends AbstractC1268410j0G {
    public final String LIZ;

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        return -1;
    }

    public /* synthetic */ C1272060j69() {
        this("");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EmptyAction:");
        sb2.append(this.LIZ);
        sb.append(StringBuilderCache.release(sb2));
        sb.append("@{");
        sb.append(Integer.toHexString(hashCode()));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1272060j69(String emptyReason) {
        Intrinsics.checkNotNullParameter(emptyReason, "emptyReason");
        this.LIZ = emptyReason;
    }
}
