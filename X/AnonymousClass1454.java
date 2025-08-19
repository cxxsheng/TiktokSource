package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.ad.MLVideoMidAdServiceImpl;
import com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1454, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1454 implements IMLVideoMidAdService {
    public static final AnonymousClass1454 LIZIZ = new AnonymousClass1454();
    public final /* synthetic */ IMLVideoMidAdService LIZ;

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final Aweme LIZ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        return this.LIZ.LIZ(fragmentActivity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final Pair<List<EpisodeHighlight>, Long> LIZIZ(Aweme aweme, long j, long j2) {
        return this.LIZ.LIZIZ(aweme, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final InterfaceC1684460tpJ LIZJ(FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        return this.LIZ.LIZJ(fragmentActivity, aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final InterfaceC1684460tpJ LIZLLL(AnonymousClass1450 midAdParam, boolean z) {
        Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
        return this.LIZ.LIZLLL(midAdParam, z);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJ(Aweme aweme, String eventType, String previousPage, String source, boolean z) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJ(aweme, eventType, previousPage, source, z);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJI(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2) {
        this.LIZ.LJI(fragmentActivity, str, aweme, aweme2);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJII(FragmentActivity fragmentActivity, Aweme aweme) {
        this.LIZ.LJII(fragmentActivity, aweme);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIIIIZZ(FragmentActivity fragmentActivity, InterfaceC1684460tpJ controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ.LJIIIIZZ(fragmentActivity, controller);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIIIZ(Context context, Aweme mainAweme, View mainVideoView, Aweme adAweme, View adVideoView, View view, boolean z, String logTag) {
        Intrinsics.checkNotNullParameter(mainAweme, "mainAweme");
        Intrinsics.checkNotNullParameter(mainVideoView, "mainVideoView");
        Intrinsics.checkNotNullParameter(adAweme, "adAweme");
        Intrinsics.checkNotNullParameter(adVideoView, "adVideoView");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.LIZ.LJIIIZ(context, mainAweme, mainVideoView, adAweme, adVideoView, view, z, logTag);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final Aweme LJIIJ(FragmentActivity activity, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIJ(activity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJIIJJI(Aweme aweme, String str) {
        return this.LIZ.LJIIJJI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIIL(FragmentActivity fragmentActivity, InterfaceC1684460tpJ controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ.LJIIL(fragmentActivity, controller);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final int LJIILIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i) {
        return this.LIZ.LJIILIIL(fragmentActivity, str, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJIILJJIL(fragmentActivity, source);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJIILL(Aweme aweme, String str) {
        return this.LIZ.LJIILL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final String LJIILLIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i, float f) {
        return this.LIZ.LJIILLIIL(fragmentActivity, str, aweme, i, f);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final float LJIJ(FragmentActivity fragmentActivity, String str, Aweme aweme, float f) {
        return this.LIZ.LJIJ(fragmentActivity, str, aweme, f);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIJI(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        this.LIZ.LJIJI(fragmentActivity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJIJJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        this.LIZ.LJIJJ(fragmentActivity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final long LJIJJLI(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        return this.LIZ.LJIJJLI(fragmentActivity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final boolean LJIL(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2) {
        return this.LIZ.LJIL(fragmentActivity, str, aweme, aweme2);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
    public final void LJJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJJ(source);
    }

    public AnonymousClass1454() {
        IMLVideoMidAdService iMLVideoMidAdServiceLJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMLVideoMidAdService.class, false);
        if (serviceFromMap != null) {
            iMLVideoMidAdServiceLJJI = (IMLVideoMidAdService) serviceFromMap;
        } else {
            iMLVideoMidAdServiceLJJI = MLVideoMidAdServiceImpl.LJJI();
        }
        this.LIZ = iMLVideoMidAdServiceLJJI == null ? new IMLVideoMidAdService() { // from class: X.1453
            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final Aweme LIZ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
                return aweme;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final Pair<List<EpisodeHighlight>, Long> LIZIZ(Aweme aweme, long j, long j2) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final InterfaceC1684460tpJ LIZJ(FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final InterfaceC1684460tpJ LIZLLL(AnonymousClass1450 midAdParam, boolean z) {
                Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJ(Aweme aweme, String eventType, String previousPage, String source, boolean z) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final boolean LJFF() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJI(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2) {
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJII(FragmentActivity fragmentActivity, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJIIIIZZ(FragmentActivity fragmentActivity, InterfaceC1684460tpJ controller) {
                Intrinsics.checkNotNullParameter(controller, "controller");
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJIIIZ(Context context, Aweme mainAweme, View mainVideoView, Aweme adAweme, View adVideoView, View view, boolean z, String logTag) {
                Intrinsics.checkNotNullParameter(mainAweme, "mainAweme");
                Intrinsics.checkNotNullParameter(mainVideoView, "mainVideoView");
                Intrinsics.checkNotNullParameter(adAweme, "adAweme");
                Intrinsics.checkNotNullParameter(adVideoView, "adVideoView");
                Intrinsics.checkNotNullParameter(logTag, "logTag");
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final Aweme LJIIJ(FragmentActivity activity, Aweme aweme, String str) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return aweme;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final boolean LJIIJJI(Aweme aweme, String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJIIL(FragmentActivity fragmentActivity, InterfaceC1684460tpJ controller) {
                Intrinsics.checkNotNullParameter(controller, "controller");
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final int LJIILIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i) {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJIILJJIL(FragmentActivity fragmentActivity, String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final boolean LJIILL(Aweme aweme, String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final String LJIILLIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i, float f) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final String LJIIZILJ() {
                return "none";
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final float LJIJ(FragmentActivity fragmentActivity, String str, Aweme aweme, float f) {
                return f;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJIJI(FragmentActivity fragmentActivity, Aweme aweme, String str) {
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJIJJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final long LJIJJLI(FragmentActivity fragmentActivity, Aweme aweme, String str) {
                return 0L;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final boolean LJIL(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.longvideoplus.ad.api.IMLVideoMidAdService
            public final void LJJ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }
        } : iMLVideoMidAdServiceLJJI;
    }
}
