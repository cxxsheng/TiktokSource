package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.StyleTemplate;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21490718wo {
    public final String LIZ;
    public final AdData LIZIZ;
    public final StyleTemplate LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final MannorContextProviderFactory LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21490718wo)) {
            return false;
        }
        C21490718wo c21490718wo = (C21490718wo) obj;
        return Intrinsics.areEqual(this.LIZ, c21490718wo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21490718wo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21490718wo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21490718wo.LIZLLL) && Intrinsics.areEqual(this.LJ, c21490718wo.LJ) && Intrinsics.areEqual(this.LJFF, c21490718wo.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AdData adData = this.LIZIZ;
        int iHashCode2 = (iHashCode + (adData == null ? 0 : adData.hashCode())) * 31;
        StyleTemplate styleTemplate = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (styleTemplate == null ? 0 : styleTemplate.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        MannorContextProviderFactory mannorContextProviderFactory = this.LJFF;
        return iHashCode4 + (mannorContextProviderFactory != null ? mannorContextProviderFactory.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickDataModel(componentType=");
        sb.append((Object) this.LIZ);
        sb.append(", adData=");
        sb.append(this.LIZIZ);
        sb.append(", styleTemplate=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append((Object) this.LIZLLL);
        sb.append(", params=");
        sb.append(this.LJ);
        sb.append(", contextProviderFactory=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21490718wo(String str, AdData adData, StyleTemplate styleTemplate, String str2, JSONObject params, MannorContextProviderFactory mannorContextProviderFactory) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = str;
        this.LIZIZ = adData;
        this.LIZJ = styleTemplate;
        this.LIZLLL = str2;
        this.LJ = params;
        this.LJFF = mannorContextProviderFactory;
    }
}
