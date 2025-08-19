package X;

import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;

/* renamed from: X.0cTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017460cTV {
    public static PythiaPerfLevel LIZ(int i) {
        for (PythiaPerfLevel pythiaPerfLevel : PythiaPerfLevel.values()) {
            if (pythiaPerfLevel.getLevel() == i) {
                return pythiaPerfLevel;
            }
        }
        return PythiaPerfLevel.STABLE;
    }
}
