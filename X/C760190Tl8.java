package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;

/* renamed from: X.0Tl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760190Tl8 {
    public static final /* synthetic */ C760190Tl8 LIZ = new C760190Tl8();

    public static MainTrackMode LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return MainTrackMode.NORMAL;
            }
            if (num.intValue() == 1) {
                return MainTrackMode.LIVE;
            }
            if (num.intValue() == 2) {
                return MainTrackMode.LOOP;
            }
            if (num.intValue() == 3) {
                return MainTrackMode.STATIC;
            }
        }
        return MainTrackMode.NORMAL;
    }
}
