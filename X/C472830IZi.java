package X;

import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.InnerEventHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472830IZi implements ForeBackgroundService.ForeBackgroundListener {
    public final boolean LIZ;
    public final String LIZIZ;
    public final C472840IZj LIZJ;
    public final boolean LIZLLL;
    public int LJ;
    public final long LJFF;
    public boolean LJI;
    public int LJII;
    public long LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public final /* synthetic */ TTWebViewService LJIILIIL;

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
    public final void onBackgroundOverLimitTime() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
    public final void onForeground() {
    }

    public final long LIZ() {
        return SystemClock.elapsedRealtime() - this.LJFF;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
    public final void onBackground() {
        if (!this.LJI) {
            BdpAppContext appContext = this.LJIILIIL.getAppContext();
            boolean z = this.LIZ;
            String str = this.LIZIZ;
            int i = this.LIZJ.LIZLLL;
            long jLIZ = LIZ();
            boolean z2 = this.LIZLLL;
            int i2 = this.LJ;
            int i3 = this.LJII;
            int i4 = this.LJIILIIL.pullSettingsDuration;
            C472840IZj c472840IZj = this.LIZJ;
            InnerEventHelper.mpHotReloadResult(appContext, "enter_background", "", z, str, i, jLIZ, z2, i2, false, i3, i4, c472840IZj.LJII, c472840IZj.LIZIZ, false, null, null, null);
            this.LJI = true;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{IsFirstScreen: ");
        sb.append(this.LIZ);
        sb.append(", StartTime: ");
        sb.append(this.LJFF);
        sb.append(", NthTry: ");
        sb.append(this.LJ);
        sb.append(", PageUrl: ");
        sb.append(this.LIZIZ);
        sb.append(", IsFirstTimeInLifeCycle: ");
        sb.append(this.LIZLLL);
        sb.append(", hotReloadConfig:");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C472830IZi(TTWebViewService tTWebViewService, boolean z, String pageUrl, C472840IZj config, boolean z2) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIILIIL = tTWebViewService;
        this.LIZ = z;
        this.LIZIZ = pageUrl;
        this.LIZJ = config;
        this.LIZLLL = z2;
        this.LJ = 1;
        this.LJFF = SystemClock.elapsedRealtime();
        this.LJII = -1;
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = -1;
        this.LJIIJ = -1L;
        this.LJIIJJI = -1L;
        this.LJIIL = 1;
    }
}
