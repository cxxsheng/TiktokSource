package X;

import com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;

/* renamed from: X.13Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20057513Te {
    public static final /* synthetic */ C20057513Te LIZ = new C20057513Te();

    public static IPlayerEventReportService LIZ() {
        return (IPlayerEventReportService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.playereventreporter.service.PlayerReportServiceWrapper");
    }
}
