package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.143X, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C143X {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL() {
        LIZJ("FollowNitaPreloader preLoadView enter");
        if (!C3110012j.LIZ && !C202377140m.LIZIZ) {
            return;
        }
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView("FollowNitaView")) {
            return;
        }
        LIZJ("FollowNitaPreloader preLoadView start");
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.1BEL
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "FollowNitaView";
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
                return new int[]{R.layout.__res_0x7f0d11d1, R.layout.__res_0x7f0d11c7, R.layout.__res_0x7f0d11ce, R.layout.__res_0x7f0d11ca, R.layout.__res_0x7f0d0888};
            }
        });
        nita.preCreateView("FollowNitaView", 1, null);
    }

    public static void LIZJ(String str) {
        CrashlyticsWrapper.log("FollowPreload", str);
    }

    public static boolean LIZIZ(int i) {
        Nita.INSTANCE.getClass();
        return Nita.LJIIJJI(i, null, "FollowNitaView");
    }

    public static View LIZ(Activity activity, int i) {
        if (activity == null) {
            return null;
        }
        if (!C3110012j.LIZ && !C202377140m.LIZIZ) {
            return null;
        }
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("FollowNitaView")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FollowViewPreloader layoutId=");
            sb.append(i);
            sb.append(", nitaView not ready");
            LIZJ(StringBuilderCache.release(sb));
            return null;
        }
        View reuseViewWithActvity = ((AbsGlobalNitaView) nita.getNitaView("FollowNitaView")).getReuseViewWithActvity(i, activity, true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FollowViewPreloader layoutId=");
        sb2.append(i);
        sb2.append(", view=");
        sb2.append(reuseViewWithActvity);
        LIZJ(StringBuilderCache.release(sb2));
        return reuseViewWithActvity;
    }
}
