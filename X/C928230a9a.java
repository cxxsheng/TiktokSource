package X;

import java.util.Map;

/* renamed from: X.0a9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928230a9a extends AbstractC1816306xC<C913950ZmY> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        C913950ZmY c913950ZmY = (C913950ZmY) obj;
        super.filter(map, c913950ZmY);
        if (c913950ZmY != null) {
            map.put("duration", String.valueOf(c913950ZmY.LIZ));
        }
    }
}
