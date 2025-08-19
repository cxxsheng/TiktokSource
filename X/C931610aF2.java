package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aF2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931610aF2 {
    public static C931600aF1 LIZ(Object obj, LiveSkyLightBizType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C931620aF3.LIZ[type.ordinal()];
        FeedItem feedItem = null;
        C930420aD7 c930420aD7 = null;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            C931600aF1 c931600aF1 = new C931600aF1();
            if (obj instanceof C930420aD7) {
                c930420aD7 = (C930420aD7) obj;
            }
            c931600aF1.LIZIZ = c930420aD7;
            c931600aF1.LIZJ = type;
            return c931600aF1;
        }
        C931600aF1 c931600aF12 = new C931600aF1();
        if (obj instanceof FeedItem) {
            feedItem = (FeedItem) obj;
        }
        c931600aF12.LIZ = feedItem;
        c931600aF12.LIZJ = type;
        return c931600aF12;
    }
}
