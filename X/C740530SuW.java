package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740530SuW {
    public final Effect LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final Map<Integer, String> LJFF;
    public final String LJI;
    public final String LJII;
    public final List<TextExtraStruct> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740530SuW)) {
            return false;
        }
        C740530SuW c740530SuW = (C740530SuW) obj;
        return Intrinsics.areEqual(this.LIZ, c740530SuW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c740530SuW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c740530SuW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c740530SuW.LIZLLL) && Intrinsics.areEqual(this.LJ, c740530SuW.LJ) && Intrinsics.areEqual(this.LJFF, c740530SuW.LJFF) && Intrinsics.areEqual(this.LJI, c740530SuW.LJI) && Intrinsics.areEqual(this.LJII, c740530SuW.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c740530SuW.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TextExtraStruct> list = this.LJIIIIZZ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextTemplateInfo(effect=");
        sb.append(this.LIZ);
        sb.append(", dependString=");
        sb.append(this.LIZIZ);
        sb.append(", resId=");
        sb.append(this.LIZJ);
        sb.append(", resPath=");
        sb.append(this.LIZLLL);
        sb.append(", tabId=");
        sb.append(this.LJ);
        sb.append(", defaultContent=");
        sb.append(this.LJFF);
        sb.append(", tabName=");
        sb.append(this.LJI);
        sb.append(", presetId=");
        sb.append(this.LJII);
        sb.append(", textExtraList=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C740530SuW(Effect effect, String dependString, List<String> resId, List<String> resPath, String tabId, Map<Integer, String> defaultContent, String tabName, String str, List<? extends TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(defaultContent, "defaultContent");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = effect;
        this.LIZIZ = dependString;
        this.LIZJ = resId;
        this.LIZLLL = resPath;
        this.LJ = tabId;
        this.LJFF = defaultContent;
        this.LJI = tabName;
        this.LJII = str;
        this.LJIIIIZZ = list;
    }
}
