package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FallCardStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Leb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552300Leb {
    public static final boolean LIZJ(Aweme aweme) {
        FallCardStruct fallCardStruct;
        if (aweme == null || (fallCardStruct = aweme.fallCardStruct) == null || !fallCardStruct.isTidy) {
            return false;
        }
        return true;
    }

    public static final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String str = (String) aweme.getOtherParam("REQUEST_METHOD");
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final long LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Long l = (Long) aweme.getOtherParam("RESPONSE_TIME");
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public static final void LIZLLL(View view, int i) {
        if (view == null) {
            return;
        }
        view.getLayoutParams().height = i;
        view.requestLayout();
    }

    public static final void LJ(Aweme aweme, String value) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        aweme.putOtherParams("REQUEST_METHOD", value);
    }

    public static final void LJFF(long j, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("RESPONSE_TIME", Long.valueOf(j));
    }
}
