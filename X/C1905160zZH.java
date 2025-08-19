package X;

import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zZH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905160zZH {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public LoadType LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlConfig(url=");
        sb.append(this.LIZ);
        sb.append(", ditoTag=");
        sb.append(this.LIZIZ);
        sb.append(", loadType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1905160zZH(String str, int i, int i2) {
        this(str, (i2 & 2) != 0 ? 0 : i, null, false);
    }

    public C1905160zZH(String str, int i, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        LoadType loadType = LoadType.OLD_PRELOAD;
        this.LIZLLL = loadType;
        LoadType[] loadTypeArrValues = LoadType.values();
        if (i >= 0 && i < loadTypeArrValues.length) {
            loadType = loadTypeArrValues[i];
        }
        this.LIZLLL = loadType;
    }
}
