package X;

import android.app.Activity;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328880kZn {
    public static C1328930kZs LIZ(Activity activity) {
        C1328930kZs c1328930kZs;
        FrameLayout frameLayoutLJFF = C1257830ijC.LIZ.LIZ().LJFF(activity);
        if (frameLayoutLJFF != null) {
            c1328930kZs = (C1328930kZs) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLJFF, R.id.efg);
        } else {
            c1328930kZs = null;
        }
        if (!(c1328930kZs instanceof C1328930kZs)) {
            return null;
        }
        return c1328930kZs;
    }

    public static void LIZIZ(Activity activity, Challenge challenge, String str, List list, SimpleAdInfo simpleAdInfo, int i) {
        if ((i & 64) != 0) {
            simpleAdInfo = null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZ(activity) == null) {
            C1328930kZs c1328930kZs = new C1328930kZs(activity);
            c1328930kZs.setId(R.id.efg);
            SceneContextHookUtil.setViewInvokePoint(c1328930kZs, "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.ChallengeDescPopUpView$Companion.init()");
            c1328930kZs.r = challenge;
            c1328930kZs.s = str;
            c1328930kZs.f3197t = list;
            c1328930kZs.v = simpleAdInfo;
            C1257830ijC c1257830ijC = C1257830ijC.LIZ;
            c1257830ijC.LIZ().LIZJ(list);
            FrameLayout frameLayoutLJFF = c1257830ijC.LIZ().LJFF(activity);
            if (frameLayoutLJFF != null) {
                frameLayoutLJFF.addView(c1328930kZs);
            }
        }
    }
}
