package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.interaction.barrage.exps.FixBarrageModeCleanMode;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageRootModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384210m12 implements InterfaceC1384310m1C {
    public static final C1384210m12 LIZ = new C1384210m12();

    @Override // X.InterfaceC1384310m1C
    public final boolean LJ() {
        List<String> list = C1075270dyk.LIZ;
        return C1075270dyk.LIZ();
    }

    @Override // X.InterfaceC1384310m1C
    public final boolean LJFF() {
        return C1075270dyk.LIZIZ();
    }

    @Override // X.InterfaceC1384310m1C
    public final boolean LIZ() {
        return ((Boolean) FixBarrageModeCleanMode.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1384310m1C
    public final boolean LIZLLL(String str) {
        return C1388450m7s.LIZIZ(str);
    }

    public static void LJIIJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ALog.i("Barrage", content);
    }

    @Override // X.InterfaceC1384310m1C
    public final BarrageRootModule LIZIZ(View view) {
        if (view == null) {
            return null;
        }
        return new BarrageRootModule(view);
    }

    @Override // X.InterfaceC1384310m1C
    public final void LJIIIIZZ(boolean z) {
        List<String> list = C1075270dyk.LIZ;
        if (C1075270dyk.LIZ()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bullet_screen_switch_");
            sb.append(curUserId);
            Keva.getRepo(StringBuilderCache.release(sb)).storeBoolean("open", z);
        }
    }

    @Override // X.InterfaceC1384310m1C
    public final InterfaceC1384300m1B LIZJ(InterfaceC8240033r params, InterfaceC1384240m15 interfaceC1384240m15) {
        VideoViewHolderProducerParams videoViewHolderProducerParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof VideoViewHolderProducerParams) || (videoViewHolderProducerParams = (VideoViewHolderProducerParams) params) == null) {
            return null;
        }
        if (C19452010wl.LIZIZ.LIZLLL().LJ()) {
            return new C1384230m14(videoViewHolderProducerParams, interfaceC1384240m15);
        }
        if (videoViewHolderProducerParams.LJIIJJI.LIZ) {
            return new C1384230m14(videoViewHolderProducerParams, interfaceC1384240m15);
        }
        return new InterfaceC1384300m1B() { // from class: X.0m13
            @Override // X.InterfaceC1384300m1B
            public final void LIZ() {
            }

            @Override // X.InterfaceC1384300m1B
            public final void LIZIZ(VideoItemParams videoItemParams) {
            }

            @Override // X.InterfaceC1384300m1B
            public final void LIZJ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.InterfaceC1384300m1B
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC1384300m1B
            public final void LJ() {
            }

            @Override // X.InterfaceC1384300m1B
            public final void bind(Aweme aweme) {
            }

            @Override // X.InterfaceC1384300m1B
            public final void enterDislikeMode(boolean z) {
            }

            @Override // X.InterfaceC1384300m1B
            public final void init() {
            }

            @Override // X.InterfaceC1384300m1B
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC1384300m1B
            public final void onViewHolderSelected(int i) {
            }

            @Override // X.InterfaceC1384300m1B
            public final void openCleanMode(boolean z) {
            }

            @Override // X.InterfaceC1384300m1B
            public final void unBind() {
            }
        };
    }

    @Override // X.InterfaceC1384310m1C
    public final boolean LJIIIZ(Integer num, Integer num2, String str) {
        List<String> list = C1075270dyk.LIZ;
        return C1075270dyk.LIZJ(num, str, null, num2, false);
    }

    @Override // X.InterfaceC1384310m1C
    public final boolean LJII(Integer num, String str, Aweme aweme, Integer num2) {
        return C1075270dyk.LIZJ(num, str, aweme, num2, true);
    }

    @Override // X.InterfaceC1384310m1C
    public final boolean LJI(Integer num, String str, Aweme aweme, Integer num2) {
        if (C1075270dyk.LIZJ(num, str, aweme, num2, true) && C1075270dyk.LIZIZ()) {
            return true;
        }
        return false;
    }
}
