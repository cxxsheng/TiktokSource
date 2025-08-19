package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2381509Es {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, RelatedVideoViewModel relatedVideoViewModel) {
        NextLiveData<C1686330tsK> nextLiveData;
        C1686330tsK value;
        if (aweme == null && (relatedVideoViewModel == null || (nextLiveData = relatedVideoViewModel.d) == null || (value = nextLiveData.getValue()) == null || (aweme = value.a) == null)) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                aweme = iAwemeServiceLJIJI.getAwemeById(null);
            } else {
                aweme = null;
            }
        }
        boolean z = false;
        if (aweme != null) {
            if (aweme.isCopyRightLongVideo() && aweme.lvideoBrief != null) {
                z = true;
            }
            return !z;
        }
        if (!Intrinsics.areEqual((Object) null, "medium_video")) {
            return false;
        }
        return true;
    }
}
