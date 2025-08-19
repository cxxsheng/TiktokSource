package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.10pS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19406710pS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivity).fl1("USER") == null && AccountProxyService.userService().isLogin()) {
                LIZIZ(context);
                LIZJ(context);
            }
        }
    }

    public static void LIZIZ(Context context) {
        Nita nita = Nita.INSTANCE;
        nita.getClass();
        if (Nita.LJIIJJI(R.layout.__res_0x7f0d2ab6, null, "ProfileMyPageNitaView")) {
            return;
        }
        Log.d("ProfileViewPreloadUtils", "preloadMyPageNitaView");
        Nita.LJ(null, "ProfileMyPageNitaView");
        nita.addNitaView(new C19406610pR());
        nita.preCreateView("ProfileMyPageNitaView", 1, context);
    }

    public static void LIZJ(Context context) {
        Nita nita = Nita.INSTANCE;
        int iLIZJ = PandaViewUtils.LIZJ();
        nita.getClass();
        if (Nita.LIZIZ("ProfileAwemeHolderNitaView", iLIZJ, null) == 18) {
            return;
        }
        Log.d("ProfileViewPreloadUtils", "preloadProfileAwemeHolderNitaView");
        Nita.LJ(null, "ProfileAwemeHolderNitaView");
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.10pT
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return R.style.__res_0x7f1200b0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "ProfileAwemeHolderNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return C934170aJA.LIZ;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{PandaViewUtils.LIZJ()};
            }
        });
        nita.preCreateView("ProfileAwemeHolderNitaView", 18, context);
    }

    public static void LIZLLL(Context context) {
        Nita nita = Nita.INSTANCE;
        nita.getClass();
        if (!Nita.LJIIJJI(R.layout.__res_0x7f0d2ace, null, "ProfileUserPageNitaView")) {
            Log.d("ProfileViewPreloadUtils", "preloadUserNitaView");
            Nita.LJ(null, "ProfileUserPageNitaView");
            nita.addNitaView(new C19406510pQ());
            nita.preCreateView("ProfileUserPageNitaView", 1, context);
        }
        LIZJ(context);
    }
}
