package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19345910fe implements InterfaceC19346010ff {
    public final AddMateExtraParams LIZ;

    public C19345910fe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19345910fe) && Intrinsics.areEqual(this.LIZ, ((C19345910fe) obj).LIZ);
    }

    public final int hashCode() {
        AddMateExtraParams addMateExtraParams = this.LIZ;
        if (addMateExtraParams == null) {
            return 0;
        }
        return addMateExtraParams.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddMateConfig(addMateExtraParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19345910fe(int i) {
        this(new AddMateExtraParams());
    }

    public C19345910fe(AddMateExtraParams addMateExtraParams) {
        this.LIZ = addMateExtraParams;
    }
}
