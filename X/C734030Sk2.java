package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734030Sk2 {
    public final Effect LIZ;
    public final EffectCategoryModel LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final Map<Integer, String> LJFF;
    public final String LJI;
    public int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C734030Sk2)) {
            return false;
        }
        C734030Sk2 c734030Sk2 = (C734030Sk2) obj;
        return Intrinsics.areEqual(this.LIZ, c734030Sk2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c734030Sk2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c734030Sk2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c734030Sk2.LIZLLL) && Intrinsics.areEqual(this.LJ, c734030Sk2.LJ) && Intrinsics.areEqual(this.LJFF, c734030Sk2.LJFF) && Intrinsics.areEqual(this.LJI, c734030Sk2.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        EffectCategoryModel effectCategoryModel = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (effectCategoryModel == null ? 0 : effectCategoryModel.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Map<Integer, String> map = this.LJFF;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LJI;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddTextTemplateParam(effect=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", dependString=");
        sb.append(this.LIZJ);
        sb.append(", resId=");
        sb.append(this.LIZLLL);
        sb.append(", resPath=");
        sb.append(this.LJ);
        sb.append(", defaultText=");
        sb.append(this.LJFF);
        sb.append(", presetUUIDS=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C734030Sk2(Effect effect, EffectCategoryModel effectCategoryModel, String dependString, List<String> resId, List<String> resPath, Map<Integer, String> map, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.LIZ = effect;
        this.LIZIZ = effectCategoryModel;
        this.LIZJ = dependString;
        this.LIZLLL = resId;
        this.LJ = resPath;
        this.LJFF = map;
        this.LJI = str;
        this.LJII = -1;
    }
}
