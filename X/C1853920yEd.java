package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.im.service.service.ActionType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853920yEd {
    public static final C1853930yEe LIZ(C1853940yEf c1853940yEf) {
        Intrinsics.checkNotNullParameter(c1853940yEf, "<this>");
        ActionType actionType = c1853940yEf.LIZIZ;
        if (actionType == null) {
            actionType = ActionType.ACTION_TYPE_UNKNOWN;
        }
        return new C1853930yEe(actionType, c1853940yEf.LIZLLL, c1853940yEf.LJ, new Rect(), c1853940yEf.LJFF);
    }
}
