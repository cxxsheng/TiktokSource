package com.bytedance.android.ad.sdk.api.forest;

import com.bytedance.forest.model.Scene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdForestRequestParams {
    public final String LIZ;
    public final Scene LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdForestRequestParams)) {
            return false;
        }
        AdForestRequestParams adForestRequestParams = (AdForestRequestParams) obj;
        return Intrinsics.areEqual(this.LIZ, adForestRequestParams.LIZ) && this.LIZIZ == adForestRequestParams.LIZIZ && Intrinsics.areEqual(this.LIZJ, adForestRequestParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, adForestRequestParams.LIZLLL) && this.LJ == adForestRequestParams.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.LJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdForestRequestParams(url=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", channel=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(", enableMemoryCache=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AdForestRequestParams(String url, Scene scene, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = url;
        this.LIZIZ = scene;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = z;
    }
}
