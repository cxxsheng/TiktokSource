package X;

import com.ss.android.ugc.aweme.account.business.common.Step;

/* renamed from: X.0V3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795670V3a {
    public static Step LIZ(int i) {
        Step step = Step.map.get(Integer.valueOf(i));
        if (step == null) {
            return Step.NONE;
        }
        return step;
    }
}
