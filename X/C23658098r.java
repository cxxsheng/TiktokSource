package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23658098r {
    public static final InterfaceC679930Qey LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(activity, 4415);
        return CreativeStyleProgressFactory.LIZ(activity, 1533, creativeStyleProgressBuilder);
    }
}
