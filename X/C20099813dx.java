package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;

/* renamed from: X.13dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20099813dx {
    public String LIZJ;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public final HashMap<String, Object> LIZLLL = new HashMap<>();

    public C20099813dx() {
        BusinessType businessType = BusinessType.DEFAULT;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoResponseInfo(isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZ);
        sb.append(", customMap=");
        sb.append(this.LIZLLL);
        sb.append(", callback=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(HashMap map) {
        if (map != null) {
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.LIZLLL.put(obj, obj2);
                }
            }
        }
    }
}
