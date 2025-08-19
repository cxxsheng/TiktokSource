package X;

import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zZR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905260zZR {
    public final String LIZ;
    public final String LIZIZ = null;
    public final LoadType LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlConfig(url=");
        sb.append(this.LIZ);
        sb.append(", ditoTag=");
        sb.append(this.LIZIZ);
        sb.append(", loadType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1905260zZR(String str, int i) {
        this.LIZ = str;
        LoadType loadType = LoadType.OLD_PRELOAD;
        this.LIZJ = loadType;
        LoadType[] loadTypeArrValues = LoadType.values();
        if (i >= 0 && i < loadTypeArrValues.length) {
            loadType = loadTypeArrValues[i];
        }
        this.LIZJ = loadType;
    }
}
