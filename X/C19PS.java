package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19PS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19PS {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        HotListStruct hotListStruct;
        if (aweme == null || (hotListStruct = aweme.getHotListStruct()) == null || hotListStruct.getType() != 12) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(Fragment fragment, String str) {
        Boolean value;
        if (fragment == null || !TextUtils.equals(str, "homepage_trending")) {
            return false;
        }
        IHotSpotFeedService.Companion.getClass();
        if (!C1331610keC.LIZIZ.hotspotXTabUseMustSee() || !(fragment instanceof FullScreenFeedFragment) || (value = ((C1009230cGE) ViewModelProviders.of(fragment).get(C1009230cGE.class)).p.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }
}
