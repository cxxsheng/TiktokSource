package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10WB, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10WB {
    public static final boolean LIZ() {
        return !HomepageCommonService.LJII().LJIJJLI();
    }

    public static final MyPandaFragment LIZIZ(C112J c112j) {
        Intrinsics.checkNotNullParameter(c112j, "<this>");
        LifecycleOwner lifecycleOwner = c112j.LIZIZ;
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment");
        return (MyPandaFragment) lifecycleOwner;
    }

    public static final MyProfileGuideWidget LIZJ(C112J c112j) {
        BasePandaFragment basePandaFragment;
        C10TZ c10tz;
        PandaMyRoot pandaMyRoot;
        Intrinsics.checkNotNullParameter(c112j, "<this>");
        LifecycleOwner lifecycleOwner = c112j.LIZIZ;
        if (!(lifecycleOwner instanceof MyPandaFragment) || (basePandaFragment = (BasePandaFragment) lifecycleOwner) == null || (c10tz = basePandaFragment.f) == null || (pandaMyRoot = (PandaMyRoot) c10tz.LIZLLL(PandaMyRoot.class)) == null) {
            return null;
        }
        return pandaMyRoot.x;
    }
}
