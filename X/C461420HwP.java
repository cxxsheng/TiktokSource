package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.0HwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461420HwP {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public final CopyOnWriteArrayList<ITokenInitListener> LJ = new CopyOnWriteArrayList<>();

    public final void LIZ(JSONObject jSONObject, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSettingsStatusCallback() on call; isEnable = ");
        sb.append(z);
        sb.append(", extra = ");
        sb.append(jSONObject);
        C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb));
        Iterator<ITokenInitListener> it = this.LJ.iterator();
        while (it.hasNext()) {
            ITokenInitListener next = it.next();
            if (next != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleSettingsStatusCallback() isEnable = ");
                sb2.append(z);
                sb2.append(", extra = ");
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb2));
                next.onSettingsStatusCallback(z, jSONObject);
            }
        }
    }
}
