package X;

import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ListenAwemeComponent;
import com.ss.android.ugc.aweme.listen.ListenAwemeServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091730ePI {
    @JvmStatic
    public static boolean LIZ(C1091720ePH c1091720ePH) {
        if (c1091720ePH.LIZ == null || !ListenAwemeServiceImpl.LJIILIIL().LIZLLL().contains(c1091720ePH.LIZ) || FeedPinchService.INSTANCE.isPinchStablePage(ActivityStack.getTopActivity(), c1091720ePH.LIZ)) {
            return false;
        }
        if ((Intrinsics.areEqual(c1091720ePH.LIZ, "personal_homepage") || Intrinsics.areEqual(c1091720ePH.LIZ, "others_homepage")) && ListenAwemeComponent.o.contains(c1091720ePH.LIZIZ)) {
            return false;
        }
        if (Intrinsics.areEqual(c1091720ePH.LIZ, "general_search") && Intrinsics.areEqual(c1091720ePH.LIZJ, "search_result_all_cover")) {
            return false;
        }
        return true;
    }
}
