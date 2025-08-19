package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;

/* renamed from: X.06xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1816506xE extends AbstractC1816306xC<C16005068i> {
    public C16005068i LIZIZ;

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        this.LIZIZ = (C16005068i) obj;
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        String str;
        super.filter(map);
        C16005068i c16005068i = this.LIZIZ;
        if (c16005068i != null) {
            LiveMode liveMode = c16005068i.LIZ;
            LiveMode liveMode2 = LiveMode.MEDIA;
            if (liveMode == liveMode2) {
                if (map != null) {
                    map.put("live_type", "media");
                }
                C16005068i c16005068i2 = this.LIZIZ;
                if (c16005068i2 != null && c16005068i2.LIZ == liveMode2 && (str = c16005068i2.LIZIZ) != null && map != null) {
                    map.put("live_status", str);
                }
            }
        }
    }
}
