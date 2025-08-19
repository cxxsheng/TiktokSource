package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414520G7b {
    public final String LIZ;
    public final LiveDataWrapper<CategoryEffectModel> LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414520G7b)) {
            return false;
        }
        C414520G7b c414520G7b = (C414520G7b) obj;
        return Intrinsics.areEqual(this.LIZ, c414520G7b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c414520G7b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c414520G7b.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryEditModel(categoryKey=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C414520G7b(String categoryKey, LiveDataWrapper<CategoryEffectModel> model, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = categoryKey;
        this.LIZIZ = model;
        this.LIZJ = map;
    }
}
