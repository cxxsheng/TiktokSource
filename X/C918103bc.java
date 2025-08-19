package X;

import android.R;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.AniType;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeUseBottomTabApiExp;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeAnimateHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C918103bc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, boolean z, InterfaceC904803Yt interfaceC904803Yt) {
        C03XX c03xxLIZ;
        AniType aniType;
        if (((Boolean) FeedPauseModeUseBottomTabApiExp.LIZ.getValue()).booleanValue()) {
            InterfaceC918303be bottomTabCoverAbility = EzHomePage.INSTANCE.getBottomTabCoverAbility();
            if (bottomTabCoverAbility != null) {
                if (z) {
                    aniType = AniType.ALPHA;
                } else {
                    aniType = null;
                }
                bottomTabCoverAbility.KY(new C951803h3(view, aniType));
            }
        } else {
            Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
            FeedPauseModeAnimateHelper.LIZJ(view, z);
        }
        if (!interfaceC904803Yt.LJFF() && (c03xxLIZ = interfaceC904803Yt.LIZ()) != null) {
            c03xxLIZ.onShow();
        }
    }

    public static void LIZ(FragmentActivity activity, View view, InterfaceC904803Yt module, boolean z, String method) {
        View viewFindViewById;
        C03XX c03xxLIZ;
        AniType aniType;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(method, "method");
        if (((Boolean) FeedPauseModeUseBottomTabApiExp.LIZ.getValue()).booleanValue()) {
            InterfaceC918303be bottomTabCoverAbility = EzHomePage.INSTANCE.getBottomTabCoverAbility();
            if (bottomTabCoverAbility != null) {
                if (z) {
                    aniType = AniType.ALPHA;
                } else {
                    aniType = null;
                }
                bottomTabCoverAbility.KY(new C951803h3(null, aniType));
            }
        } else if (view == null && ((viewFindViewById = activity.findViewById(R.id.content)) == null || (view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, com.ss.android.ugc.aweme.R.id.iit)) == null)) {
            return;
        } else {
            FeedPauseModeAnimateHelper.LIZ(view, true, z);
        }
        if (!module.LJFF() && (c03xxLIZ = module.LIZ()) != null) {
            c03xxLIZ.LIZIZ(method);
        }
    }
}
