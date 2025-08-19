package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437300nOf extends C1437310nOg {
    public final String LIZ;

    public final void LJIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", "LiveSmallItemBeautyFragment show error");
        C936910aNa.LJIIIIZZ(this.LIZ, 3, jSONObject);
    }

    public final void LJIIZILJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str);
        C936910aNa.LJIIIIZZ(this.LIZ, 2, jSONObject);
    }

    public C1437300nOf(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_load_");
        sb.append(str);
        sb.append("_list");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("_all");
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("_error");
        this.LIZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ttlive_download_");
        sb4.append(str);
        String strRelease2 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease2);
        sb5.append("_all");
        StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease2);
        sb6.append("_error");
        StringBuilderCache.release(sb6);
    }
}
