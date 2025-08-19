package X;

import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20098613dl implements IPlayerEventReportService {
    public static final C20098613dl LIZJ = new C20098613dl();
    public final /* synthetic */ IPlayerEventReportService LIZIZ;

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZ(String str, String str2) {
        this.LIZIZ.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZIZ(String str, VideoInfo videoInfo) {
        this.LIZIZ.LIZIZ(str, videoInfo);
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZJ(String str, C20112713g2 videoPlayStopInfo) {
        Intrinsics.checkNotNullParameter(videoPlayStopInfo, "videoPlayStopInfo");
        this.LIZIZ.LIZJ(str, videoPlayStopInfo);
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZLLL(String str, C20098413dj vps) {
        Intrinsics.checkNotNullParameter(vps, "vps");
        this.LIZIZ.LIZLLL(str, vps);
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LJ(String str, C20112513g0 vff) {
        Intrinsics.checkNotNullParameter(vff, "vff");
        this.LIZIZ.LJ(str, vff);
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LJFF(C20112613g1 c20112613g1, String str, boolean z, boolean z2) {
        this.LIZIZ.LJFF(c20112613g1, str, z, z2);
    }

    public C20098613dl() {
        Object compatService = ServiceManager.getCompatService("com.ss.android.ugc.aweme.playereventreporter.service.PlayerReportServiceWrapper");
        Intrinsics.checkNotNull(compatService);
        this.LIZIZ = (IPlayerEventReportService) compatService;
    }
}
