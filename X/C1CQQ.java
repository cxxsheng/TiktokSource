package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SkylightLiveCircleView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQQ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CQQ {
    public final Map<String, C2234351CQk> LIZ = new LinkedHashMap();

    public final void LIZ(String key, C2234361CQl value, SkylightLiveCircleView view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        String strLJFF = C2234381CQn.LJFF(key);
        if (Intrinsics.areEqual(strLJFF, "circle_start_color")) {
            this.LIZ.put(strLJFF, value);
        } else if (Intrinsics.areEqual(strLJFF, "circle_end_color")) {
            this.LIZ.put(strLJFF, value);
        }
    }
}
