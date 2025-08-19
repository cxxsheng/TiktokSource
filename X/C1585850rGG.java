package X;

import com.bytedance.android.livesdk.utils.LimitedSizeHashMap;

/* renamed from: X.0rGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585850rGG {
    public final LimitedSizeHashMap<String, Object> LIZ = new LimitedSizeHashMap<>(128);

    public final void LIZ(String str) {
        if (str != null && !this.LIZ.containsKey(str)) {
            C1606010rmm.LIZIZ.LJIJJ().preloadMiniApp(str);
            this.LIZ.put(str, null);
        }
    }
}
