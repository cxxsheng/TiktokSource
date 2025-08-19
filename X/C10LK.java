package X;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10LK, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10LK {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZLLL() {
        if (IMFlavorServiceImpl.LIZLLL().isLiveEnable()) {
            return R.string.__res_0x7f113113;
        }
        return R.string.__res_0x7f113112;
    }

    @JvmStatic
    public static final boolean LJII(Integer num) {
        if (num != null && num.intValue() == 128) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 128) {
            return false;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJJ(aweme)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final FlsFragmentTab LIZ(AwemeListPanelParams.ShareFeedStatus shareFeedStatus) {
        Intrinsics.checkNotNullParameter(shareFeedStatus, "shareFeedStatus");
        int i = C10LL.LIZIZ[shareFeedStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return FlsFragmentTab.None;
                    }
                    return FlsFragmentTab.Live;
                }
                return FlsFragmentTab.Favorite;
            }
            return FlsFragmentTab.Publish;
        }
        return FlsFragmentTab.Recommend;
    }

    @JvmStatic
    public static final int LIZIZ(FlsFragmentTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        int i = C10LL.LIZ[tab.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return 0;
                    }
                    return R.drawable.__res_0x7f081faf;
                }
                return R.drawable.__res_0x7f081fb2;
            }
            return R.drawable.__res_0x7f081fb0;
        }
        return R.drawable.__res_0x7f081fb1;
    }

    public static float LIZJ(Float f) {
        if (f != null) {
            f.floatValue();
            Iterator<T> it = VideoSpeedService.LJIIL().LIZ().iterator();
            while (it.hasNext()) {
                float fFloatValue = ((Number) it.next()).floatValue();
                if (Math.abs(f.floatValue() - fFloatValue) < 0.01f) {
                    return fFloatValue;
                }
            }
            return 1.0f;
        }
        return 1.0f;
    }

    @JvmStatic
    public static final String LJ(FlsFragmentTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        switch (C10LL.LIZ[tab.ordinal()]) {
            case 1:
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1130b4);
                Intrinsics.checkNotNull(strLJFF);
                return strLJFF;
            case 2:
                String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1130b3);
                Intrinsics.checkNotNull(strLJFF2);
                return strLJFF2;
            case 3:
                String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f1130b6);
                Intrinsics.checkNotNull(strLJFF3);
                return strLJFF3;
            case 4:
                String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f1130b2);
                Intrinsics.checkNotNull(strLJFF4);
                return strLJFF4;
            case 5:
                String strLJFF5 = C817760Vvn.LJFF(R.string.__res_0x7f1130b5);
                Intrinsics.checkNotNull(strLJFF5);
                return strLJFF5;
            case 6:
                String strLJFF6 = C817760Vvn.LJFF(R.string.__res_0x7f1130b5);
                Intrinsics.checkNotNull(strLJFF6);
                return strLJFF6;
            default:
                return "";
        }
    }

    @JvmStatic
    public static final void LJFF(Context context, View view) {
        Object systemService;
        IBinder windowToken = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (view != null) {
                windowToken = view.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }
}
