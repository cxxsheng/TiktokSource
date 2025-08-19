package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121520fBL extends C1B6Z {
    public final String b;
    public final String c;
    public final String d;
    public boolean e;
    public final C1121510fBK f;

    @Override // X.C1B6Z
    public final void LJIILL() {
        C1121510fBK c1121510fBK = this.f;
        IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
        iDesktopAppServiceLJIIZILJ.LJIILL(this.b, this.c, c1121510fBK);
        iDesktopAppServiceLJIIZILJ.LJIILL(this.b, this.d, c1121510fBK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0fBK] */
    public C1121520fBL(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "mv_channel_scene";
        this.c = "list_idle";
        this.d = "back_tab";
        this.f = new InterfaceC1110430etS() { // from class: X.0fBK
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK c1110350etK, String str) {
                C1105450elQ.LJFF(c1110350etK, str);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
                boolean zLJJ = this.a.LJJ(sceneInfo);
                if (zLJJ) {
                    this.a.e = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDesktopAppGuideShow,meetCondition:");
                sb.append(zLJJ);
                sb.append(",playingOnDeskTopShow:");
                sb.append(this.a.e);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                C1105450elQ.LIZ(sceneInfo, desktopAppGuideClickInfo);
                if (Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "close") || Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "cancel")) {
                    boolean zLJJ = this.a.LJJ(sceneInfo);
                    if (zLJJ && this.a.e) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        this.a.e = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopAppGuideClick,meetCondition:");
                    sb.append(zLJJ);
                    sb.append(",playingOnDeskTopShow:");
                    sb.append(this.a.e);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                }
                C21331418Td.LIZIZ("onDesktopAppGuideClick, clickTarget:" + desktopAppGuideClickInfo.LIZJ);
            }
        };
    }

    public final boolean LJJ(C1110350etK c1110350etK) {
        if (Intrinsics.areEqual(c1110350etK.LIZLLL.LIZ, this.b) && Intrinsics.areEqual(c1110350etK.LIZLLL.LIZJ, "media_half_screen")) {
            if (Intrinsics.areEqual(c1110350etK.LIZLLL.getEnterFrom(), this.c) || Intrinsics.areEqual(c1110350etK.LIZLLL.getEnterFrom(), this.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1121510fBK c1121510fBK = this.f;
        IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
        iDesktopAppServiceLJIIZILJ.LJIILIIL(this.b, this.c, c1121510fBK);
        iDesktopAppServiceLJIIZILJ.LJIILIIL(this.b, this.d, c1121510fBK);
    }
}
