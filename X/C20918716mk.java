package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;

/* renamed from: X.16mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20918716mk {
    public static final PlayMode LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return PlayMode.PERSONAL_PK;
            }
            if (num.intValue() == 2) {
                return PlayMode.TEAM_PK;
            }
        }
        return PlayMode.PERSONAL_PK;
    }
}
