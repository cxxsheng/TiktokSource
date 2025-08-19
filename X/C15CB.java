package X;

import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15CB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15CB {
    public final boolean LIZ;
    public final Function2<SlidesDetailParamsProxy.Builder, C2CardContext, Unit> LIZIZ;

    public C15CB() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15CB)) {
            return false;
        }
        C15CB c15cb = (C15CB) obj;
        return this.LIZ == c15cb.LIZ && Intrinsics.areEqual(this.LIZIZ, c15cb.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Function2<SlidesDetailParamsProxy.Builder, C2CardContext, Unit> function2 = this.LIZIZ;
        return i + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoRouteConfig(enterAnimation=");
        sb.append(this.LIZ);
        sb.append(", photoRouteInjector=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C15CB(int i) {
        this(null, true);
    }

    public C15CB(Function2 function2, boolean z) {
        this.LIZ = z;
        this.LIZIZ = function2;
    }
}
