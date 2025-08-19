package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ebj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099440ebj {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetPigeonIdByCSResp(pigeonShopId='");
        sb.append(this.LIZ);
        sb.append("', pigeonCid='");
        sb.append(this.LIZIZ);
        sb.append("', pigeonServiceEntityID='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }
}
