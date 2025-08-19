package X;

import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.Surface;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.video.report.VideoReporter;
import com.tt.miniapp.view.webcore.ComponentConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CCF, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CCF extends TTWebViewPlugin {
    public static final List<String> LJIILLIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"canvas", "rtc-room", UGCMonitor.TYPE_VIDEO, "camera", "map", "live-player", "lynx-view"});
    public final String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final Integer LJII;
    public C1CCL LJIIIIZZ;
    public C1CCN LJIIIZ;
    public Function1<? super Integer, Unit> LJIIJ;
    public final boolean LJIIJJI;
    public volatile boolean LJIIL;
    public final C1CCE LJIILIIL;
    public final long LJIILJJIL;
    public long LJIILL;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final /* bridge */ /* synthetic */ Object get(String str) {
        return null;
    }

    public final C1CCE LIZLLL() {
        C1CCE c1cce = this.LJIILIIL;
        String str = this.LIZIZ;
        c1cce.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1cce.LIZ = str;
        C1CCE c1cce2 = this.LJIILIIL;
        c1cce2.LIZIZ = this.LJ;
        c1cce2.LIZJ = this.LJI;
        c1cce2.LIZLLL = this.LJIIL;
        C1CCE c1cce3 = this.LJIILIIL;
        c1cce3.LJ = this.LJII;
        c1cce3.LJI = this.LJIILJJIL;
        c1cce3.LJII = this.LJIILL;
        return c1cce3;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1CCF(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CCF.<init>(java.lang.Object):void");
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final synchronized boolean inform(String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" inform ");
        sb.append(str);
        sb.append(" with ");
        sb.append(obj);
        BdpLogger.i("NativeComponentPlugin", StringBuilderCache.release(sb));
        if (this.LJIIL) {
            return false;
        }
        return super.inform(str, obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0166 -> B:86:0x0171). Please report as a decompilation issue!!! */
    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final boolean execute(String str, Bundle bundle) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" execute ");
        sb.append(str);
        sb.append(" with ");
        sb.append(bundle);
        BdpLogger.i("NativeComponentPlugin", StringBuilderCache.release(sb));
        if (str != null) {
            switch (str.hashCode()) {
                case -1578775461:
                    if (str.equals("updateGeometry")) {
                        if (bundle == null) {
                            return true;
                        }
                        int i = bundle.getInt("x");
                        int i2 = bundle.getInt("y");
                        int i3 = bundle.getInt("width");
                        int i4 = bundle.getInt("height");
                        C1CCL c1ccl = this.LJIIIIZZ;
                        if (c1ccl == null) {
                            return true;
                        }
                        c1ccl.LIZJ(i, i2, i3, i4);
                        return true;
                    }
                    break;
                case -1078906186:
                    if (str.equals("updatePreCreate")) {
                        if (bundle == null || bundle.getInt("state") != 2) {
                            return true;
                        }
                        this.LJI = true;
                        Object objQuery = query("attributes");
                        Intrinsics.checkNotNull(objQuery, "null cannot be cast to non-null type kotlin.String");
                        String strOptString = new JSONObject((String) objQuery).optString("embed-id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonAttribute.optString(\"embed-id\")");
                        this.LIZJ = strOptString;
                        C1CCN c1ccn = this.LJIIIZ;
                        if (c1ccn == null) {
                            return true;
                        }
                        c1ccn.LIZ(this.LIZIZ, strOptString, this.LIZLLL);
                        return true;
                    }
                    break;
                case 233285250:
                    if (str.equals("reportExcpInfo")) {
                        if (bundle == null || (string = bundle.getString("errorInfo")) == null) {
                            return true;
                        }
                        JsonUtils.Companion companion = JsonUtils.Companion;
                        companion.forEachJSONObject(companion.safeToJsonArray(string), new ALambdaS931S0100000_47(this, 45));
                        return true;
                    }
                    break;
                case 422260814:
                    if (str.equals("needKeepPlugin")) {
                        return true;
                    }
                    break;
                case 1120433643:
                    if (str.equals("setSurface")) {
                        if (this.LJIIJJI) {
                            Object objQuery2 = query("surfaceTexture");
                            Object objQuery3 = query("surface");
                            if ((objQuery2 instanceof SurfaceTexture) && (objQuery3 instanceof Surface)) {
                                this.LJIILL = System.currentTimeMillis();
                                C1CCL c1ccl2 = this.LJIIIIZZ;
                                if (c1ccl2 != null) {
                                    c1ccl2.LIZ((SurfaceTexture) objQuery2);
                                }
                            }
                            Integer num = this.LJII;
                            if (num != null && num.intValue() > 0) {
                                VideoReporter.Companion.reportPreCreatedSurface(this.LJII.intValue(), null);
                            }
                            try {
                                VideoReporter.Companion companion2 = VideoReporter.Companion;
                                companion2.reportSurfaceStep("receivedSurface", "", "", null);
                                if ((objQuery2 instanceof SurfaceTexture) && (objQuery3 instanceof Surface)) {
                                    if (this.LJIIIIZZ == null) {
                                        companion2.reportSurfaceError(2, "eventListener is null", null);
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("surface type error, ");
                                    sb2.append(objQuery2);
                                    sb2.append(", ");
                                    sb2.append(objQuery3);
                                    companion2.reportSurfaceError(1, StringBuilderCache.release(sb2), null);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ttw.bdp50", "sesur", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        return this.LJIIJJI;
                    }
                    break;
                case 1244994265:
                    if (str.equals("usingTranslationToMove")) {
                        return ComponentConfig.Companion.getUsingTranslationToMove();
                    }
                    break;
                case 1557372922:
                    if (str.equals("destroy")) {
                        synchronized (this) {
                            this.LJIIL = true;
                            Object objQuery4 = query("container");
                            if (objQuery4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) objQuery4);
                            }
                            C1CCL c1ccl3 = this.LJIIIIZZ;
                            if (c1ccl3 != null) {
                                c1ccl3.onDestroy();
                            }
                            Function1<? super Integer, Unit> function1 = this.LJIIJ;
                            if (function1 != null) {
                                function1.invoke(this.LJII);
                            }
                        }
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
