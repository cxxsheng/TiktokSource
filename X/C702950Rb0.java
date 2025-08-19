package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702950Rb0<T> {
    public final T LIZ;
    public final CommonDataState LIZIZ;
    public final Integer LIZJ;
    public final Bundle LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C702950Rb0)) {
            return false;
        }
        C702950Rb0 c702950Rb0 = (C702950Rb0) obj;
        return Intrinsics.areEqual(this.LIZ, c702950Rb0.LIZ) && this.LIZIZ == c702950Rb0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c702950Rb0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c702950Rb0.LIZLLL);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Bundle bundle = this.LIZLLL;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerStateWrapper(effect=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", progress=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C702950Rb0(T t2, CommonDataState state, Integer num, Bundle bundle) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = t2;
        this.LIZIZ = state;
        this.LIZJ = num;
        this.LIZLLL = bundle;
    }
}
