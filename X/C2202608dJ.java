package X;

import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.08dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2202608dJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object obj) {
        if (obj == null) {
            return;
        }
        TeenTrackMobHelper.LIZ.trackEvent(obj, "change_speed_mode", CollectionsKt__CollectionsKt.mutableListOf("enter_from", "group_id", "author_id", "speed_mode", "pinch_zoom", "enter_method", "is_landscape_status"));
    }
}
