package X;

import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.model.GPTrackDataType;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19695611ux {
    public static final GPViewTrackData LIZ(String name, Map<String, ? extends Object> attrs, boolean z, TrackRegisterStrategy trackRegisterStrategy) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new GPViewTrackData(name, attrs, GPViewTrackType.CHILD_VIEW, GPTrackDataType.MODULE, new HashMap(), new HashMap(), z, new WeakReference(trackRegisterStrategy));
    }

    public static final GPViewTrackData LIZIZ(String name, Map<String, ? extends Object> attrs, Map<String, ? extends Object> routerData, boolean z, TrackRegisterStrategy trackRegisterStrategy) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(routerData, "routerData");
        return new GPViewTrackData(name, attrs, GPViewTrackType.ROOT_VIEW, GPTrackDataType.PAGE, routerData, new HashMap(), z, new WeakReference(trackRegisterStrategy));
    }
}
