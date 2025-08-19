package X;

import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0ApY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278810ApY {
    public final C278800ApX LIZ = new C278750ApS() { // from class: X.0ApX
        @Override // X.C278750ApS
        public final String LIZ(Map<String, String> map) {
            return "";
        }

        @Override // X.C278750ApS
        public final String LIZJ(Map map) {
            return "enter_auto_hot";
        }

        @Override // X.C278750ApS
        public final String LIZIZ(Map<String, String> map) {
            this.LJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(TTLiveSDKContext.getLiveHostDomain());
            sb.append("/webcast/feed/?style=2&channel_id=94349532216");
            return StringBuilderCache.release(sb);
        }
    };
}
