package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194201AnP implements IDspPluginGlueService {
    public static final C2194201AnP LIZ = new C2194201AnP();

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final void LIZ(String lunaSongId) {
        Intrinsics.checkNotNullParameter(lunaSongId, "lunaSongId");
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final ILunaPreloadService LIZLLL() {
        EnsureManager.ensureNotReachHere("should not get ILunaPreloadService when luna part is not loaded");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final InterfaceC2195421ApN LJI() {
        EnsureManager.ensureNotReachHere("should not get LunaRiskInfoUpdateService when luna part is not loaded");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final ILunaPlayActionReportService LIZJ(PageContext pageContext) {
        EnsureManager.ensureNotReachHere("should not get ILunaPlayActionReportService when luna part is not loaded");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final void LIZIZ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("is_downloading", "0");
        builder.appendParam("is_downloaded_luna", "0");
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final InterfaceC2192231AkE LJFF(HashMap<String, String> map, PageContext pageContext) {
        EnsureManager.ensureNotReachHere("should not get LunaCommonEventLoggerService when luna part is not loaded");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final EventMapBuilder LJ(EventMapBuilder eventMapBuilder, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        EnsureManager.ensureNotReachHere("should not appendMiniLunaCommonData when luna part is not loaded");
        return eventMapBuilder;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final C2194521Anv LJII(NetMediaResource src, C2189241AfP playlistType, Integer num, String logId) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        Intrinsics.checkNotNullParameter(logId, "logId");
        EnsureManager.ensureNotReachHere("should not use this default impl");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final EventMapBuilder LJIIIIZZ(EventMapBuilder eventMapBuilder, MDLunaDataSource mdDataSource, PlayMode playMode, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(mdDataSource, "mdDataSource");
        EnsureManager.ensureNotReachHere("should not appendMiniLunaPlayParams when luna part is not loaded");
        return eventMapBuilder;
    }
}
