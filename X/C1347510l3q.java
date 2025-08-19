package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;

/* renamed from: X.0l3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347510l3q {
    public static final String LIZ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        C1348260l53 c1348260l53 = (C1348260l53) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(new C1348230l50(aweme, UGCMonitor.EVENT_COMMENT), null, C1348260l53.class);
        if (c1348260l53 == null) {
            return null;
        }
        return c1348260l53.LIZ();
    }
}
